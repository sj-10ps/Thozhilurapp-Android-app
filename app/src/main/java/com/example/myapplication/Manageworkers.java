package com.example.myapplication;

import androidx.appcompat.app.AlertDialog;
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

public class Manageworkers extends AppCompatActivity implements JsonResponse {

 ListView l1;
 SharedPreferences sh;
 String [] e1,e2,e3,e4,e5,stat;

 public static String cardno1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manageworkers);
        l1=findViewById(R.id.workerprofile);

        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                cardno1=e2[position];
                final  CharSequence[] items ={"View Details","Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Manageworkers.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("View Details")){
                            Intent il=new Intent(getApplicationContext(), Workerdetails.class);
                            startActivity(il);

                        } else if (items[item].equals("Cancel")) {
                            dialog.dismiss();
                        }
                    }
                });
                builder.show();

         }

        });

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());




        JsonReq jr = new JsonReq();
        jr.json_response =  Manageworkers.this;
        String q = "manage_workers?ward="+ sh.getString("ward","");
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

                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("ward");
                        e2[i]=ja.getJSONObject(i).getString("card_no");
                        e3[i]=ja.getJSONObject(i).getString("work_days");
                        e4[i]=ja.getJSONObject(i).getString("ration_no");



                        stat[i]="\nWard No:"+e1[i] +  "\nCard No:" + e2[i]+  "\nDays Worked:" + e3[i]+  "\nRation Card No:" + e4[i];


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