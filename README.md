Drone Recon Portal (Tomcat WAR) — DroneDataService_Web

A Java (Jakarta Servlet) + JSP web application that simulates a drone traversing a 2D grid. Each step generates RGB sensor values, persists telemetry to a local SQLite database, and returns the next move as JSON so the UI can animate the drone across the grid. It is meant to simulate a surveying drone that flies over land and returns data from each area.

==================================================
FEATURES
==================================================
- Grid traversal simulation across a 2D area
- JSON-based web service for drone movement decisions
- SQLite database persistence for telemetry data
- JSP + JavaScript frontend with live grid updates
- Area search/reporting for highest R and G values

==================================================
TECH STACK
==================================================
- Java 17
- Apache Tomcat 10.1+ or 11+
- Jakarta Servlets
- JSP
- jQuery (AJAX)
- SQLite (sqlite-jdbc)

==================================================
RUNNING LOCALLY
==================================================

Requirements:
- Java 17+
- Apache Tomcat 10.1+ or 11+

Deployment:
1. Copy the WAR file into Tomcat's webapps directory:

2. Start Tomcat.

3. Access the application:
   http://localhost:8080/DroneDataService_Web/drone_launch.jsp

==================================================
DATABASE SETUP (SQLite)
==================================================

Expected database path:
/webapps/DroneDataService_Web/db/dronedata.sqlite

I use DBeaver to view the data that is input from running the
simulation, but Sqlite studio should work as well.

==================================================
USAGE
==================================================

Drone Simulation:
- Enter Area ID, rows, and columns
- Start the simulation to view live drone movement

==================================================
API ENDPOINTS
==================================================

GET /DroneDataService
Parameters:
- area_id
- tilex
- tiley
- r
- g
- b
- totalcols
- totalrows

Returns JSON:
{
  "area_id": "123",
  "nextTileX": "1",
  "nextTileY": "0",
  "direction": "right"
}

GET /PortalDBService
Parameters:
- area_id
- tilex
- tiley
- r
- g

Returns:
{"success": true}

==================================================
PROJECT STRUCTURE
==================================================

JSP Pages:
- drone_launch.jsp
- drone_sim.jsp
- areasearch.jsp
- arearesults.jsp

Java Classes:
- DroneDataService
- PortalDBService
- DBManager
- AreaGridTile

JavaScript:
- dronesim.js
- webservice_client.js

==================================================
KNOWN LIMITATIONS
==================================================

- Internal service calls assume localhost:8080 and context path /DroneDataService_Web
- SQLite DB path is fixed inside the deployed webapp

==================================================
RESUME SUMMARY
==================================================

Developed a Java 17 web application using Apache Tomcat and Jakarta Servlets that simulates drone grid traversal, exposes JSON-based web services, persists telemetry data to SQLite, and provides a JSP-based frontend with real-time updates and data querying.
