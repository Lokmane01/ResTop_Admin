package com.restop.restopadmin;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Option {
    private String Id;
    private String Name;
    private int Price;
    private String ImgName;
    private String Description;

    interface Options{
        void isLoaded(ArrayList<Option> AllOptions);
    }

    public Option() {

    }

    public Option(String id, String name, int price, String imgName, String description) {
        Id = id;
        Name = name;
        Price = price;
        ImgName = imgName;
        Description = description;
    }

    public Option(String name, int price, String imgName, String description) {
        Name = name;
        Price = price;
        ImgName = imgName;
        Description = description;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getPrice() {
        return Price;
    }

    public void setPrice(int price) {
        Price = price;
    }

    public String getImgName() {
        return ImgName;
    }

    public void setImgName(String imgName) {
        ImgName = imgName;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }
    public static void ReadOptions(String id,Options options) {
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id).child("All");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                ArrayList<Option> AllOptions = new ArrayList<>();
                for (DataSnapshot ds:snapshot.getChildren()) {
                    AllOptions.add(ds.getValue(Option.class));
                }
                options.isLoaded(AllOptions);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        /*
        ref.get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {

                ArrayList<Option> AllOptions = new ArrayList<>();
                for (DataSnapshot ds:task.getResult().getChildren()) {
                    AllOptions.add(ds.getValue(Option.class));
                }
                options.isLoaded(AllOptions);
            }
        });
        */
    }

    public static void AddOption(String id,Option option){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id).child("All").push();
        option.setId(ref.getKey());
        ref.setValue(option);
    }

    public static void EditOption(String id,String idOp,Option option){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id).child("All").child(idOp);
        ref.setValue(option);
    }
}
