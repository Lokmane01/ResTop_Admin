package com.restop.restopadmin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Qr_Generator extends AppCompatActivity {
    ArrayList<Category> AllCategories;
    CustomAdapter adapter;
    RecyclerView recyclerView;
    ProgressBar progressBar;
    LinearLayout VMenu;

    class qrOption extends Option{
        public qrOption(String id, String name, int price, String imgName, String description,Boolean select) {
            super(id, name, price, imgName, description);
            Select=select;
        }
        private Boolean Select;
        public Boolean getSelect() {
            return Select;
        }
        public void setSelect(Boolean select) {
            Select = select;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr__generator);

        LinearLayout Menu=findViewById(R.id.nMenu);
        Menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Qr_Generator.this,Menu.class);
                startActivity(intent);
                finish();
            }
        });
        progressBar=findViewById(R.id.progressBar);
        VMenu=findViewById(R.id.VMenu);

        recyclerView = findViewById(R.id.Menu);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        final Boolean[] c = {false};
        DatabaseReference connectedRef = FirebaseDatabase.getInstance().getReference(".info/connected");
        connectedRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                boolean connected = snapshot.getValue(Boolean.class);
                if (connected && !c[0]) {
                    Refresh();
                    c[0] =true;
                } else {
                    progressBar.setVisibility(View.VISIBLE);
                    VMenu.setVisibility(View.INVISIBLE);
                    c[0]=false;
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    public void Refresh(){
        Category.ReadCategories(new Category.CategoriesStatus() {
            @Override
            public void isLoaded(ArrayList<Category> allCategories) {
                ArrayList<Category> all=Category.OrderCategories(allCategories);
                ArrayList<qrOption> allO;
                Option o;
                for (int i=0;i<all.size();i++){
                    AllCategories.add(all.get(i));
                    allO=new ArrayList<>();
                    for (int j=0;j<all.get(i).getAllOptions().size();j++){
                        o=new qrOption(all.get(i).getAllOptions().get(j);
                        allO.add());
                    }
                }


                adapter = new CustomAdapter();
                recyclerView.setAdapter(adapter);
                progressBar.setVisibility(View.INVISIBLE);
                VMenu.setVisibility(View.VISIBLE);
            }
        });
    }

    public class CustomAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private int ViewType=0;
        private int CategoryIndex;

        public class ViewHolder0 extends RecyclerView.ViewHolder {
            private final TextView CategoryName;
            private final RecyclerView CategoryOptions;

            public ViewHolder0(View view) {
                super(view);

                CategoryName = view.findViewById(R.id.CategoryName);
                CategoryOptions = view.findViewById(R.id.CategoryOptions);
            }

            public RecyclerView getCategoryOptions() { return CategoryOptions;    }
            public TextView getCategoryName() {  return CategoryName;  }
        }

        public class ViewHolder1 extends RecyclerView.ViewHolder {
            private final TextView OptionName;
            private final TextView OptionPrice;
            private final CheckBox OptionSelect;

            public ViewHolder1(View view) {
                super(view);

                OptionName = view.findViewById(R.id.OptionName);
                OptionPrice = view.findViewById(R.id.OptionPrice);
                OptionSelect = view.findViewById(R.id.OptionSelect);

            }

            public TextView getOptionName() { return OptionName;  }
            public TextView getOptionPrice() { return OptionPrice;  }
            public CheckBox getOptionSelect() { return OptionSelect;  }
        }


        public CustomAdapter() {
        }
        public CustomAdapter(int viewType) {
            ViewType=viewType;
        }
        public CustomAdapter(int viewType, int categoryIndex) {
            ViewType=viewType;
            CategoryIndex=categoryIndex;
        }

        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view0 = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_category_, parent, false);
            View view1 = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_option_, parent, false);

            switch (ViewType){
                case 1:
                    return new CustomAdapter.ViewHolder1(view1);
                default:
                    return new CustomAdapter.ViewHolder0(view0);
            }
        }

        @Override
        public void onBindViewHolder(RecyclerView.ViewHolder Holder, final int position) {
            switch (ViewType) {
                case 1:
                    CustomAdapter.ViewHolder1 viewHolder1=(CustomAdapter.ViewHolder1) Holder;
                    viewHolder1.getOptionName().setText(AllCategories.get(CategoryIndex).getAllOptions().get(position).getName());
                    String price = AllCategories.get(CategoryIndex).getAllOptions().get(position).getPrice() +" DZD";
                    viewHolder1.getOptionPrice().setText(price);

                    viewHolder1.getOptionSelect().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                        }
                    });

                    break;
                default:
                    CustomAdapter.ViewHolder0 viewHolder0=(CustomAdapter.ViewHolder0) Holder;
                    viewHolder0.getCategoryName().setText(AllCategories.get(position).getName());

                    viewHolder0.getCategoryOptions().setLayoutManager(new LinearLayoutManager(Qr_Generator.this));
                    CustomAdapter adapterO = new CustomAdapter(1,position);
                    viewHolder0.getCategoryOptions().setAdapter(adapterO);
                    break;
            }

        }

        @Override
        public int getItemCount() {
            switch (ViewType){
                case 1:
                    return AllCategories.get(CategoryIndex).getAllOptions().size();
                default:
                    return AllCategories.size();
            }
        }
    }
}