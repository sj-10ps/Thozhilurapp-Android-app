package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

public class Registration extends AppCompatActivity {
    EditText card,fname,lname,dob,phone,email,hname,post,dis,panch,ward,villa,aadhaar,rationno,rationimg;
    Button proceed;
    RadioButton male_btn,female_btn,others_btn;
    public static String card_no,first_name,last_name,date,gender,phone_no,mail,house,post_of,district,panchayat,ward_no,village,aadhaar_no,ration_no,ration_img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        card=findViewById(R.id.card);
        fname=findViewById(R.id.fname);
        lname=findViewById(R.id.lname);
        dob=findViewById(R.id.dob);
        phone=findViewById(R.id.phone);
        email=findViewById(R.id.email);
        hname=findViewById(R.id.hname);
        post=findViewById(R.id.post);
        dis=findViewById(R.id.district);
        panch=findViewById(R.id.panchayat);
        ward=findViewById(R.id.ward);
        villa=findViewById(R.id.village);
        aadhaar=findViewById(R.id.aadhaar);
        rationno=findViewById(R.id.rationno);

        proceed=findViewById(R.id.proceed);
        male_btn=findViewById(R.id.male);
        female_btn=findViewById(R.id.female);
        others_btn=findViewById(R.id.others);


        proceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                card_no=card.getText().toString();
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
                house=hname.getText().toString();
                post_of=post.getText().toString();
                district=dis.getText().toString();
                panchayat=panch.getText().toString();
                ward_no=ward.getText().toString();
                village=villa.getText().toString();
                aadhaar_no=aadhaar.getText().toString();
                ration_no=rationno.getText().toString();












                startActivity(new Intent(getApplicationContext(),registration2.class));
            }
        });

    }
}