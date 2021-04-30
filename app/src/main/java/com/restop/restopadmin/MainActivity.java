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
        Category.AddCategory("Option 3");
        Category.AddCategory("Option 4");
        Option.AddOption("-MZYwssDlN2MBJHfGptj",new Option("Option 1",150,"img1.jpg","Descrition"));
        Option.AddOption("-MZYwssJ6WI4TzYSj_Kk",new Option("Option 1",200,"img2.jpg","Descrition"));
        Option.AddOption("-MZYwssJ6WI4TzYSj_Kk",new Option("Option 2",700,"img3.jpg","Descrition"));
        Option.AddOption("-MZYwssJ6WI4TzYSj_Kk",new Option("Option 3",800,"img4.jpg","Descrition"));
*/

        Intent intent=new Intent(this,Menu.class);
        startActivity(intent);
        finish();

    }
}