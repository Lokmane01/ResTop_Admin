package com.restop.restopadmin;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

public class Settings extends AppCompatActivity {
    private static final int PICK_IMAGE = 1;
    private LinearLayout sendNotification;
    private LinearLayout emailEdit;
    private LinearLayout passwordEdit;
    private LinearLayout aboutUs;
    private LinearLayout signOut;
    private ImageView restaurantImg;
    Uri imageUri;
    Intent intent;
    ProgressBar progressBar ;
    DatabaseReference firebaseDatabase= FirebaseDatabase.getInstance().getReference().child("Settings").child("RestaurantImgUrl");
    StorageReference storageReference =FirebaseStorage.getInstance().getReference().child("Settings/");
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sendNotification =(LinearLayout) findViewById(R.id.SendNotification);
        emailEdit =(LinearLayout) findViewById(R.id.EmailEdit);
        passwordEdit =(LinearLayout) findViewById(R.id.PasswordEdit);
        aboutUs =(LinearLayout) findViewById(R.id.AboutUs);
        signOut =(LinearLayout) findViewById(R.id.SignOut);
        restaurantImg =(ImageView) findViewById(R.id.RestaurantImg);
        progressBar = (ProgressBar) findViewById(R.id.LogoProgress);


    //-------------------- Intent ------------------------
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

     //------------------- set restaurant image ------------

        firebaseDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String link =snapshot.getValue(String.class);
                Picasso.get().load(link).into(restaurantImg
                        , new Callback() {
                            @Override
                            public void onSuccess() {
                                progressBar.setVisibility(View.GONE);
                            }

                            @Override
                            public void onError(Exception e) {

                            }
                        });
            };
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        //-------------
        restaurantImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseImg();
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
    private void chooseImg() {
        Intent intent =new Intent();
        intent.setType("image/*");
        intent.setAction(intent.ACTION_GET_CONTENT);
        startActivityForResult(intent,PICK_IMAGE);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == PICK_IMAGE ){
            imageUri=data.getData();
            restaurantImg.setImageURI(imageUri);
            UploadImg();
        }
    }

    private void UploadImg() {
        final ProgressDialog PD = new ProgressDialog(this);
        PD.setTitle("UPLoading LOGO ...");
        PD.show();
        StorageReference riversRef = storageReference.child("RestaurantImg");
        riversRef.putFile(imageUri)
                .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        PD.dismiss();
                        Toast.makeText(Settings.this, "Restaurant's Img is Uploaded", Toast.LENGTH_SHORT).show();
                        riversRef.getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                            @Override
                            public void onComplete(@NonNull Task<Uri> task) {
                                String ImgUrl = task.getResult().toString();
                                firebaseDatabase.setValue(String.valueOf(ImgUrl));
                            }
                        });

                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception exception) {
                        PD.dismiss();
                        Toast.makeText(Settings.this, "fail", Toast.LENGTH_SHORT).show();

                    }
                })
                .addOnProgressListener(new OnProgressListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onProgress(@NonNull UploadTask.TaskSnapshot snapshot) {
                        double progressPercent = (100.00*snapshot.getBytesTransferred() / snapshot.getTotalByteCount());
                        PD.setMessage("Progress : " +(int) progressPercent+"%");
                    }
                });
    }
}