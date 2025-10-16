package com.example.lab4;

public class TextNote extends Note{
    //Attribute
    private String textContent;

    //getter method
    public String getTextContent() {
        return textContent;
    }

    //setter Method
    public void setTextUsername(String newContent){
        this.textContent = newContent;
    }

    // Method:
    public String getSummary(){
        return title+":"+textContent+"("+createdDate+")";
        //System.out.println(title+"+"+content+"("+createdDate+")");

    }

    public String getCreatedDate() {
        return "";
    }
}
