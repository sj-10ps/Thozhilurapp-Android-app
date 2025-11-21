package com.example.myapplication;

import android.app.Activity;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.json.JSONObject;

public class Custom_worker_view_complaint extends ArrayAdapter<String> implements JsonResponse {

    private Activity context; // current activity context
    private String[] e1, e2, e3, e4;

    // Hardcoded backend URL
    private static final String BASE_URL = "https://thozhilurapp-web-app.onrender.com";

    public Custom_worker_view_complaint(Activity context, String[] e1, String[] e2, String[] e3, String[] e4) {
        super(context, R.layout.activity_custom_worker_view_complaint, e1);
        this.context = context;
        this.e1 = e1;
        this.e2 = e2;
        this.e3 = e3;
        this.e4 = e4;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View listViewItem = inflater.inflate(R.layout.activity_custom_worker_view_complaint, null, true);

        TextView t1 = listViewItem.findViewById(R.id.descriptions);
        TextView t2 = listViewItem.findViewById(R.id.reply);
        TextView t3 = listViewItem.findViewById(R.id.date);
        TextView t4 = listViewItem.findViewById(R.id.reply_date);

        t1.setText(e1[position]);
        t2.setText(e2[position]);
        t3.setText(e3[position]);
        t4.setText(e4[position]);

        // ✅ Construct full path using hardcoded backend URL instead of old IP setting
        String pth = BASE_URL + "/" + e1[position];
        pth = pth.replace("~", "");

        // Uncomment if you want to load image using Picasso
        /*
        Picasso.with(context)
                .load(pth)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(img1);
        */

        return listViewItem;
    }

    @Override
    public void response(JSONObject jo) {
        // You can implement this if needed
    }
}
