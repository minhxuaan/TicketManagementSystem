/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.Connection;

/**
 *
 * @author Admin
 */
public class TestDB {
    public static void main(String[] args) {
        Connection conn = DBconnect.getConnection();
        if (conn != null) {
            System.out.println("SUCCESS!");
        } else {
            System.out.println("Error!");
        }
    }
}
