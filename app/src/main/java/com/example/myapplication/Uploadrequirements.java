package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Toast;

import org.json.JSONObject;

public class Uploadrequirements extends AppCompatActivity implements JsonResponse{
RadioButton s_available,s_unavailable,babies_p,babies_n;
    String shelter,babies,tool,des;
EditText tools,description;
Button b1;
SharedPreferences sh;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uploadrequirements);

        s_available= findViewById(R.id.s_available);
        s_unavailable = findViewById(R.id.s_unavailable);
        babies_p = findViewById(R.id.present);
        babies_n = findViewById(R.id.absent);
        tools = findViewById(R.id.tools);
        description = findViewById(R.id.des);
        b1 = findViewById(R.id.submit);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(s_available.isChecked()){
                    shelter="available";

                }
                else
                {
                    shelter="Unavailable";
                }
                if(babies_p.isChecked()){
                    babies="Present";

                }
                else
                {
                    babies="Absent";
                }

                tool=tools.getText().toString();
                des=description.getText().toString();
                JsonReq jr = new JsonReq();
                jr.json_response = Uploadrequirements.this;
                String q = "update_requirements?shelter="+shelter+"&babies="+babies+"&tool="+tool+"&des="+des+"&f_id="+Uploadedrequirements.f_id[0]+"&work_id="+Assignedduties.work+"&mate="+ sh.getString("mateid","");
                jr.execute(q);

                startActivity(new Intent(getApplicationContext(),Uploadrequirements.class));
            }
        });

    }

    @Override
    public void response(JSONObject jo) {

        try {

            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")){
                Toast.makeText(this, "Updated Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Uploadedrequirements.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}