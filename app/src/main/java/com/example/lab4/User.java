package com.example.lab4;

public abstract class User {
    // Attributes
    public String username;
    public String password;

    //getter Method
    public String getUsername (){
        return  username;
    }
    public String getPassword(){
        return password;
    }
    //setter Method
    public void setUsername(String newUsername){
        this.username = newUsername;
    }
    public void setPassword(String newPassword){
        this.password = newPassword;
    }
    // Method:
    abstract public String getSummary();

    //System.out.println(username+":"+password":");


}
