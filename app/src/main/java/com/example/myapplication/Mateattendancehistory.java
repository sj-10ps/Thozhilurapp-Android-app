package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Mateattendancehistory extends AppCompatActivity implements JsonResponse{
ListView l1;
String[] e1,e2,e3,e4,e5,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mateattendancehistory);

        l1=findViewById(R.id.mateattendancehistory);
        JsonReq jr = new JsonReq();
        jr.json_response = Mateattendancehistory.this;
        String q = "mate_attendancehistory?work_id=" + Matedutyhistory.work1;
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
                        e1[i]=ja.getJSONObject(i).getString("card_no");
                        e2[i]=ja.getJSONObject(i).getString("m_attendance");
                        e3[i]=ja.getJSONObject(i).getString("a_attendance");
                        e4[i]=ja.getJSONObject(i).getString("date");
                        e5[i]=ja.getJSONObject(i).getString("status");









                        stat[i]="\nCard No:"+e1[i] +  "\nMorning Attendance:" + e2[i]+  "\nEvening Attendance:" + e3[i]+  "\nDate:" + e4[i]+  "\nWork Status In %:" + e5[i];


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