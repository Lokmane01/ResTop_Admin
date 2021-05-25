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
import android.widget.Button;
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
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;

import java.util.ArrayList;

public class Qr_Generator extends AppCompatActivity {
    ArrayList<Qr.qrCategory> AllCategories;
    CustomAdapter adapter;
    RecyclerView recyclerView;
    ProgressBar progressBar;
    LinearLayout VMenu;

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
        VMenu=findViewById(R.id.VMenu_);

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

        CheckBox PWP=findViewById(R.id.PWP);

        Button QRbtn=findViewById(R.id.QR_btn);
        QRbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<Option> os=new ArrayList<>();
                Qr.qrOption o;
                for (int i=0;i<AllCategories.size();i++)
                    for (int j=0;j<AllCategories.get(i).getAllqrOptions().size();j++)
                        if(AllCategories.get(i).getAllqrOptions().get(j).getSelect()){
                            o=AllCategories.get(i).getAllqrOptions().get(j);
                            os.add(new Option(o.getId(),o.getName(),o.getPrice(),o.getImgName(),o.getDescription()));
                        }
                if(os.size()>0) {
                    if (PWP.isChecked()) G_QR(Qr.AddQr(new Qr(r(), 1, os)));
                    else G_QR(Qr.AddQr(new Qr(r(), 0, os)));
                }
            }
        });
    }

    public int r(){
        TextView Total=findViewById(R.id.total);
        int T=0;

        for (int i=0;i<AllCategories.size();i++)
            for (int j=0;j<AllCategories.get(i).getAllqrOptions().size();j++)
                if(AllCategories.get(i).getAllqrOptions().get(j).getSelect()) T+=AllCategories.get(i).getAllqrOptions().get(j).getPrice();
        Total.setText("Total: "+String.valueOf(T)+" Dzd");

        return T;
    }
    public void Refresh(){
        Category.ReadCategories(new Category.CategoriesStatus() {
            @Override
            public void isLoaded(ArrayList<Category> allCategories) {
                ArrayList<Category> all=Category.OrderCategories(allCategories);
                AllCategories=new ArrayList<>();
                ArrayList<Qr.qrOption> allO;
                Option o;
                for (int i=0;i<all.size();i++){
                    AllCategories.add(new Qr.qrCategory(all.get(i).getId(),all.get(i).getName(),all.get(i).getIndex()));
                    allO=new ArrayList<>();
                    for (int j=0;j<all.get(i).getAllOptions().size();j++){
                        o=all.get(i).getAllOptions().get(j);
                        allO.add(new Qr.qrOption(o.getId(),o.getName(),o.getPrice(),o.getImgName(),o.getDescription(),false));
                    }
                    AllCategories.get(i).setAllqrOptions(allO);
                }


                adapter = new CustomAdapter();
                recyclerView.setAdapter(adapter);
                progressBar.setVisibility(View.INVISIBLE);
                VMenu.setVisibility(View.VISIBLE);
            }
        });
    }



    public void G_QR(String id){
        if (id=="") id="0";
        String s=id;
        ImageView img=findViewById(R.id.QR_img);
        try {
            img.setImageBitmap(encodeAsBitmap(id));
        } catch (WriterException e) {
            e.printStackTrace();
        }
        /*
        qr_s.setText("Waiting");
        ref.child(QR.getCode()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                int status=snapshot.child("status").getValue(int.class);
                if(status==0){
                    qr_s.setText("Waiting");
                }else if(status==1){
                    qr_s.setText("Points added successfully");
                }else if(status==2){
                    qr_s.setText("Payment was successful");
                }else if(status==3){
                    qr_s.setText("Not enough points");
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
        */
    }


    Bitmap encodeAsBitmap(String str) throws WriterException {
        BitMatrix result;
        try {
            result = new MultiFormatWriter().encode(str,
                    BarcodeFormat.QR_CODE, 196, 196, null);
        } catch (IllegalArgumentException iae) {
            return null;
        }
        int w = result.getWidth();
        int h = result.getHeight();
        int[] pixels = new int[w * h];
        for (int y = 0; y < h; y++) {
            int offset = y * w;
            for (int x = 0; x < w; x++) {
                pixels[offset + x] = result.get(x, y) ? getResources().getColor(R.color.black) : getResources().getColor(R.color.white);
            }
        }
        Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        bitmap.setPixels(pixels, 0, 196, 0, 0, w, h);
        return bitmap;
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
                    viewHolder1.getOptionName().setText(AllCategories.get(CategoryIndex).getAllqrOptions().get(position).getName());
                    String price = AllCategories.get(CategoryIndex).getAllqrOptions().get(position).getPrice() +" DZD";
                    viewHolder1.getOptionPrice().setText(price);

                    viewHolder1.getOptionSelect().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                        @Override
                        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                            AllCategories.get(CategoryIndex).getAllqrOptions().get(position).setSelect(isChecked);
                            r();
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
                    return AllCategories.get(CategoryIndex).getAllqrOptions().size();
                default:
                    return AllCategories.size();
            }
        }
    }
}