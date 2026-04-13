
package com.mycompany.chatapplication;



public class Login {

   
    // GlNobal variables
   
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String phoneNumber;

  
    // Constructor
 
    public Login(String firstName, String lastName, String username, String password, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

   
    // Username complexity check
    
    public boolean checkUsernameComplexity(String username) {
        return username.contains("_") && username.length() <= 5;
    }

  
    // Password complexity check
    
    public boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$";
        return password.matches(regex);
    }

    
    // Phone number complexity check
    
    public boolean checkPhoneNumberComplexity(String phoneNumber) {
        return phoneNumber.matches("^\\+27\\d{9}$");
    }

 
    // Login validation
    
    public boolean loginUser(String inputUsername, String inputPassword) {
        return inputUsername.equals(this.username) && inputPassword.equals(this.password);
    }

    
    // Registration validation
  
    public String registerUser(String username, String password, String phoneNumber) {

        if (!checkUsernameComplexity(username)) {
            return "Username is not correctly formatted";
        } else if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted";
        } else if (!checkPhoneNumberComplexity(phoneNumber)) {
            return "Phone number is not correctly formatted";
        } else {
            return "Registered successfully";
        }
    }

   
    // Login status message
   
    public String returnLoginStatus(boolean loginSuccessful) {
        if (loginSuccessful) {
            return "Welcome " + firstName + " " + lastName + " it is great to see you again";
        } else {
            return "Username or password incorrect please try again";
        }
    }
}
