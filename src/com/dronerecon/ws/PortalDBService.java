package com.dronerecon.ws;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;

@WebServlet("/PortalDBService")
public class PortalDBService extends HttpServlet{

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=utf-8");
        response.addHeader("Access-Control-Allow-Origin", "*");

        PrintWriter out = response.getWriter();

        String sAreaID = request.getParameter("area_id");
        int iTileX = Integer.parseInt(request.getParameter("tilex"));
        int iTileY = Integer.parseInt(request.getParameter("tiley"));
        int iRValue = Integer.parseInt(request.getParameter("r"));
        int iGValue = Integer.parseInt(request.getParameter("g"));



        String dbPath = getServletContext().getRealPath("/db/dronedata.sqlite");
        System.out.println("Resolved DB path = " + dbPath);
        DBManager oDBManager = new DBManager(dbPath);




        oDBManager.insertAreaGridTile(sAreaID, iTileX, iTileY, iRValue, iGValue);



        // Response with confirmation of DB record written.
        out.println("{\"success\":true}");
    }
}

