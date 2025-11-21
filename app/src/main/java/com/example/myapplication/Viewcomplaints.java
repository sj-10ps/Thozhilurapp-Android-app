package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class Viewcomplaints extends AppCompatActivity implements  JsonResponse{

    ListView l1;
    SharedPreferences sh;

    public static String complaint_id,complaint;

    String[] e1,e2,e3,e5,stat,c_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewcomplaints);

        l1=findViewById(R.id.viewcomplaints);
        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                complaint_id= c_id[position];
                complaint= e1[position];


                final CharSequence[] items = {"Respond To Complaint","Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Viewcomplaints.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("Respond To Complaint")) {

                            Intent il = new Intent(getApplicationContext(), Replytocomplaint.class);
                            startActivity(il);

                        }
                        else if (items[item].equals("cancel")) {
                            dialog.dismiss();

                        }

                    }
                });
                builder.show();

            }

        });
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr = new JsonReq();
        jr.json_response =  Viewcomplaints.this;
        String q = "view_complaints?mate_id="+ sh.getString("mateid","");
        jr.execute(q);
    }
    @Override
    public void response(JSONObject jo) {

        try{
            String status=jo.getString("status");
            String method=jo.getString("method");
            if(method.equalsIgnoreCase("view"))
            {
                if(status.equalsIgnoreCase("success"))
                {
                    JSONArray ja=(JSONArray)jo.getJSONArray("data");



                    e1=new String[ja.length()];
                    e2 = new String[ja.length()];
                    e3 = new String[ja.length()];

                    e5 = new String[ja.length()];
                    c_id = new String[ja.length()];

                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("complaint");
                        e2[i]=ja.getJSONObject(i).getString("date");
                        e3[i]=ja.getJSONObject(i).getString("mate_response");

                        e5[i]=ja.getJSONObject(i).getString("s_response");
                        c_id[i]=ja.getJSONObject(i).getString("complaint_id");







                        stat[i]="\nComplaint:"+e1[i] +  "\nDate:" + e2[i]+  "\nOur Response:" + e3[i]+  "\nAuthority response:" + e5[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,stat);
                    l1.setAdapter(ar);

                }
                else
                {
                    Toast.makeText(getApplicationContext(), "No messages", Toast.LENGTH_LONG).show();
                }
            }

        }
        catch(Exception e){

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }
}