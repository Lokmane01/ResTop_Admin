package com.restop.restopadmin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

public class Settings extends AppCompatActivity {
    private LinearLayout sendNotification;
    private LinearLayout emailEdit;
    private LinearLayout passwordEdit;
    private LinearLayout aboutUs;
    private LinearLayout signOut;

    Intent intent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        sendNotification =(LinearLayout) findViewById(R.id.SendNotification);
        emailEdit =(LinearLayout) findViewById(R.id.EmailEdit);
        passwordEdit =(LinearLayout) findViewById(R.id.PasswordEdit);
        aboutUs =(LinearLayout) findViewById(R.id.AboutUs);
        signOut =(LinearLayout) findViewById(R.id.SignOut);
        sendNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            intent = new Intent(Settings.this,NotificationSend.class);
            startActivity(intent);
            }
        });
        emailEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent = new Intent(Settings.this,EmailEdit.class);
                startActivity(intent);

            }
        });
        passwordEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent = new Intent(Settings.this,PasswordEdit.class);
                startActivity(intent);

            }
        });
        aboutUs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent = new Intent(Settings.this,AboutUs.class);
                startActivity(intent);

            }
        });
        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent = new Intent(Settings.this,SignIn.class);
                startActivity(intent);
                finish();
            }
        });

    }
}