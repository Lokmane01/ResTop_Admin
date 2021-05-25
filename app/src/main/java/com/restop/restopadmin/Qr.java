package com.restop.restopadmin;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Qr {
    private String Id;
    private int Price;
    private int Status;
    private ArrayList<Option> Options;

    static class qrOption extends Option{
        private Boolean Select;
        public qrOption(String id, String name, int price, String imgName, String description,Boolean select) {
            super(id, name, price, imgName, description);
            Select=select;
        }
        public Boolean getSelect() {
            return Select;
        }
        public void setSelect(Boolean select) {
            Select = select;
        }
    }
    static class qrCategory extends Category{
        public ArrayList<qrOption> AllqrOptions;

        public qrCategory(String id, String name, int index) {
            super(id, name, index);
        }
        public ArrayList<qrOption> getAllqrOptions() {
            return AllqrOptions;
        }

        public void setAllqrOptions(ArrayList<qrOption> allqrOptions) {
            AllqrOptions = allqrOptions;
        }
    }

    interface QrCode{
        void isQrChanged(int status);
    }

    public Qr() {
    }
    public Qr(String id, int price, int status) {
        Id = id;
        Price = price;
        Status = status;
    }
    public Qr(int price, int status, ArrayList<Option> options) {
        Price = price;
        Status = status;
        Options = options;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public int getPrice() {
        return Price;
    }

    public void setPrice(int price) {
        Price = price;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }

    public ArrayList<Option> getOptions() {
        return Options;
    }

    public void setOptions(ArrayList<Option> options) {
        Options = options;
    }

    public static String AddQr(Qr qr){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("QrCode").push();
        qr.setId(ref.getKey());
        ref.setValue(qr);
        return ref.getKey();
    }
    public static void isQrChanged(String id,QrCode qrCode){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("QrCode").child(id);
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                qrCode.isQrChanged(snapshot.child("status").getValue(int.class));
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}
