package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.json.JSONException;
import org.json.JSONObject;

public class registration2 extends AppCompatActivity implements JsonResponse {
    Button submit;
    EditText e1,e2;
    String  username,password;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration2);
        e1=findViewById(R.id.uname);
        e2=findViewById(R.id.pword);
        submit=findViewById(R.id.submit);


        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                username=e1.getText().toString();
                password=e2.getText().toString();

                JsonReq jr = new JsonReq();
                jr.json_response = registration2.this;
                String q = "worker_reg?c_no="+Registration.card_no+"&fname="+Registration.first_name+"&lname="+Registration.last_name+"&dob="+Registration.date+"&gender="+Registration.gender+"&phone="+Registration.phone_no+"&email="+Registration.mail+"&house="+Registration.house+"&post="+Registration.post_of+"&district="+Registration.district+"&panchayat="+Registration.panchayat+"&ward="+Registration.ward_no+"&village="+Registration.village+"&aadhaar="+Registration.aadhaar_no+"&ration_no="+Registration.ration_no+"&username="+username+"&password="+password;
                jr.execute(q);


            }

        });
    }


    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Register Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Login.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}