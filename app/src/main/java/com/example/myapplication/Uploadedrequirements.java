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
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Uploadedrequirements extends AppCompatActivity implements JsonResponse{
    ListView l1;
    Button b1;


    public static Integer[] f_id;
    String[] shelter,tools,babies,description,date,reply,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uploadedrequirements);
        b1=findViewById(R.id.update);
        l1=findViewById(R.id.uploadedrequirements);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                startActivity(new Intent(getApplicationContext(),Uploadrequirements.class));
            }
        });

        JsonReq jr = new JsonReq();
        jr.json_response =  Uploadedrequirements.this;
        String q = "uploaded_requirements?work_id="+ Assignedduties.work;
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



                    shelter=new String[ja.length()];
                    tools = new String[ja.length()];
                    babies = new String[ja.length()];
                    description = new String[ja.length()];
                    date = new String[ja.length()];
                    reply = new String[ja.length()];
                    f_id = new Integer[ja.length()];



                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        shelter[i]=ja.getJSONObject(i).getString("shelter");
                        tools[i]=ja.getJSONObject(i).getString("tools");
                        babies[i]=ja.getJSONObject(i).getString("babies");
                        description[i]=ja.getJSONObject(i).getString("description");
                        date[i]=ja.getJSONObject(i).getString("date");
                        reply[i]=ja.getJSONObject(i).getString("reply");
                        f_id[i]=ja.getJSONObject(i).getInt("feedback_id");











                        stat[i]="\nShelter Availability:"+shelter[i] +  "\nTools Availability:" + tools[i]+  "\nbabies in worksite:" + babies[i]+  "\nOverall Requirements Description:" + description[i]+  "\nReply From Authority:" + reply[i]+  "\nUploaded Date:" + date[i];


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