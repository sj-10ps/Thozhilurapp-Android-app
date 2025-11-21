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

import org.json.JSONObject;

import java.util.Locale;

public class Editmate extends AppCompatActivity implements JsonResponse{

    EditText f_name, lname, dob, phone, email, hname, post, dis, panch, ward;
    RadioButton male_btn, female_btn, others_btn;
    Button submit;
    SharedPreferences sh;
    String first_name, last_name, date,ph_no, mail, house, post_of, gender,district, panchayat, ward_no;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editmate);
        f_name = findViewById(R.id.fname);
        lname = findViewById(R.id.lname);
        dob = findViewById(R.id.dob);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        hname = findViewById(R.id.hname);
        post = findViewById(R.id.post);
        dis = findViewById(R.id.district);
        panch = findViewById(R.id.panchayat);
        ward = findViewById(R.id.ward);
        male_btn = findViewById(R.id.male);
        female_btn = findViewById(R.id.female);
        others_btn = findViewById(R.id.others);


        f_name.setText(Mateprofile.first_name[0]);
        lname.setText(Mateprofile.last_name[0]);
        dob.setText(Mateprofile.dob[0]);
        email.setText(Mateprofile.email[0]);
        phone.setText(Mateprofile.phone[0]);
        hname.setText(Mateprofile.house[0]);
        post.setText(Mateprofile.post[0]);
        dis.setText(Mateprofile.dis[0]);
        panch.setText(Mateprofile.panch[0]);
        ward.setText(Mateprofile.ward[0]);


        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());



        submit=findViewById(R.id.submit);


        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                first_name=f_name.getText().toString();
                last_name=lname.getText().toString();
                date=dob.getText().toString();
                mail=email.getText().toString();
                ph_no=phone.getText().toString();
                house=hname.getText().toString();
                post_of=post.getText().toString();
                district=dis.getText().toString();
                panchayat=panch.getText().toString();
                ward_no=ward.getText().toString();

                if (male_btn.isChecked()) {
                    gender="male";
                } else if (female_btn.isChecked()) {
                    gender="female";
                }
                else
                {
                    gender="others";
                }

                JsonReq jr = new JsonReq();
                jr.json_response = Editmate.this;
                String q = "edit_mate?fname="+first_name+"&lname="+last_name+"&dob="+date+"&gender="+gender+"&phone="+ph_no+"&email="+mail+"&house="+house+"&post="+post_of+"&district="+district+"&panchayat="+panchayat+"&ward="+ward_no+"&login_id="+sh.getString("log_id","");
                jr.execute(q);

            }

        });
    }

    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Updated Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Mateprofile.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }


}