package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Attendancereport extends AppCompatActivity implements JsonResponse{
//ListView l1;

String[] e1,e2,e3,e4,e5,stat;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendancereport);



        JsonReq jr = new JsonReq();
        jr.json_response =  Attendancereport.this;
        String q = "attendance_reported?work_id="+Mustroll.work;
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

                    // Find TableLayout in the layout
                    TableLayout tableLayout = findViewById(R.id.attendancereport);

                    // Clear any previous data in the TableLayout
                    tableLayout.removeAllViews();

                    // Create a TableRow for the header
                    TableRow headerRow = new TableRow(this);

                    // Create headers (columns)
                    TextView header1 = new TextView(this);
                    header1.setText("Card No");
                    header1.setPadding(16, 8, 16, 8);
                    headerRow.addView(header1);

                    TextView header2 = new TextView(this);
                    header2.setText("Morning Attendance");
                    header2.setPadding(16, 8, 16, 8);
                    headerRow.addView(header2);

                    TextView header3 = new TextView(this);
                    header3.setText("Afternoon Attendance");
                    header3.setPadding(16, 8, 16, 8);
                    headerRow.addView(header3);

                    TextView header4 = new TextView(this);
                    header4.setText("Date");
                    header4.setPadding(16, 8, 16, 8);
                    headerRow.addView(header4);

                    TextView header5 = new TextView(this);
                    header5.setText("Work Status");
                    header5.setPadding(16, 8, 16, 8);
                    headerRow.addView(header5);

                    // Add header row to the TableLayout
                    tableLayout.addView(headerRow);

                    // Now add data rows
                    for (int i = 0; i < ja.length(); i++) {
                        JSONObject data = ja.getJSONObject(i);

                        // Create a new TableRow for each data entry
                        TableRow dataRow = new TableRow(this);

                        // Create and add TextViews for each column in the row
                        TextView cardNoTextView = new TextView(this);
                        cardNoTextView.setText(data.getString("card_no"));
                        cardNoTextView.setPadding(16, 8, 16, 8);
                        dataRow.addView(cardNoTextView);

                        TextView morningAttendanceTextView = new TextView(this);
                        morningAttendanceTextView.setText(data.getString("m_attendance"));
                        morningAttendanceTextView.setPadding(16, 8, 16, 8);
                        dataRow.addView(morningAttendanceTextView);

                        TextView afternoonAttendanceTextView = new TextView(this);
                        afternoonAttendanceTextView.setText(data.getString("a_attendance"));
                        afternoonAttendanceTextView.setPadding(16, 8, 16, 8);
                        dataRow.addView(afternoonAttendanceTextView);

                        TextView dateTextView = new TextView(this);
                        dateTextView.setText(data.getString("date"));
                        dateTextView.setPadding(16, 8, 16, 8);
                        dataRow.addView(dateTextView);

                        TextView workStatusTextView = new TextView(this);
                        workStatusTextView.setText(data.getString("status"));
                        workStatusTextView.setPadding(16, 8, 16, 8);
                        dataRow.addView(workStatusTextView);

                        // Add the data row to the TableLayout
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