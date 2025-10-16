package com.example.lab4;

public class TextUser extends User{
    //Attribute
    private String textUsername;

    //getter method
    public String getTextUsername() {
        return username;
    }

    //setter Method
    public void setTextUsername(String newUsername){
        this.textUsername = newUsername;
    }

    // Method:
    public String getSummary(){
        return username+";("+password+")";

    }

}
