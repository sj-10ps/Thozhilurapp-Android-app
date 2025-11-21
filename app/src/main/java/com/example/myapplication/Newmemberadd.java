package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

import org.json.JSONObject;

public class Newmemberadd extends AppCompatActivity implements JsonResponse{
    EditText fname,lname,dob,phone,email,aadhaar,uname,pword;
    Button submit;
    RadioButton male_btn,female_btn,others_btn;
    String card_no,first_name,last_name,date,gender,phone_no,mail,house,post_of,district,panchayat,ward_no,village,aadhaar_no,ration_no,ration_img,username,password;
    SharedPreferences sh;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_newmemberadd);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        fname=findViewById(R.id.fname);
        lname=findViewById(R.id.lname);
        dob=findViewById(R.id.dob);
        phone=findViewById(R.id.phone);
        email=findViewById(R.id.email);

        aadhaar=findViewById(R.id.aadhaar);

        submit=findViewById(R.id.submit);
        male_btn=findViewById(R.id.male);
        female_btn=findViewById(R.id.female);
        others_btn=findViewById(R.id.others);
        uname=findViewById(R.id.uname);
        pword=findViewById(R.id.pword);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                first_name=fname.getText().toString();
                last_name=lname.getText().toString();
                date=dob.getText().toString();
                if (male_btn.isChecked()) {
                    gender="male";
                } else if (female_btn.isChecked()) {
                    gender="female";
                } else {
                    gender="others";
                }
                phone_no=phone.getText().toString();
                mail=email.getText().toString();
                username=uname.getText().toString();
                password=pword.getText().toString();

                aadhaar_no=aadhaar.getText().toString();



                JsonReq jr = new JsonReq();
                jr.json_response = Newmemberadd.this;
                String q = "newmember_req?c_no="+sh.getString("wcno","")+"&fname="+first_name+"&lname="+last_name+"&dob="+date+"&gender="+gender+"&phone="+phone_no+"&email="+mail+"&aadhaar="+aadhaar_no+"&username="+username+"&password="+password;
                jr.execute(q);





            }
        });


    }
    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Request Registered", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Viewworkercard.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}