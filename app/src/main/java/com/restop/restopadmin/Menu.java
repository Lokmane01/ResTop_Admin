package com.restop.restopadmin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class Menu extends AppCompatActivity {
    CustomAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);


        RecyclerView recyclerView = findViewById(R.id.Menu);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Category.ReadCategories(new Category.Categories() {
            @Override
            public void isLoaded(ArrayList<Category> AllCategories) {
                adapter = new CustomAdapter(AllCategories);
                Toast.makeText(Menu.this,"2021 ",Toast.LENGTH_LONG).show();

                for (int i=0;i<AllCategories.size();i++){
                    int finalI = i;
                    Option.ReadOptions(AllCategories.get(i).getId(), new Option.Options() {
                        @Override
                        public void isLoaded(ArrayList<Option> AllOptions) {
                            AllCategories.get(finalI).setAllOptions(AllOptions);

                            if(finalI==AllCategories.size()-1) recyclerView.setAdapter(adapter);
                        }
                    });
                }

            }
        });
    }


    public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.ViewHolder> {

        private ArrayList<Category> AllCategories;

        public class ViewHolder extends RecyclerView.ViewHolder {
            private final TextView CategoryName;
            private final RecyclerView CategoryOptions;

            public ViewHolder(View view) {
                super(view);

                CategoryName = view.findViewById(R.id.CategoryName);
                CategoryOptions = view.findViewById(R.id.CategoryOptions);
            }

            public TextView getTextView() {
                return CategoryName;
            }
        }

        public CustomAdapter(ArrayList<Category> allCategories) {
            AllCategories = allCategories;

        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
            View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_category, viewGroup, false);

            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder viewHolder, final int position) {
            viewHolder.getTextView().setText(AllCategories.get(position).getName());
        }

        @Override
        public int getItemCount() {
            return AllCategories.size();
        }
    }

}


