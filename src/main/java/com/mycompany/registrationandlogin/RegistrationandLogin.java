/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandlogin;

import java.util.Scanner;
/**
 *
 * @author kambu
 */
public class RegistrationandLogin {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Registration ===");
        
        System.out.print("Enter username");
        String username = input.nextLine();
        
        System.out.print("Enter password");
        String password = input.nextLine();
        
        System.out.print("Enter cell phone number (+27):  ");
        String phone = input.nextLine();
        
        Login user = new Login(username, password, phone);
        
        System.out.println(user.registerUser());
        
        System.out.println("\n=== Login ===");
        
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();
        
        System.out.print("Enter password: ");
        String loginPass = input.nextLine();
        
        boolean status = user.loginUser(loginUser, loginPass);
        
        System.out.println(user.returnLoginStatus(status));
    }
}
