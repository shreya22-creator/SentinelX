package com.sentinelx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Main {

    public static void main(String[] args) {

        String filePath = "sample.log";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                String ip = line.split(" ")[0];

                if (line.contains("FAILED_LOGIN")) {

                    IPS.blockIP(ip);

                    storeAlert(
                            "Brute Force Attack Detected",
                            "HIGH",
                            ip,
                            "Multiple Failed Login Detection",
                            "IP Automatically Blocked",
                            "Enable strong password policy and multi-factor authentication"
                    );
                }

                else if (line.contains("SQL_INJECTION")) {
                    
                                    IPS.blockIP(ip);

                    storeAlert(
                            "SQL Injection Attempt Detected",
                            "CRITICAL",
                            ip,
                            "Malicious SQL Query Pattern Matching",
                            "Database Access Restricted",
                            "Use prepared statements and sanitize user inputs"
                    );
                }

                else if (line.contains("UNAUTHORIZED_ACCESS")) {

                    IPS.blockIP(ip);

                    storeAlert(
                            "Unauthorized Access Attempt",
                            "HIGH",
                            ip,
                            "Access Violation Detection",
                            "Suspicious Session Terminated",
                            "Implement role-based access control and monitor user sessions"
                    );
                }
            }

            System.out.println("Security Analysis Completed Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void storeAlert(
            String msg,
            String severity,
            String ip,
            String detection,
            String prevention,
            String recommendation
    ) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO alerts(message, severity, ip_address, detection, prevention, recommendation) VALUES (?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, msg);
            ps.setString(2, severity);
            ps.setString(3, ip);
            ps.setString(4, detection);
            ps.setString(5, prevention);
            ps.setString(6, recommendation);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}