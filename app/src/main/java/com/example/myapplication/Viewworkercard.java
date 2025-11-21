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

public class Viewworkercard extends AppCompatActivity implements JsonResponse{
ListView l1;
SharedPreferences sh;
Button b1,b2;
public static String[] card_no,ward,days,ration,stats;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewworkercard);
        l1=findViewById(R.id.viewworkercard);
        b1=findViewById(R.id.members);
        b2=findViewById(R.id.editcard);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr = new JsonReq();
        jr.json_response =  Viewworkercard.this;
        String q = "view_workcard?card_no="+ sh.getString("wcno","");
        jr.execute(q);


        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Cardworkers.class));

            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Editcard.class));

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



                    card_no=new String[ja.length()];
                    ward= new String[ja.length()];
                     days= new String[ja.length()];
                    ration= new String[ja.length()];
                    stats=new String[ja.length()];


                    for(int i=0;i<ja.length();i++)
                    {
                        card_no[i]=ja.getJSONObject(i).getString("card_no");
                        ward[i]=ja.getJSONObject(i).getString("ward");
                        days[i]=ja.getJSONObject(i).getString("work_days");
                        ration[i]=ja.getJSONObject(i).getString("ration_no");






                        stats[i]="\nCard No:"+card_no[i] +  "\nWard:" + ward[i]+  "\nNo Of Days Worked:" + days[i]+  "\nRation Card No:" + ration[i];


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