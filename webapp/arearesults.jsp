<html>
  <head></head>
  <body>

    <%@ page import="com.dronerecon.ws.AreaGridTile" %>
    <%@ page import="java.util.ArrayList" %>
    <%@ page import="com.dronerecon.ws.DBManager" %>

    <% 
    
    String sAreaID = request.getParameter("area_id");

    DBManager oDBManager = new DBManager();

    oDBManager.DBLocation = System.getProperty("catalina.base") + "/webapps/dronereconportal/db/" + oDBManager.DBLocation;

    ArrayList<AreaGridTile> lsAreaGrid = oDBManager.readAreaGridTiles(sAreaID);

      double maxR = 0;
      double maxXforR = 0;
      double maxYforR = 0;
      
      double maxG = 0; 
      double maxXforG = 0;
      double maxYforG = 0;

    for (AreaGridTile tile : lsAreaGrid) {
      
        if (tile.r > maxR) {
            maxR = tile.r;
            maxXforR = tile.x;
            maxYforR = tile.y;
        }

        if (tile.g > maxG) {
            maxG = tile.g;
            maxXforG = tile.x;
            maxYforG = tile.y;
        }
    }
    %>

    
    <% out.println("Highest r coordinate: (" + maxXforR + ", " + maxYforR + ")"); %>
    <br>
    <% out.println("Highest g coordinate: (" + maxXforG + ", " + maxYforG + ")"); %>
    <br>
    <br>
    <% out.println("Highest r: " + maxR); %>
    <br>
    <% out.println("Highest g: " + maxG); %>

    
        

  </body>
</html>