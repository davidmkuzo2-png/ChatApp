/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.communicationapplication;

/**
 *
 * @author RC_Student_Lab
 */
public class Login {

    public boolean checkUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    public boolean checkPasswordComplexity(String password) {

        boolean hasLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean hasSpecialCharacters = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));

        if (hasLength && hasUppercase && hasNumbers && hasSpecialCharacters) {
            return true;
        } else {
            return false;
        }

    }

    public boolean checkCellPhoneNumber(String number) {
        if (number.length() == 12 && number.startsWith("+27") && number.matches(".*[0-9]")) {

            return true;
        } else {
            return false;
        }
    }
//Methods to check if the username , the password and the cellphone number are correct

    public String registerUser(String username, String password, String number) {
        boolean correctUsername = checkUsername(username);
        boolean correctPassword = checkPasswordComplexity(password);
        boolean correctNumber = checkCellPhoneNumber(number);
        

        if (!correctUsername) {
            return "Incorrect username";
        }
        if (!correctPassword) {
            return "Incorrect Password";
        }
        if (!correctNumber) {
            return "Incorrect Number";
        }
        return " Username , password , and cellnumber is correct ";

    }
//logging in the user if the username and the password match the new password match the new psswords

    public boolean loginUser(String username, String password, String newUsername, String newPassword) {
        boolean correctLogin = newUsername.equals(username) && newPassword.equals(password);

        return correctLogin;
    }

//What the app shows when the user either has correct login details or not
    public String returnLoginStatus(String username, String password, String newUsername, String newPassword) {
        if (loginUser(username, password, newUsername, newPassword)) {
            return "Correct login";
        } else {
            return "Incorrect username or password";
        }
    }
}
