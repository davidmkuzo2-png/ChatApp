/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.communicationapplication;

import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */
public class CommunicationApplication {

    public static void main(String[] args) {
        String newUsername;
        String newPassword;
        Login objlog = new Login();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name");
        String name = input.nextLine();

        System.out.println("Enter your surname");
        String surname = input.nextLine();
        System.out.println("Enter your username");
        String username = input.nextLine();
        System.out.println("Enter your password");
        String password = input.nextLine();
        System.out.println("Enter your cellphone number");
        String cellNumber = input.nextLine();
        if (objlog.checkUsername(username) && objlog.checkPasswordComplexity(password)) {
            System.out.println(objlog.registerUser(username, password, cellNumber));
            System.out.println("Please enter the username you have logged in with");
            newUsername = input.nextLine();
            System.out.println("Please enter the password you have logged in with");
            newPassword = input.nextLine();

            System.out.println(objlog.returnLoginStatus(username, password, newUsername, newPassword));
            System.out.println("Welcome back " + name + "" + surname);

        } else {
            System.out.println(objlog.registerUser(username, password, cellNumber));

        }

    }
}
