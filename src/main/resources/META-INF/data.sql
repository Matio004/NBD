INSERT INTO client (clientid, firstName, lastName, email, phoneNumber, version, countrequests) VALUES (100,'Jan', 'Kowalski', 'x@abc.pl', '223456789', 0, 1);
INSERT INTO client (clientid, firstName, lastName, email, phoneNumber, version, countrequests) VALUES (101,'Janina', 'Kowalska', 'y@abc.pl', '923456789', 0, 5);
INSERT INTO client (clientid, firstName, lastName, email, phoneNumber, version, countrequests) VALUES (102,'Kasia', 'Kowalska', 'z@abc.pl', '993456789', 0, 4);

INSERT INTO service (serviceid, type, version, baseprice, name, description, complexitymodifier, componentname, componentprice, consumableprice, consumablequantity) VALUES (100, 'componentService', 0, 10, 'Wymiana CPU', 'Wymiana procesora', null, 'AMD Ryzen 5 3600X', 1000.99,null, null);

INSERT INTO service (serviceid, type, version, baseprice, name, description, complexitymodifier, componentname, componentprice, consumableprice, consumablequantity) VALUES (101, 'maintenanceService', 0, 10, 'Wymiana pasty termoprzewodzącej', 'Wymiana pasty, na termal grizzly cryonaut', 1.5, null, null, 4, 2);

INSERT INTO servicerequest (servicerequestid, begintime, endtime, clientid, serviceid, version) VALUES (100, '2025-10-19 12:00:06', null, 100, 100, 0);