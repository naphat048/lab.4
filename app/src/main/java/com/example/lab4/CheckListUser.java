package com.example.lab4;

import java.util.List;

public class CheckListUser extends User {
    //Attribute
    private List<String> Userpassword;

    //getter method
    private List<String> gerUserpassword() {
        return Userpassword;
    }

    //setter Method
    private void setUserpassword(List<String> newUserpassword) {
        this.Userpassword = newUserpassword;
    }
    public String getSummary(){
        return username+":("+password+")";
    }

}
