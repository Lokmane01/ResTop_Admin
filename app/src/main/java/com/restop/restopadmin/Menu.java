package com.restop.restopadmin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class Menu extends AppCompatActivity {
    CustomAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);


        RecyclerView recyclerView = findViewById(R.id.Menu);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseDatabase.getInstance().getReference().child("Menu").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                Toast.makeText(Menu.this,""+task.getResult().getChildrenCount(),Toast.LENGTH_LONG).show();
            }
        });

        Category.ReadCategories(new Category.Categories() {
            @Override
            public void isLoaded(ArrayList<Category> AllCategories) {
                adapter = new CustomAdapter(AllCategories);
                recyclerView.setAdapter(adapter);
                Toast.makeText(Menu.this,"s= "+AllCategories.size(),Toast.LENGTH_LONG).show();
            }
        });
    }

    public class CustomAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        private ArrayList<Category> AllCategories;
        private ArrayList<Option> AllOptions;
        private int ViewType=0;

        public class ViewHolder0 extends RecyclerView.ViewHolder {
            private final TextView CategoryName;
            private final RecyclerView CategoryOptions;

            public ViewHolder0(View view) {
                super(view);

                CategoryName = view.findViewById(R.id.CategoryName);
                CategoryOptions = view.findViewById(R.id.CategoryOptions);
            }

            public TextView getCategoryName() {
                return CategoryName;
            }
        }

        public class ViewHolder1 extends RecyclerView.ViewHolder {
            private final TextView OptionName;
            private final TextView OptionDescription;
            private final TextView OptionPrice;
            private final ImageView OptionImg;

            public ViewHolder1(View view) {
                super(view);

                OptionName = view.findViewById(R.id.OptionName);
                OptionDescription = view.findViewById(R.id.OptionDescription);
                OptionPrice = view.findViewById(R.id.OptionPrice);
                OptionImg = view.findViewById(R.id.OptionImg);

            }

            public TextView getOptionName() { return OptionName;  }
            public TextView getOptionDescription() { return OptionDescription;  }
            public TextView getOptionPrice() { return OptionPrice;  }
            public ImageView getOptionImg() { return OptionImg;  }
        }

        public CustomAdapter(ArrayList<Category> allCategories) {
            AllCategories = allCategories;
        }
        public CustomAdapter(ArrayList<Option> allOptions,int viewType) {
            AllOptions = allOptions;
            ViewType=viewType;
        }

        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view0 = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_category, parent, false);
            View view1 = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_option, parent, false);

            switch (ViewType){
                case 1:
                    return new ViewHolder1(view1);
                default:
                    return new ViewHolder0(view0);
            }
        }

        @Override
        public void onBindViewHolder(RecyclerView.ViewHolder Holder, final int position) {
            switch (ViewType) {
                case 1:
                    ViewHolder1 viewHolder1=(ViewHolder1) Holder;
                    viewHolder1.getOptionName().setText(AllOptions.get(position).getName());
                    viewHolder1.getOptionDescription().setText(AllOptions.get(position).getDescription());
                    String price = AllOptions.get(position).getPrice() +" DZD";
                    viewHolder1.getOptionPrice().setText(price);
                    //viewHolder1.OptionName.setText(AllOptions.get(position).getName());
                    break;

                default:
                    ViewHolder0 viewHolder0=(ViewHolder0) Holder;
                    viewHolder0.getCategoryName().setText(AllCategories.get(position).getName());

                    viewHolder0.CategoryOptions.setLayoutManager(new LinearLayoutManager(Menu.this));
                    CustomAdapter adapterO = new CustomAdapter(AllCategories.get(position).getAllOptions(),1);
                    viewHolder0.CategoryOptions.setAdapter(adapterO);

                    break;
            }

        }

        @Override
        public int getItemCount() {
            switch (ViewType){
                case 1:
                    return AllOptions.size();
                default:
                    return AllCategories.size();
            }
        }
    }

}


