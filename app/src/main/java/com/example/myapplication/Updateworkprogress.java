package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

public class Updateworkprogress extends AppCompatActivity implements JsonResponse {

    RadioButton b1, b2;
    Button submit;
    ImageView imgbtn;
    String progress;
    File imageFile;
    String encodedImage = "";

    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_updateworkprogress);

        b1 = findViewById(R.id.half);
        b2 = findViewById(R.id.full);
        imgbtn = findViewById(R.id.image);
        submit = findViewById(R.id.submit);

        imgbtn.setOnClickListener(v -> selectImageOption());

        submit.setOnClickListener(v -> {
            progress = b1.isChecked() ? "50" : "100";

            if (encodedImage.isEmpty()) {
                Toast.makeText(this, "Please select an image.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Send data using JsonReq
            JsonReq jr = new JsonReq();
            jr.json_response = Updateworkprogress.this;

            String q = "update_progress?work_id=" + Assignedduties.work
                    + "&progress=" + progress
                    + "&image=" + Uri.encode(encodedImage);

            jr.execute(q);
        });
    }

    private void selectImageOption() {
        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Image");
        builder.setItems(items, (dialog, item) -> {
            if (items[item].equals("Capture Photo")) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, CAMERA_PIC_REQUEST);
            } else if (items[item].equals("Choose from Gallery")) {
                Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(i, GALLERY_CODE);
            } else {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            try {
                Bitmap bitmap = null;

                if (requestCode == CAMERA_PIC_REQUEST) {
                    bitmap = (Bitmap) data.getExtras().get("data");
                    imageFile = new File(getExternalFilesDir(null), "captured_image.jpg");
                    FileOutputStream fos = new FileOutputStream(imageFile);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                    fos.close();
                } else if (requestCode == GALLERY_CODE) {
                    Uri selectedImageUri = data.getData();
                    bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImageUri);
                    imageFile = new File(getRealPathFromURI(selectedImageUri));
                }

                if (bitmap != null) {
                    imgbtn.setImageBitmap(bitmap);
                    encodeImage(bitmap);
                }

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error processing image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void encodeImage(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, baos);
        byte[] imageBytes = baos.toByteArray();
        encodedImage = Base64.encodeToString(imageBytes, Base64.DEFAULT);
    }

    private String getRealPathFromURI(Uri uri) {
        String[] proj = {MediaStore.Images.Media.DATA};
        Cursor cursor = getContentResolver().query(uri, proj, null, null, null);
        if (cursor != null) {
            cursor.moveToFirst();
            int idx = cursor.getColumnIndex(proj[0]);
            String path = cursor.getString(idx);
            cursor.close();
            return path;
        }
        return null;
    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");

            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(this, "Progress updated successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(), Assignedduties.class));
                finish();
            } else {
                Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_SHORT).show();
        }
    }
}
