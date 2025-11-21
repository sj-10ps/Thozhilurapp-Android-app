package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Workerattendance extends AppCompatActivity implements JsonResponse{
TableLayout tableLayout;
SharedPreferences sh;
String[] e2,e3,e4,e5,e6,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workerattendance);
        tableLayout=findViewById(R.id.workerattendance);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr=new JsonReq();
        jr.json_response=Workerattendance.this;
        String q="worker_attendance?card_no="+sh.getString("wcno","");
        jr.execute(q);
    }
    @Override
    public void response(JSONObject jo) {

        try {
            String status = jo.getString("status");
            String method = jo.getString("method");

            if (method.equalsIgnoreCase("view")) {
                if (status.equalsIgnoreCase("success")) {
                    JSONArray ja = jo.getJSONArray("data");

                    // Find the TableLayout where data will be added

                    tableLayout.removeAllViews();  // Clear any existing rows

                    // Create header row
                    TableRow headerRow = new TableRow(this);
                    String[] headers = {"Work details","Morning Attendance", "Evening Attendance", "Date","Work Status In %"};

                    // Add header cells to headerRow
                    for (String header : headers) {
                        TextView headerText = new TextView(this);
                        headerText.setText(header);
                        headerText.setPadding(16, 8, 16, 8);
                        headerText.setTextSize(16);
                        headerRow.addView(headerText);
                    }
                    // Add header row to TableLayout
                    tableLayout.addView(headerRow);

                    // Populate table with data rows
                    for (int i = 0; i < ja.length(); i++) {
                        JSONObject data = ja.getJSONObject(i);

                        // Create a new TableRow for each data entry
                        TableRow dataRow = new TableRow(this);

                        // Add data cells to the dataRow
                        TextView wageBillStatus = new TextView(this);
                        wageBillStatus.setText(data.getString("description"));
                        wageBillStatus.setPadding(16, 8, 16, 8);
                        dataRow.addView(wageBillStatus);

                        TextView morningAttendance = new TextView(this);
                        morningAttendance.setText(data.getString("m_attendance"));
                        morningAttendance.setPadding(16, 8, 16, 8);
                        dataRow.addView(morningAttendance);

                        TextView eveningAttendance = new TextView(this);
                        eveningAttendance.setText(data.getString("a_attendance"));
                        eveningAttendance.setPadding(16, 8, 16, 8);
                        dataRow.addView(eveningAttendance);

                        TextView date = new TextView(this);
                        date.setText(data.getString("date"));
                        date.setPadding(16, 8, 16, 8);
                        dataRow.addView(date);

                        TextView workStatus = new TextView(this);
                        workStatus.setText(data.getString("status"));
                        workStatus.setPadding(16, 8, 16, 8);
                        dataRow.addView(workStatus);



                        // Add the dataRow to TableLayout
                        tableLayout.addView(dataRow);
                    }

                } else {
                    Toast.makeText(getApplicationContext(), "No messages", Toast.LENGTH_LONG).show();
                }
            }
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }
    }

}

