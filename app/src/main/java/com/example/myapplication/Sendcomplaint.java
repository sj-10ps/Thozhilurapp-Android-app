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

public class Sendcomplaint extends AppCompatActivity implements JsonResponse{
EditText e1;
Button submit;
SharedPreferences sh;
String complaint;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sendcomplaint);
        e1=findViewById(R.id.complaint);
        submit=findViewById(R.id.submit);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                complaint=e1.getText().toString();

                sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                JsonReq jr = new JsonReq();
                jr.json_response = Sendcomplaint.this;
                String q = "worker_sendcomplaint?sender_id="+sh.getString("workerid","")+"&complaint="+complaint+"&mate_id="+Workerassignedduties.mate;
                jr.execute(q);


            }
        });
    }
    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Workerassignedduties.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}