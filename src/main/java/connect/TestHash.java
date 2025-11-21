/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

/**
 *
 * @author Admin
 */
public class TestHash {
    public static void main(String[] args) {
        String adminPass = "admin123";
        String userPass = "123456";
        
        String hashedAdminPass = HashPassword.hashPassword(adminPass);
        String hashedUserPass = HashPassword.hashPassword(userPass);
        
        System.out.println("Hashed admin password: " + hashedAdminPass);
        System.out.println("Hashed user password: "+ hashedUserPass);
    }
}
