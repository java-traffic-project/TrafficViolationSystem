//Server Side program
package trafficviolationserver;
import java.io.*;
import java.net.*;
import java.sql.*;

//Requirement i: the class implements Runnable so that a Thread can run it
class TrafficServer implements Runnable
{
    Socket S;

    //the constructor receives the socket of one client
    TrafficServer(Socket S)
    {
        this.S = S;
    }

    //the Thread executes the code in the run method
    public void run()
    {
        //name of the Thread which serves this client, for example Thread-0
        String tname = Thread.currentThread().getName();
        try
        {
            DataInputStream DIS = new DataInputStream(S.getInputStream());
            DataOutputStream DOS = new DataOutputStream(S.getOutputStream());

            //Requirement ii: accept the data from the client
            String license = DIS.readUTF();
            String code = DIS.readUTF();
            System.out.println(tname + " received " + license + " and " + code);

            //Requirement ix: invalid values are not sent to the database
            if(!license.matches("L[0-9]{4}") || !code.matches("V[0-9]{2}"))
            {
                DOS.writeUTF("Invalid License Number or Violation Code");
                S.close();
                return;
            }

            Connection con = null;
            try
            {
                //Requirement iii: establish a connection to the database
                String url = "jdbc:derby://localhost:1527/TrafficDB";
                String user = "traffic";
                String password = "1234";
                con = DriverManager.getConnection(url, user, password);
                System.out.println(tname + " connected to the database");

                //Requirement iv: retrieve the driver using the License Number
                String query1 = "select * from Driver where LicenseNumber='" + license + "'";
                System.out.println(query1);
                Statement stmt1 = con.createStatement();
                stmt1.executeQuery(query1);
                ResultSet RS1 = stmt1.getResultSet();

                //Requirement v: retrieve the violation using the Violation Code
                String query2 = "select * from Violation where ViolationCode='" + code + "'";
                System.out.println(query2);
                Statement stmt2 = con.createStatement();
                stmt2.executeQuery(query2);
                ResultSet RS2 = stmt2.getResultSet();

                //next() returns true when a record is found
                boolean driverFound = RS1.next();
                boolean violationFound = RS2.next();
                if(driverFound && violationFound)
                {
                    //driver details with the previous Violation Count
                    String name = RS1.getString("DriverName");
                    int age = RS1.getInt("Age");
                    String type = RS1.getString("LicenseType");
                    int count = RS1.getInt("ViolationCount");
                    //violation details with the Base Fine and Base Penalty Points
                    String description = RS2.getString("ViolationDescription");
                    double baseFine = RS2.getDouble("BaseFine");
                    int basePoints = RS2.getInt("BasePenaltyPoints");

                    //Requirement vi: additional and total penalty points
                    int additionalPoints;
                    if(count == 0)
                        additionalPoints = 0;
                    else if(count >= 1 && count <= 2)
                        additionalPoints = 1;
                    else if(count >= 3 && count <= 4)
                        additionalPoints = 2;
                    else
                        additionalPoints = 3;
                    int totalPoints = basePoints + additionalPoints;

                    //Requirement vii: fine adjustment and final fine amount
                    double adjustment;
                    if(totalPoints >= 0 && totalPoints <= 2)
                        adjustment = 0;
                    else if(totalPoints >= 3 && totalPoints <= 5)
                        adjustment = baseFine * 10 / 100;
                    else if(totalPoints >= 6 && totalPoints <= 8)
                        adjustment = baseFine * 20 / 100;
                    else
                        adjustment = baseFine * 30 / 100;
                    double finalFine = baseFine + adjustment;

                    //Requirement viii: driver safety status and recommendation
                    String status;
                    String recommendation;
                    if(totalPoints >= 0 && totalPoints <= 2)
                    {
                        status = "Safe";
                        recommendation = "No Further Action Required";
                    }
                    else if(totalPoints >= 3 && totalPoints <= 5)
                    {
                        status = "Caution";
                        recommendation = "Mandatory Meeting for one hour counselling";
                    }
                    else if(totalPoints >= 6 && totalPoints <= 8)
                    {
                        status = "High Risk";
                        recommendation = "Mandatory Road Safety Training Recommended";
                    }
                    else
                    {
                        status = "Critical";
                        recommendation = "Refer for Legal Review (One-Day Jail Detention)";
                    }

                    //Requirement x: send the results back to the client
                    DOS.writeUTF("Found");
                    DOS.writeUTF(name);
                    DOS.writeInt(age);
                    DOS.writeUTF(type);
                    DOS.writeInt(count);
                    DOS.writeUTF(description);
                    DOS.writeDouble(baseFine);
                    DOS.writeInt(basePoints);
                    DOS.writeInt(additionalPoints);
                    DOS.writeInt(totalPoints);
                    DOS.writeDouble(adjustment);
                    DOS.writeDouble(finalFine);
                    DOS.writeUTF(status);
                    DOS.writeUTF(recommendation);
                    DOS.flush();
                    System.out.println(tname + " sent " + totalPoints + " points, " + status);
                }
                else
                {
                    //Requirement ix: send a message when a record is not available
                    String message;
                    if(!driverFound && !violationFound)
                        message = license + " and " + code + " are not available in the database";
                    else if(!driverFound)
                        message = "License Number " + license + " is not available in the database";
                    else
                        message = "Violation Code " + code + " is not available in the database";
                    DOS.writeUTF(message);
                    DOS.flush();
                    System.out.println(tname + " sent message: " + message);
                }
            }
            catch(SQLException e)
            {
                //Requirement ix: tell the client that the database cannot be used
                System.out.println("Database problem: " + e.getMessage());
                DOS.writeUTF("Database is not available, please try again later");
                DOS.flush();
            }

            //Requirement xi: close the connection with the database when done
            if(con != null)
            {
                con.close();
                System.out.println(tname + " closed the database connection");
            }
            DIS.close();
            DOS.close();
            S.close();
        }
        catch(Exception e)
        {
            System.out.println("Client problem: " + e);
        }
    }

}

public class TrafficViolationServer {

    public static void main(String[] args) {
        try
        {
            ServerSocket SS = new ServerSocket(5555);
            System.out.println("Server listening");
            while(true)
            {
                //accept() waits until a client requests a connection
                Socket S = SS.accept();
                System.out.println("Client connected");

                //Requirement xii: create a Thread object and start the Thread
                TrafficServer TS = new TrafficServer(S);
                Thread t = new Thread(TS);
                t.start();
            }
        }
        catch(IOException e)
        {
            System.out.println("Server problem: " + e.getMessage());
        }
    }

}
