package com.restop.restopadmin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        Fragment fragment=new Menu();
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment,fragment).commit();

        BottomNavigationView nav=findViewById(R.id.bottom_nav);
        nav.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment=new Menu();
                boolean b=true;
                switch (item.getItemId()){
                    case R.id.nav_menu:
                        fragment= new Menu();
                        break;
                    case R.id.nav_qr_generator:
                        fragment= new Qr_Generator();
                        break;
                    case R.id.nav_reviews:
                        b=false;
                        break;
                    case R.id.nav_setting:
                        b=false;
                        break;
                }
                if(b)getSupportFragmentManager().beginTransaction().replace(R.id.fragment,fragment).commit();
                return true;
            }
        });

    }
}