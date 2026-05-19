package com.sentinelx;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Server {

    public static void main(String[] args) {

        try {

            HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);

            server.createContext("/alerts", exchange -> {

                String response = "";

                try {
                    response = getAlertsJSON();
                } catch (Exception e) {
                    e.printStackTrace();
                    response = "[]";
                }

                exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                exchange.sendResponseHeaders(200, response.length());

                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            });
            
            server.start();

            System.out.println("Server started at http://localhost:8080");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getAlertsJSON() throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM alerts");

        StringBuilder json = new StringBuilder("[");

        while (rs.next()) {

    json.append("{\"message\":\"")
            .append(rs.getString("message"))
            .append("\",\"severity\":\"")
            .append(rs.getString("severity"))
            .append("\",\"ip_address\":\"")
            .append(rs.getString("ip_address"))
            .append("\",\"detection\":\"")
            .append(rs.getString("detection"))
            .append("\",\"prevention\":\"")
            .append(rs.getString("prevention"))
            .append("\",\"recommendation\":\"")
            .append(rs.getString("recommendation"))
            .append("\"},");
}

        if (json.length() > 1) {
            json.deleteCharAt(json.length() - 1);
        }

        json.append("]");

                return json.toString();
    }
}