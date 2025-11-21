package com.example.myapplication;

import android.os.AsyncTask;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * AsyncTask to make GET requests to your backend.
 * Backend URL is hardcoded.
 */
public class JsonReq extends AsyncTask<String, Void, String> {

	public JsonResponse json_response = null;

	// Hardcoded backend URL
	private static final String BASE_URL = "https://thozhilurapp-web-app.onrender.com";

	@Override
	protected String doInBackground(String... endpoints) {
		HttpURLConnection connection = null;

		String urlString = BASE_URL;
		if (!urlString.endsWith("/")) {
			urlString += "/";
		}
		urlString += endpoints[0].replaceFirst("^/+", ""); // remove leading slash if any
		Log.d("JsonReq_URL", urlString);

		try {
			URL url = new URL(urlString);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Content-length", "0");
			connection.setUseCaches(false);
			connection.setAllowUserInteraction(false);
			connection.connect();

			int status = connection.getResponseCode();

			if (status == 200 || status == 201) {
				BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				StringBuilder sb = new StringBuilder();
				String line;

				while ((line = br.readLine()) != null) {
					sb.append(line).append("\n");
				}
				br.close();
				return sb.toString();
			} else {
				Log.e("JsonReq_Error", "HTTP Status: " + status);
				return "";
			}

		} catch (IOException e) {
			e.printStackTrace();
			return "";
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Override
	protected void onPostExecute(String result) {
		super.onPostExecute(result);
		Log.d("JsonReq_Result", result);

		if (result.isEmpty()) {
			Log.e("JsonReq_Result", "Empty response from server");
			return;
		}

		try {
			JSONObject jsonObject = new JSONObject(result);
			if (json_response != null) {
				json_response.response(jsonObject);
			}
		} catch (JSONException e) {
			e.printStackTrace();
		}
	}
}
