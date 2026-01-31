package com.dronerecon.ws;

        import jakarta.servlet.http.HttpServlet;
        import jakarta.servlet.annotation.WebServlet;
        import jakarta.servlet.ServletException;
        import jakarta.servlet.http.HttpServletRequest;
        import jakarta.servlet.http.HttpServletResponse;

        import java.io.*;
        import java.net.URL;

/**
 *
 * @author Matt Gallenberger
 */

@WebServlet("/DroneDataService")
public class DroneDataService extends HttpServlet {


    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=utf-8");
        response.addHeader("Access-Control-Allow-Origin", "*");

        PrintWriter out = response.getWriter();

        int iAreaID = Integer.parseInt(request.getParameter("area_id"));
        int iTileX = Integer.parseInt(request.getParameter("tilex"));
        int iTileY = Integer.parseInt(request.getParameter("tiley"));
        int iTotalCols = Integer.parseInt(request.getParameter("totalcols"));
        int iTotalRows = Integer.parseInt(request.getParameter("totalrows"));
        String sRValue = (request.getParameter("r"));
        String sGValue = (request.getParameter("g"));


        try {

            // Call PortalDBService and pass data to store in database.
            URL url = new URL("http://127.0.0.1:8080/DroneDataService_Web/PortalDBService?area_id=" + iAreaID + "&tilex=" + iTileX + "&tiley=" + iTileY + "&r=" + sRValue + "&g=" + sGValue);
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));


        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("An error occurred in doGet() in com.grossmont.ws.DroneDataService: " + ex.toString());
        }




        // ##############################
        String sDirection = "right";
        // ##############################



        if(iTileY > iTotalRows) {
            sDirection = "stop";
        } else {

            if (iTileY % 2 == 0) {

                if (iTileX == iTotalCols - 1) {
                    iTileY++;
                    sDirection = "left";
                } else {
                    iTileX++;

                }
            }


            else  {

                if (iTileX == 0) {
                    iTileY++;
                    sDirection = "right";
                }
                else {
                    iTileX--;
                    sDirection = "left";
                }
            }
        }








        String sReturnJson = "{\"area_id\":\"" + iAreaID + "\", \"nextTileX\":\"" + iTileX + "\", \"nextTileY\":\"" + iTileY + "\", \"direction\":\"" + sDirection + "\"}";
        out.println(sReturnJson);
    }
}

