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

public class Jobrequests extends AppCompatActivity implements JsonResponse {
    ListView l1;
    SharedPreferences sh;

    String j_id,card_no;


    String[] e1,e2,e3,e4,e5,stat,jr_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jobrequests);



        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        JsonReq jr = new JsonReq();
        jr.json_response =  Jobrequests.this;
        String q = "job_requests?ward="+ sh.getString("ward","");
        jr.execute(q);
        l1=findViewById(R.id.jobrequests);
        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                j_id=jr_id[position];
                card_no=e2[position];
                final  CharSequence[] items ={"Assign Work","Cancel"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Jobrequests.this);
                builder.setTitle("Select Option!");
                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (items[item].equals("Assign Work")){
                            JsonReq jr = new JsonReq();
                            jr.json_response =  Jobrequests.this;
                            String q = "/approve_job?jr_id="+ j_id+"&work_id="+Assignedduties.work+"&card_no="+card_no;
                            jr.execute(q);

                            Intent il=new Intent(getApplicationContext(), Jobrequests.class);
                            startActivity(il);


                        } else if (items[item].equals("Cancel")) {
                            dialog.dismiss();

                        }
                    }
                });
                builder.show();

            }

        });

    }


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
                    e4 = new String[ja.length()];
                    e5 = new String[ja.length()];
                    jr_id = new String[ja.length()];

                    stat=new String[ja.length()];

                    for(int i=0;i<ja.length();i++)
                    {
                        e1[i]=ja.getJSONObject(i).getString("ward");
                        e2[i]=ja.getJSONObject(i).getString("card_no");
                        e3[i]=ja.getJSONObject(i).getString("description");
                        e4[i]=ja.getJSONObject(i).getString("status");
                        e5[i]=ja.getJSONObject(i).getString("date");
                        jr_id[i]=ja.getJSONObject(i).getString("jr_id");

                        stat[i]= "\nCard No:" + e2[i]+  "\nDescription:" + e3[i]+  "\nStatus:" + e4[i]+  "\nDate:" + e5[i];


                    }
                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,stat);
                    l1.setAdapter(ar);

                }
                else if(status.equalsIgnoreCase("done")) {
                    Toast.makeText(this, "Assigned Successfully", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(getApplicationContext(), "No Requests", Toast.LENGTH_LONG).show();
                }
            }

        }
        catch(Exception e){

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_SHORT).show();
        }

    }

}