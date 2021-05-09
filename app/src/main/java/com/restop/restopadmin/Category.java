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

public class Category {
    private String Id;
    private String Name;
    private ArrayList<Option> AllOptions;
    interface CategoriesStatus{
        void isChanged();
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

    public static void ReadCategories(final CategoriesStatus categoriesStatus) {
        final ArrayList<Category> AllCategories = new ArrayList<>();

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference().child("Menu");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                categoriesStatus.isChanged();

                AllCategories.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    String name = ds.child("Name").getValue(String.class);

                    if (ds.child("All").exists()) {
                        Option.ReadOptions(ds.getKey(), new Option.OptionsStatus() {
                            @Override
                            public void isLoaded(ArrayList<Option> AllOptions) {
                                AllCategories.add(new Category(ds.getKey(), name,  AllOptions));
                                if (snapshot.getChildrenCount() == AllCategories.size()) categoriesStatus.isLoaded(AllCategories);
                            }
                        });
                    }else{
                        AllCategories.add(new Category(ds.getKey(), name,  new ArrayList<>()));
                        if (snapshot.getChildrenCount() == AllCategories.size()) categoriesStatus.isLoaded(AllCategories);
                    }
                }
                if(!snapshot.hasChildren()) categoriesStatus.isLoaded(AllCategories);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    public static void AddCategory(String name){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").push();
        ref.child("Id").setValue(ref.getKey());
        ref.child("Name").setValue(name);
    }

    public static void EditCategoryName(String id,String name){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(id).child("Name");
        ref.setValue(name);
    }

    public static void DeleteCategory(Category category){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("Menu").child(category.getId());
        for (int i=0;i<category.getAllOptions().size();i++) Option.DeleteOption(category.getId(),category.getAllOptions().get(i));
        ref.removeValue();
    }

}
