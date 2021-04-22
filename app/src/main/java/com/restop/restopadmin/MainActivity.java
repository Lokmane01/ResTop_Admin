package com.restop.restopadmin;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Option.AddOption("Pizza",new Option("Pizza 1",250,"img1.jpg","hghg hghghg hfhfhfh hvh"));
    }
}