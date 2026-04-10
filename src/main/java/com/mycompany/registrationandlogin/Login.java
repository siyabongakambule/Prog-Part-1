/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationandlogin;

/**
 *
 * @author kambu
 */
public class Login {
    
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName = "Siyabonga";
    private String lastName = "Kambule";
    
    public Login(String username, String password, String cellPhoneNumber) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        
        
    }
    
    //check username
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
        
    }
    
    //check password complexity
    public boolean checkPasswordComplexity() {
        String regex = "^(?=.*[A-Z]) (?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$";
        return password.matches(regex);
        
    }
    
    //check SA phone number with international code 
    public boolean checkCellPhoneNumber() {
        String regex = "^\\+27[0-9]{9}$";
        return cellPhoneNumber.matches(regex);
        
    }
    
    //register user 
    public String registerUser() {
        
        if (!checkUserName()) {
            return "Password is not correctly formatted, please ensure that your username contains an underscore and is not more than five characters in legth.";
            
        }
        
        if (!checkPasswordComplexity()) {
           return "Password is not correctly formatted, please ensure that the password contains at least eight characters, capital letter, number and a special character." ;
        }
        
        if (!checkCellPhoneNumber()) {
            return "Cell Phone number incorrectly formatted or does not contain international code .";
        }
        
        return "Username successfully captured. \nPassword successfully captured. \nCell phone number successfully added.";
    }
    
    //login verification
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return enteredUsername.equals(username) && enteredPassword.equals(password);
    }
    //login message
    
    public String returnLoginStatus(boolean status) {
        
        if (status) {
            return "Welcome " + firstName + " It is great to see you again.";
            
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
      
}
