package com.restop.restopadmin;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Option.AddOption("-MYvIZsVci6v311_5TrG",new Option("Pizza 2",250,"img1.jpg","jhgjhgjh jhgjhgj"));
    }
}