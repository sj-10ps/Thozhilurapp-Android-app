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

public class Mustroll extends AppCompatActivity  implements JsonResponse{
    ListView l1;
    SharedPreferences sh;
    public static String work,ward;


    String[] e1,e2,e3,e4,e5,ward_no,work_id,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mustroll);

        l1=findViewById(R.id.current);
        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                work=work_id[position];
                ward=ward_no[position];
                final  CharSequence[] items ={"Upload Morning attendance","Upload Afternoon Attendance","Upload Work Status","Attendance Report","Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Mustroll.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("Upload Morning attendance")){
                            Intent il=new Intent(getApplicationContext(), Morningattendance.class);
                            startActivity(il);

                        }
                        else if (items[item].equals("Upload Afternoon Attendance")) {
                            Intent il=new Intent(getApplicationContext(), Eveningattendance.class);
                            startActivity(il);

                        }
                        else if (items[item].equals("Upload Work Status")) {
                            Intent il=new Intent(getApplicationContext(), Workstatus.class);
                            startActivity(il);

                        }
                        else if (items[item].equals("Attendance Report")) {
                            Intent il=new Intent(getApplicationContext(), Attendancereport.class);
                            startActivity(il);

                        }
                        else if (items[item].equals("cancel")) {
                            dialog.dismiss();

                        }

                    }
                });
                builder.show();

            }

        });


        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        JsonReq jr = new JsonReq();
        jr.json_response =  Mustroll.this;
        String q = "assigned_duties?mate_id="+ sh.getString("mateid","");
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
                    work_id = new String[ja.length()];
                    ward_no = new String[ja.length()];



                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("description");
                        e2[i]=ja.getJSONObject(i).getString("latitude");
                        e3[i]=ja.getJSONObject(i).getString("longitude");
                        e4[i]=ja.getJSONObject(i).getString("image");
                        e5[i]=ja.getJSONObject(i).getString("start_date");
                        work_id[i]=ja.getJSONObject(i).getString("work_id");
                        ward_no[i]=ja.getJSONObject(i).getString("ward");










                        stat[i]="\nWork Description:"+e1[i] +  "\nLatitude:" + e2[i]+  "\nLongitude:" + e3[i]+  "\nWork Site:" + e4[i]+  "\nAssigned Date:" + e5[i];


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

    }}