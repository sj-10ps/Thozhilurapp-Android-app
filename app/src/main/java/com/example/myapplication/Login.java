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

import org.json.JSONArray;
import org.json.JSONObject;

public class Login extends AppCompatActivity implements JsonResponse{
    Button b1,b2;
    EditText t1,t2;

    SharedPreferences sh;

    public static String username,password,lid,utype;

    public  static String ward_no,mate_id,worker_id,card_no,ward,worker_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        b1=findViewById(R.id.worker_reg);
        b2=findViewById(R.id.login);
        t1=findViewById(R.id.uname);
        t2=findViewById(R.id.pword);


        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());






        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),Registration.class));
            }

        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                username=t1.getText().toString();
                password=t2.getText().toString();

                JsonReq jr = new JsonReq();
                jr.json_response =  Login.this;
                String q = "android_login?username="+username+"&password="+password;
                jr.execute(q);
            }

        });


    }

    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                JSONArray ja=jo.getJSONArray("data");
                lid=ja.getJSONObject(0).getString("login_id");
                utype=ja.getJSONObject(0).getString("user_type");

                SharedPreferences.Editor e = sh.edit();
                e.putString("log_id", lid);
                e.commit();


                if(utype.equalsIgnoreCase("mate")){
                    JSONArray ja1=jo.getJSONArray("data");

                    ward_no=ja1.getJSONObject(0).getString("ward");
                    mate_id=ja1.getJSONObject(0).getString("officer_id");
                    SharedPreferences.Editor h = sh.edit();
                    h.putString("ward", ward_no);
                    h.putString("mateid",mate_id);
                    h.commit();
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(),Matehome.class));
                }
                else if(utype.equalsIgnoreCase("worker")){
                    JSONArray ja2=jo.getJSONArray("data");
                     ward=ja2.getJSONObject(0).getString("ward");
                    worker_id=ja2.getJSONObject(0).getString("worker_id");
                    card_no=ja2.getJSONObject(0).getString("card_no");
                    worker_name=ja2.getJSONObject(0).getString("first_name");

                    SharedPreferences.Editor h = sh.edit();
                    h.putString("workerid", worker_id);
                    h.putString("wcno",card_no);
                    h.putString("wcward",ward);
                    h.putString("w_name",worker_name);


                    h.commit();

                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(),Workerhome.class));
                }


            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }
    }
}