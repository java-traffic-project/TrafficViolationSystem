//Menu driven program for ArrayList class
package trafficviolationmenu;
import java.util.*;

//one object of this class stores the details of one driver
class Driver
{
    private String license;
    private String name;
    private int age;
    private String type;
    private int count;

    public Driver(String license, String name, int age, String type, int count)
    {
        this.license = license;
        this.name = name;
        this.age = age;
        this.type = type;
        this.count = count;
    }

    public String getLicense()
    {
        return license;
    }

    //toString() is used when a Driver object is printed
    public String toString()
    {
        return license + ", " + name + ", Age " + age + ", " + type
                + ", Violation Count " + count;
    }
}

public class TrafficViolationMenu
{
    static Scanner scn = new Scanner(System.in);
    static String ch;

    //Requirement i: object of the utility class, it stores Driver objects
    static ArrayList<Driver> drivers = new ArrayList<Driver>();

    public static void main(String args[])
    {
        do
        {
            System.out.println("");
            System.out.println("1- Add a driver");
            System.out.println("2- Display a driver");
            System.out.println("3- Remove a driver");
            System.out.println("4- Display all drivers");
            System.out.println("5- Exit");
            System.out.println("Please select an option");
            ch = scn.nextLine().trim();

            switch(ch)
            {
                case "1":
                    addDriver();
                    break;

                case "2":
                    displayDriver();
                    break;

                case "3":
                    removeDriver();
                    break;

                case "4":
                    displayAll();
                    break;

                case "5":
                    System.out.println("Exit program");
                    break;

                default:
                    System.out.println("Invalid please try again");
            }
        }while(!ch.equals("5"));
    }

    //Requirement ii: add an element via keyboard
    public static void addDriver()
    {
        System.out.println("Enter License Number (example L1001)");
        String license = scn.nextLine().trim().toUpperCase();
        while(!license.matches("L[0-9]{4}"))
        {
            System.out.println("Invalid please try again");
            license = scn.nextLine().trim().toUpperCase();
        }
        if(findDriver(license) != null)
        {
            System.out.println("Driver " + license + " is already in the list");
            return;
        }

        try
        {
            System.out.println("Enter Driver Name");
            String name = scn.nextLine().trim();
            System.out.println("Enter Age");
            int age = Integer.parseInt(scn.nextLine().trim());
            System.out.println("Enter License Type");
            String type = scn.nextLine().trim();
            System.out.println("Enter Violation Count");
            int count = Integer.parseInt(scn.nextLine().trim());

            if(name.isEmpty() || type.isEmpty() || age < 18 || count < 0)
            {
                System.out.println("Invalid details, driver not added");
                return;
            }

            //create the object and add it to the end of the list
            Driver d = new Driver(license, name, age, type, count);
            drivers.add(d);
            System.out.println("Driver added: " + d);
        }
        catch(NumberFormatException e)
        {
            System.out.println("Please enter a whole number, driver not added");
        }
    }

    //Requirement ii: display an element
    public static void displayDriver()
    {
        System.out.println("Enter License Number");
        String license = scn.nextLine().trim().toUpperCase();
        Driver d = findDriver(license);
        if(d != null)
            System.out.println(d);
        else
            System.out.println("Driver " + license + " is not in the list");
    }

    //searches the list, returns null if the driver is not in the list
    public static Driver findDriver(String license)
    {
        for(int i=0; i<drivers.size(); i++)
        {
            if(drivers.get(i).getLicense().equals(license))
                return drivers.get(i);
        }
        return null;
    }

    //Requirement iii: remove an element
    public static void removeDriver()
    {
        System.out.println("Enter License Number");
        String license = scn.nextLine().trim().toUpperCase();
        Driver d = findDriver(license);
        if(d != null)
        {
            drivers.remove(d);
            System.out.println("Driver removed: " + d);
        }
        else
            System.out.println("Driver " + license + " is not in the list");
    }

    //Requirement iv: iterate through the ArrayList
    public static void displayAll()
    {
        Iterator<Driver> itr = drivers.iterator();
        while(itr.hasNext())
        {
            Driver d = itr.next();
            System.out.println(d);
        }
        System.out.println("Number of drivers: " + drivers.size());
    }
}
