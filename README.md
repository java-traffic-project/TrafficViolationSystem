# Oman Traffic Violation and Fine Management System

COMP 20014.1 Advanced Programming assignment. This is one NetBeans project with three programs.

| Folder | Content |
|---|---|
| `database/TrafficDB.sql` | Creates the Driver and Violation tables and inserts the records (Task 1) |
| `src/trafficviolationclient` | Client side program (Task 2) |
| `src/trafficviolationserver` | Server side program (Task 3) |
| `src/trafficviolationmenu` | Menu driven ArrayList program (Task 4) |

## How to run in NetBeans

1. File > Open Project, and choose this folder. If you only have the source files, create a new
   Java Application project named `TrafficViolationSystem` and copy the three packages into it.
2. Add `derbyclient.jar` to the Libraries of the project, if it is not there.
3. In the Services window, open Databases > Java DB and choose Start Server.
4. Create a database named `TrafficDB` with the user `traffic` and the password `1234`.
5. Open `TrafficDB.sql`, choose the TrafficDB connection and click Run SQL.
6. Right-click `TrafficViolationServer.java` and choose Run File. Keep it running.
7. Right-click `TrafficViolationClient.java` and choose Run File. Type the values in the Output window.

`TrafficViolationMenu.java` does not need the database or the server.

Test values: license numbers `L1001` to `L1006`, violation codes `V01` to `V06`.
