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

public class Mateprofile extends AppCompatActivity implements JsonResponse{

    ListView l1;
    Button b1;


    public  static String ward_no,mate_id;
    public static String[]  first_name,last_name,stats,dob,gender,phone,email,house,post,dis,panch,ward;
    SharedPreferences sh;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mateprofile);

        l1=findViewById(R.id.viewprofile);
        b1=findViewById(R.id.editmate);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());




        JsonReq jr = new JsonReq();
        jr.json_response =  Mateprofile.this;
        String q = "view_mate_profile?loginid="+ sh.getString("log_id","");
        jr.execute(q);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Editmate.class));

            }
        });

    }



    @Override
    public void response(JSONObject jo) {

        try{
            String status=jo.getString("status");
            String method=jo.getString("method");
            if(method.equalsIgnoreCase("view"))
            {
                if(status.equalsIgnoreCase("success"))
                {
                    JSONArray ja=jo.getJSONArray("data");

                    ward_no=ja.getJSONObject(0).getString("ward");
                    mate_id=ja.getJSONObject(0).getString("officer_id");
                    SharedPreferences.Editor h = sh.edit();
                    h.putString("ward", ward_no);
                    h.putString("mateid",mate_id);
                    h.commit();

                    first_name=new String[ja.length()];
                    stats = new String[ja.length()];
                    last_name = new String[ja.length()];
                    dob = new String[ja.length()];
                    gender = new String[ja.length()];
                    phone = new String[ja.length()];
                    email = new String[ja.length()];
                    house = new String[ja.length()];
                    post = new String[ja.length()];
                    dis = new String[ja.length()];
                    panch = new String[ja.length()];
                    ward = new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        first_name[i]=ja.getJSONObject(i).getString("first_name");
                        last_name[i]=ja.getJSONObject(i).getString("last_name");
                        dob[i]=ja.getJSONObject(i).getString("dob");
                        gender[i]=ja.getJSONObject(i).getString("gender");
                        phone[i]=ja.getJSONObject(i).getString("phone");
                        email[i]=ja.getJSONObject(i).getString("email");
                        house[i]=ja.getJSONObject(i).getString("house");
                        post[i]=ja.getJSONObject(i).getString("post");
                        dis[i]=ja.getJSONObject(i).getString("district");
                        panch[i]=ja.getJSONObject(i).getString("panchayat");
                        ward[i]=ja.getJSONObject(i).getString("ward");





                        stats[i]="\nFirst Name:"+first_name[i] +  "\nLast Name:" + last_name[i]+  "\nDate of Birth:" + dob[i]+  "\nGender:" + gender[i]+  "\nPhone:" + phone[i]+  "\nEmail:" + email[i]+  "\nHouse:" + house[i]+  "\nPost Office:" + post[i]+  "\nDistrict:" + dis[i]+  "\nPanchayat:" + panch[i]+  "\nWard:" + ward[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,stats);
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