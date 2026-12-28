//Client Side program
package trafficviolationclient;
import java.io.*;
import java.net.*;
import java.util.Scanner;

//Requirement i: the class implements Runnable so that a Thread can run it
class TrafficClient implements Runnable
{
    //the Thread executes the code in the run method
    public void run()
    {
        try
        {
            //Requirement ii: request connection to the server
            Socket S = new Socket("localhost", 5555);
            System.out.println("Connected to the server");
            //DOS sends data to the server, DIS receives data from the server
            DataOutputStream DOS = new DataOutputStream(S.getOutputStream());
            DataInputStream DIS = new DataInputStream(S.getInputStream());
            Scanner Sc = new Scanner(System.in);

            //Requirement iii: accept the License Number
            System.out.println("Enter License Number (example L1001)");
            String license = Sc.nextLine().trim().toUpperCase();
            //Requirement v: display a message until the value is valid
            while(!license.matches("L[0-9]{4}"))
            {
                if(license.isEmpty())
                    System.out.println("License Number cannot be empty, please try again");
                else
                    System.out.println("Invalid License Number, use L and 4 digits");
                license = Sc.nextLine().trim().toUpperCase();
            }

            //Requirement iii: accept the Violation Code
            System.out.println("Enter Violation Code (example V01)");
            String code = Sc.nextLine().trim().toUpperCase();
            //Requirement v: display a message until the value is valid
            while(!code.matches("V[0-9]{2}"))
            {
                if(code.isEmpty())
                    System.out.println("Violation Code cannot be empty, please try again");
                else
                    System.out.println("Invalid Violation Code, use V and 2 digits");
                code = Sc.nextLine().trim().toUpperCase();
            }

            //Requirement iii: forward the data to the server
            DOS.writeUTF(license);
            DOS.writeUTF(code);
            DOS.flush();
            System.out.println("Sent to server: " + license + " and " + code);

            //Requirement iv: receive the reply from the server
            String message = DIS.readUTF();
            if(message.equals("Found"))
            {
                //driver details
                String name = DIS.readUTF();
                int age = DIS.readInt();
                String type = DIS.readUTF();
                int count = DIS.readInt();
                //violation details
                String description = DIS.readUTF();
                double baseFine = DIS.readDouble();
                int basePoints = DIS.readInt();
                //results calculated by the server
                int additionalPoints = DIS.readInt();
                int totalPoints = DIS.readInt();
                double adjustment = DIS.readDouble();
                double finalFine = DIS.readDouble();
                String status = DIS.readUTF();
                String recommendation = DIS.readUTF();

                //Requirement iv: display the details and the results
                System.out.println("---------- DRIVER DETAILS ----------");
                System.out.println("License Number: " + license);
                System.out.println("Driver Name: " + name);
                System.out.println("Age: " + age);
                System.out.println("License Type: " + type);
                System.out.println("Previous Violation Count: " + count);
                System.out.println("---------- VIOLATION DETAILS ----------");
                System.out.println("Violation Code: " + code);
                System.out.println("Violation Description: " + description);
                System.out.printf("Base Fine: %.3f OMR%n", baseFine);
                System.out.println("Base Penalty Points: " + basePoints);
                System.out.println("---------- RESULT ----------");
                System.out.println("Additional Penalty Points: " + additionalPoints);
                System.out.println("Total Penalty Points: " + totalPoints);
                System.out.printf("Fine Adjustment: %.3f OMR%n", adjustment);
                System.out.printf("Final Fine Amount: %.3f OMR%n", finalFine);
                System.out.println("Driver Safety Status: " + status);
                System.out.println("Recommendation: " + recommendation);
            }
            else
            {
                //the server sends a message when a record is not available
                System.out.println("Message from server: " + message);
            }

            //Requirement vi: close the connection after use
            DIS.close();
            DOS.close();
            S.close();
            System.out.println("Connection closed");
        }
        catch(ConnectException e)
        {
            System.out.println("Cannot connect, please start the server first");
        }
        catch(Exception e)
        {
            System.out.println("Connection problem: " + e);
        }
    }

}

public class TrafficViolationClient {

    public static void main(String[] args) {

        //Requirement vii: create a Thread object and start the Thread
        TrafficClient TC = new TrafficClient();
        Thread t = new Thread(TC);
        t.start();
    }

}
