package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.json.JSONObject;

public class Accidentreporting extends AppCompatActivity implements JsonResponse {
    EditText e1, e2, e3;
    Button b1;
    String card_no, report, name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accidentreporting);

        e1 = findViewById(R.id.card);
        e2 = findViewById(R.id.report);
        e3 = findViewById(R.id.w_name);
        b1 = findViewById(R.id.submit);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                card_no = e1.getText().toString().trim();
                report = e2.getText().toString().trim();
                name = e3.getText().toString().trim();

                // Check if any field is empty
                if (card_no.isEmpty() || report.isEmpty() || name.isEmpty()) {
                    Toast.makeText(Accidentreporting.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                    return;  // Exit early if validation fails
                }

                // Creating the query string properly
                String q = "accident_reporting?card_no=" + card_no + "&report=" + report + "&work_id=" + Workrequirements.work1 + "&w_name=" + name;

                // Create and execute the JSON request
                JsonReq jr = new JsonReq();
                jr.json_response = Accidentreporting.this;
                jr.execute(q);
            }
        });
    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(this, "Uploaded Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(), Matehome.class));
            } else {
                Toast.makeText(getApplicationContext(), "Failed to upload", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }
    }
}