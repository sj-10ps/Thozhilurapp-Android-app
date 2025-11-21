package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONObject;

public class Editcard extends AppCompatActivity implements JsonResponse{
    EditText e1;
    TextView t1;
    Button submit;
    SharedPreferences sh;
    String bank;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editcard);
        e1 = findViewById(R.id.bank_no);
        t1 = findViewById(R.id.card_no);


        t1.setText(Viewworkercard.card_no[0]);

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());



        submit=findViewById(R.id.submit);


        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bank=e1.getText().toString();


                JsonReq jr = new JsonReq();
                jr.json_response = Editcard.this;
                String q = "edit_wc?bank="+bank+"&card="+sh.getString("wcno","");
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
                startActivity(new Intent(getApplicationContext(),Viewworkercard.class));
            }


        } catch (Exception e) {

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }

}