package com.restop.restopadmin;

import android.content.Context;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Notification {

    interface NotificationI{
        void isSent(Boolean ok);
    }

    public static void sendNotification(Context context, String title, String text,NotificationI notificationI) {
        RequestQueue mRequestQue = Volley.newRequestQueue(context);
        final String URL = "https://fcm.googleapis.com/fcm/send";
        JSONObject json = new JSONObject();
        try {
            json.put("to","/topics/"+"Notification");
            JSONObject notificationObj = new JSONObject();
            notificationObj.put("title",title);
            notificationObj.put("body",text);
            json.put("notification",notificationObj);


            JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, URL,
                    json,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            notificationI.isSent(true);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            notificationI.isSent(false);
                        }
                    })
            {
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    Map<String,String> header = new HashMap<>();
                    header.put("content-type","application/json");
                    header.put("authorization","key=AAAAYO1D3cg:APA91bFblmwrhf7dg-RjXhhY0yvfriavjq_nJMGoiseYTz5pYr1VX0fhT7R00bWvYb6_HWrq8Z0CHCHNkzvumncpXyuns518PXfJLayfv3Mh3veTEl_Q2g2icM3yFFqQOJiNHtPCk7zv\t\n");
                    return header;
                }
            };
            mRequestQue.add(request);
        }
        catch (JSONException e){
            e.printStackTrace();
        }
    }
}
