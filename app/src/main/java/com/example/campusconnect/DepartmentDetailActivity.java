
package com.example.campusconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DepartmentDetailActivity extends AppCompatActivity {

    private TextView txtName;
    private TextView txtHod;
    private TextView txtRoom;
    private TextView txtPhone;
    private TextView txtProgrammes;
    private TextView txtDescription;

    private Button btnCall;
    private Button btnWebsite;

    private String departmentPhone;
    private String departmentWebsite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_department_detail);

        txtName = findViewById(R.id.txt_detail_name);
        txtHod = findViewById(R.id.txt_detail_hod);
        txtRoom = findViewById(R.id.txt_detail_room);
        txtPhone = findViewById(R.id.txt_detail_phone);
        txtProgrammes = findViewById(R.id.txt_detail_programmes);
        txtDescription = findViewById(R.id.txt_detail_description);

        btnCall = findViewById(R.id.btn_detail_call);
        btnWebsite = findViewById(R.id.btn_detail_website);

        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        String hod = intent.getStringExtra("hod");
        departmentPhone = intent.getStringExtra("phone");
        String room = intent.getStringExtra("room");
        String programmes = intent.getStringExtra("programmes");
        String description = intent.getStringExtra("description");
        departmentWebsite = intent.getStringExtra("website");

        txtName.setText(name);
        txtHod.setText(getString(R.string.department_hod) + ": " + hod);
        txtRoom.setText(getString(R.string.department_room) + ": " + room);
        txtPhone.setText(getString(R.string.department_phone) + ": " + departmentPhone);
        txtProgrammes.setText(programmes);
        txtDescription.setText(description);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(name);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        btnCall.setOnClickListener(v -> {

            if (departmentPhone != null && !departmentPhone.isEmpty()) {

                Intent callIntent = new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:" + departmentPhone)
                );

                startActivity(callIntent);

            } else {
                Toast.makeText(
                        this,
                        "Phone number is not available",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        btnWebsite.setOnClickListener(v -> {

            if (departmentWebsite != null &&
                    !departmentWebsite.isEmpty()) {

                Intent webIntent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(departmentWebsite)
                );

                startActivity(webIntent);

            } else {
                Toast.makeText(
                        this,
                        "Website is not available",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
