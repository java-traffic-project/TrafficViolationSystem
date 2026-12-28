-- Oman Traffic Violation and Fine Management System
-- Database: TrafficDB (Apache Derby)   User: traffic   Password: 1234

-- Table 1: stores the driver details
CREATE TABLE Driver (
    LicenseNumber  VARCHAR(10)  NOT NULL PRIMARY KEY,
    DriverName     VARCHAR(50)  NOT NULL,
    Age            INT          NOT NULL CHECK (Age >= 18),
    LicenseType    VARCHAR(20)  NOT NULL,
    ViolationCount INT          NOT NULL CHECK (ViolationCount >= 0)
);

-- Table 2: stores the traffic violation details
CREATE TABLE Violation (
    ViolationCode        VARCHAR(10)  NOT NULL PRIMARY KEY,
    ViolationDescription VARCHAR(60)  NOT NULL,
    BaseFine             DECIMAL(8,3) NOT NULL CHECK (BaseFine >= 0),
    BasePenaltyPoints    INT          NOT NULL CHECK (BasePenaltyPoints >= 0)
);

-- Six drivers, each with a different previous violation count (0 to 5)
INSERT INTO Driver VALUES ('L1001', 'Ahmed Al Balushi', 28, 'Private', 0);
INSERT INTO Driver VALUES ('L1002', 'Muna Al Harthy', 35, 'Private', 1);
INSERT INTO Driver VALUES ('L1003', 'Sara Al Maamari', 31, 'Taxi', 2);
INSERT INTO Driver VALUES ('L1004', 'Salim Al Rawahi', 42, 'Heavy Vehicle', 3);
INSERT INTO Driver VALUES ('L1005', 'Fatma Al Lawati', 23, 'Motorcycle', 4);
INSERT INTO Driver VALUES ('L1006', 'Yousuf Al Habsi', 50, 'Heavy Vehicle', 5);

-- Six violations with base penalty points from 1 to 6 (fines in Omani Rial)
INSERT INTO Violation VALUES ('V01', 'Parking in a No Parking Zone', 10.000, 1);
INSERT INTO Violation VALUES ('V02', 'Not Wearing a Seat Belt', 15.000, 2);
INSERT INTO Violation VALUES ('V03', 'Using a Mobile Phone While Driving', 25.000, 3);
INSERT INTO Violation VALUES ('V04', 'Exceeding the Speed Limit', 40.000, 4);
INSERT INTO Violation VALUES ('V05', 'Dangerous Overtaking', 60.000, 5);
INSERT INTO Violation VALUES ('V06', 'Crossing a Red Signal', 100.000, 6);

-- Check that all the records are saved
select * from Driver;
select * from Violation;
