package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Workerinsurance extends AppCompatActivity implements JsonResponse{
    ListView l1;
    SharedPreferences sh;

    String[] e1,e2,e3,e4,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workerinsurance);
        l1=findViewById(R.id.insurance);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr=new JsonReq();
        jr.json_response=Workerinsurance.this;
        String q="worker_insurance?card_no="+sh.getString("wcno","");
        jr.execute(q);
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
                    JSONArray ja=(JSONArray)jo.getJSONArray("data");



                    e1=new String[ja.length()];
                    e2 = new String[ja.length()];
                    e3 = new String[ja.length()];
                    e4 = new String[ja.length()];






                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("worker_name");
                        e2[i]=ja.getJSONObject(i).getString("amount");
                        e3[i]=ja.getJSONObject(i).getString("description");
                        e4[i]=ja.getJSONObject(i).getString("date");














                        stat[i]="\nWorker name:"+e1[i] +  "\nInsurance Amount:" + e2[i]+ "\nDescription:" + e3[i]+  "\nDate Granted:" + e4[i];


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