package com.restop.restopadmin;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Qr {
    private String Id;
    private int Price;
    private int Status;

    interface QrCode{
        void isQrChanged(Qr qr);
    }

    public Qr() {
    }
    public Qr(String id, int price, int status) {
        Id = id;
        Price = price;
        Status = status;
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

    public void AddQr(Qr qr){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("QrCode").push();
        ref.setValue(qr);
    }
    public void isQrChanged(String id,QrCode qrCode){
        DatabaseReference ref= FirebaseDatabase.getInstance().getReference().child("QrCode").child(id);
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                qrCode.isQrChanged(snapshot.getValue(Qr.class));
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}
