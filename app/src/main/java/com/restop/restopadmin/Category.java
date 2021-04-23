package com.restop.restopadmin;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class Category {
    private String Id;
    private String Name;
    private ArrayList<Option> AllOptions;
    interface Categories{
        void isLoaded(ArrayList<Category> AllCategories);
    }

    public Category() {
    }
    public Category(String name, ArrayList<Option> allOptions) {
        Name = name;
        AllOptions = allOptions;
    }
    public Category(String id, String name, ArrayList<Option> allOptions) {
        Id = id;
        Name = name;
        AllOptions = allOptions;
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

    public ArrayList<Option> getAllOptions() {
        return AllOptions;
    }

    public void setAllOptions(ArrayList<Option> allOptions) {
        AllOptions = allOptions;
    }

    public static void ReadCategory(Categories categories){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu");
        ref.get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                ArrayList<Category> AllCategories=new ArrayList<>();
                for(DataSnapshot ds:task.getResult().getChildren()){
                    String name=task.getResult().child("Name").toString();
                    Option.ReadOptions(ds.getKey(), new Option.Options() {
                        @Override
                        public void isLoaded(ArrayList<Option> AllOptions) {
                            AllCategories.add(new Category(task.getResult().getKey().toString(),name,AllOptions));
                        }
                    });
                }
                categories.isLoaded(AllCategories);
            }
        });
    }

    public static void AddCategory(String name){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").push().child("Name");
        ref.setValue(name);
    }

    public static void EditCategory(String id,String name){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id).child("Name");
        ref.setValue(name);
    }

    public static void DeleteCategory(String id){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id);
        ref.removeValue();
    }

}
