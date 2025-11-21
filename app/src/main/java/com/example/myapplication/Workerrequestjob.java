package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.json.JSONObject;


public class Workerrequestjob extends AppCompatActivity implements JsonResponse{
EditText e1;
Button b1;
SharedPreferences sh;
String des;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workerrequestjob);

        b1=findViewById(R.id.submit);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                JsonReq jr = new JsonReq();
                jr.json_response = Workerrequestjob.this;
                String q = "request_job?card_no=" + sh.getString("wcno", "") + "&ward=" + sh.getString("wcward", "");
                jr.execute(q);
            }
        });
    }
    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Requested Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Workerrequestjob.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}