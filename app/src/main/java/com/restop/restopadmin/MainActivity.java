package com.restop.restopadmin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

/*
        Category.AddCategory("Pizza");
        Category.AddCategory("Plat");
        Option.AddOption("-MZY6Q9QsXE31RIcoEs0",new Option("Pizza 1",250,"img1.jpg","Descrition"));
        Option.AddOption("-MZY6Q9QsXE31RIcoEs0",new Option("Pizza 2",350,"img2.jpg","Descrition"));
        Option.AddOption("-MZY6Q9Y8aWBLwaA1OQf",new Option("Plat 1",400,"img3.jpg","Descrition"));
        Option.AddOption("-MZY6Q9Y8aWBLwaA1OQf",new Option("Plat 2",500,"img4.jpg","Descrition"));
*/

        Intent intent=new Intent(this,Menu.class);
        startActivity(intent);
        finish();

    }
}