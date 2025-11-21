package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Workerhome extends AppCompatActivity {
    Button b1,b2,b3,b4,b5,b6,b7,b8;
    TextView t1;
    SharedPreferences sh;
    String worker_name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workerhome);
        b1=findViewById(R.id.workerlogout);
        b2=findViewById(R.id.viewwc);
        b3=findViewById(R.id.requestjob);
        b4=findViewById(R.id.workerattendance);
        b5=findViewById(R.id.assigned);
        b6=findViewById(R.id.complaints);
        b7=findViewById(R.id.wage);
        b8=findViewById(R.id.insurance);
         t1=findViewById(R.id.workerId);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        worker_name=sh.getString("w_name","");
         t1.setText(worker_name);



        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Login.class));

            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Viewworkercard.class));

            }
        });

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerrequestjob.class));

            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerattendance.class));

            }
        });
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerassignedduties.class));

            }
        });
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerviewcomplaint.class));

            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerwage.class));

            }
        });
        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Workerinsurance.class));

            }
        });


    }
}