package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Workstatus extends AppCompatActivity implements JsonResponse {
ListView l1;
public static String aw,card_no;
String[] aw_id,e1,e4,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workstatus);
        l1=findViewById(R.id.workstatus);
        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                aw = aw_id[position];
                card_no = e1[position];

                final CharSequence[] items = {"100% work done", "50% work done", "Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Workstatus.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("100% work done")) {

                            JsonReq jr = new JsonReq();
                            jr.json_response = Workstatus.this;
                            String q = "/full_status?aw_id=" + aw + "&card_no=" + card_no + "&work_id=" + Mustroll.work;

                            jr.execute(q);
                            Intent il = new Intent(getApplicationContext(), Workstatus.class);
                            startActivity(il);

                        } else if (items[item].equals("50% work done")) {
                            JsonReq jr = new JsonReq();
                            jr.json_response = Workstatus.this;
                            String q = "/half_status?aw_id=" + aw + "&card_no=" + card_no + "&work_id=" + Mustroll.work;

                            jr.execute(q);
                            Intent il = new Intent(getApplicationContext(), Workstatus.class);
                            startActivity(il);

                        } else if (items[item].equals("cancel")) {
                            dialog.dismiss();

                        }

                    }
                });
                builder.show();

            }

        });

        JsonReq jr = new JsonReq();
        jr.json_response = Workstatus.this;
        String q = "work_status?work_id=" + Mustroll.work;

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
                    JSONArray ja=(JSONArray)jo.getJSONArray("morning");



                    e1=new String[ja.length()];

                    e4 = new String[ja.length()];
                    aw_id = new String[ja.length()];




                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("card_no");


                        e4[i]=ja.getJSONObject(i).getString("date");


                        aw_id[i]=ja.getJSONObject(i).getString("aw_id");

                        stat[i]="\ncard_no:"+e1[i] +  "\nDate:" + e4[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,stat);
                    l1.setAdapter(ar);

                }
                else if(status.equalsIgnoreCase("p"))
                {
                    Toast.makeText(getApplicationContext(), "Status Uploaded", Toast.LENGTH_LONG).show();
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