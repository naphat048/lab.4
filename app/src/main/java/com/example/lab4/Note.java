package com.example.lab4;

public abstract class Note {
    // Attributes
    public String title;
    public String createdDate;

    //getter Method
    public String getTitle(){
        return createdDate;
    }
    //setter Method
    public void setTitle (String newTitle){
        this.title = newTitle;
    }
    public void setCreatedDate(String newCreatedDate){
        this.createdDate=newCreatedDate;
    }
    // Method
    abstract public String getCreatedDate();

    //System.out.println(title+":"+content+"("+createdDate+")");
}
