package com.example.lab4;

import android.os.Bundle;
import android.provider.ContactsContract;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public static void main(String[] args) {
    /*Note noteA = new Note ();
    noteA.title="OOP class"
    //noteA.createdDate=17/7/68
    //noteA.content="Coding OOP class and object";
    //noteA.getSummary();*/

        User user1 = new TextUser();
        user1.username = "ball";
        user1.password = "1924";
        //user1.take_note();
        user1.getSummary();

        TextNote textNote1 = new TextNote();
        textNote1.title = "";
        //textNote1.textContent="Coding OOP class and object";
        textNote1.createdDate= "2465";

    }

}