package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Matedutyhistory extends AppCompatActivity implements JsonResponse {
    ListView l1;
    SharedPreferences sh;
    public static String work1;

    String[] e1,e2,e3,e4,e5,e6,e7,stat,work_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matedutyhistory);
        l1=findViewById(R.id.previous);
        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                work1= work_id[position];


                final CharSequence[] items = {"Attendance History","Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Matedutyhistory.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("Attendance History")) {

                            Intent il = new Intent(getApplicationContext(), Mateattendancehistory.class);
                            startActivity(il);

                        }  else if (items[item].equals("cancel")) {
                            dialog.dismiss();

                        }

                    }
                });
                builder.show();

            }

        });
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr = new JsonReq();
        jr.json_response =  Matedutyhistory.this;
        String q = "mate_previous_works?mate_id="+ sh.getString("mateid","");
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
                    e5 = new String[ja.length()];
                    e6 = new String[ja.length()];
                    e7 = new String[ja.length()];
                    work_id = new String[ja.length()];

                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("description");
                        e2[i]=ja.getJSONObject(i).getString("latitude");
                        e3[i]=ja.getJSONObject(i).getString("longitude");
                        e4[i]=ja.getJSONObject(i).getString("image");
                        e5[i]=ja.getJSONObject(i).getString("start_date");
                        e6[i]=ja.getJSONObject(i).getString("end_date");
                        e7[i]=ja.getJSONObject(i).getString("image_proof");
                        work_id[i]=ja.getJSONObject(i).getString("work_id");







                        stat[i]="\nWork Description:"+e1[i] +  "\nLatitude:" + e2[i]+  "\nLongitude:" + e3[i]+  "\nWork Site:" + e4[i]+  "\nAssigned Date:" + e5[i]+  "\nCompleted Date:" + e6[i]+  "\nCompleted Image:" + e7[i];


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