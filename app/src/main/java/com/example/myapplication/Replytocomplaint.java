package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONObject;

public class Replytocomplaint extends AppCompatActivity implements  JsonResponse{
TextView t1;
EditText e1;
Button b1;
String reply;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_replytocomplaint);
        t1=findViewById(R.id.complaint);
        e1=findViewById(R.id.reply);
        b1=findViewById(R.id.submit);
        t1.setText(Viewcomplaints.complaint);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reply=e1.getText().toString();




                JsonReq jr = new JsonReq();
                jr.json_response = Replytocomplaint.this;
                String q = "mate_reply_complaint?complaint_id="+Viewcomplaints.complaint_id+"&reply="+reply;
                jr.execute(q);

            }

        });


    }
    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Replied Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Viewcomplaints.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}