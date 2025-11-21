package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Cardworkers extends AppCompatActivity implements JsonResponse{
ListView l1;
SharedPreferences sh;
Button b1;
public static String[] e1,e2,e3,e4,e5,e6,e7,e8,e9,e10,e11,e12,e13,e14,stat,card,village;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cardworkers);
        l1=findViewById(R.id.workers);



        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr = new JsonReq();
        jr.json_response =  Cardworkers.this;
        String q = "view_cardworkers?card_no="+ sh.getString("wcno","");
        jr.execute(q);

    }
    public void response(JSONObject jo) {

        try{
            String status=jo.getString("status");
            String method=jo.getString("method");
            if(method.equalsIgnoreCase("view"))
            {
                if(status.equalsIgnoreCase("success"))
                {
                    JSONArray ja=(JSONArray)jo.getJSONArray("data");



                    e1 = new String[ja.length()];
                    e2 = new String[ja.length()];
                    e3 = new String[ja.length()];
                    e4 = new String[ja.length()];
                    e5 = new String[ja.length()];
                    e6 = new String[ja.length()];
                    e7 = new String[ja.length()];
                    e8 = new String[ja.length()];
                    e9 = new String[ja.length()];
                    e10 = new String[ja.length()];
                    e11 = new String[ja.length()];
                    e12 = new String[ja.length()];
                    e13 = new String[ja.length()];
                    e14 = new String[ja.length()];
                    card = new String[ja.length()];
                    village = new String[ja.length()];


                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("first_name");
                        e2[i]=ja.getJSONObject(i).getString("last_name");
                        e3[i]=ja.getJSONObject(i).getString("dob");
                        e4[i]=ja.getJSONObject(i).getString("gender");
                        e5[i]=ja.getJSONObject(i).getString("phone");
                        e6[i]=ja.getJSONObject(i).getString("email");
                        e7[i]=ja.getJSONObject(i).getString("house");
                        e8[i]=ja.getJSONObject(i).getString("post");
                        e9[i]=ja.getJSONObject(i).getString("district");
                        e10[i]=ja.getJSONObject(i).getString("panchayat");
                        e11[i]=ja.getJSONObject(i).getString("ward");
                        e12[i]=ja.getJSONObject(i).getString("aadhaar");
                        e13[i]=ja.getJSONObject(i).getString("ration_no");

                        card[i]=ja.getJSONObject(i).getString("card_no");
                        village[i]=ja.getJSONObject(i).getString("village");

                        stat[i]="\nFirst Name:"+e1[i] +  "\nSecond Name:" + e2[i]+  "\nDate of Birth:" + e3[i]+  "\nGender:" + e4[i]+  "\nPhone Number:" + e5[i]+  "\nEmail:" + e6[i]+  "\nHouse Name:" + e7[i]+  "\nPost Office:" + e8[i]+  "\nDistrict:" + e9[i]+  "\nPanchayat:" + e10[i]+ "\nWard:" + e11[i]+  "\nAadhaar Number :" + e12[i]+  "\nRation Card No:" + e13[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,stat);
                    l1.setAdapter(ar);

                }
                else
                {
                    Toast.makeText(getApplicationContext(), "No messages", Toast.LENGTH_LONG).show();
                }
            }

        }
        catch(Exception e){

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}