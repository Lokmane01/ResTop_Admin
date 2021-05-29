package com.restop.restopadmin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Settings extends AppCompatActivity {
    private LinearLayout sendNotification;
    private LinearLayout emailEdit;
    private LinearLayout passwordEdit;
    private LinearLayout aboutUs;
    private LinearLayout signOut;
    private TextView restaurantName;
    DatabaseReference firebaseDatabase= FirebaseDatabase.getInstance().getReference().child("About_Us").child("RestaurantName");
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
        restaurantName =(TextView) findViewById(R.id.RestaurantName);


    //--------------------------------------------
        LinearLayout qr=findViewById(R.id.nQR_generator);
        qr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Settings.this,Qr_Generator.class);
                startActivity(intent);
                finish();
            }
        });
        LinearLayout Menu=findViewById(R.id.nMenu);
        Menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Settings.this,Menu.class);
                startActivity(intent);
                finish();
            }
        });

     //-------------------------------
        firebaseDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                restaurantName.setText(snapshot.getValue().toString());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        sendNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            intent = new Intent(Settings.this,Notification.class);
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
        /*signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent = new Intent(Settings.this,SignIn.class);
                startActivity(intent);
                finish();
            }
        });*/

    }
}