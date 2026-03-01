package com.example.userprofile;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.imageview.ShapeableImageView;

public class MainActivity extends AppCompatActivity {

    private TextView tvProfileName, tvCourseDisplay, tvGPADisplay, tvCollegeDisplay, tvLocationDisplay, tvContactDisplay, tvEmailDisplay;
    private EditText etFullName, etCourse, etGPA, etContactNumber, etEmail, etLocation, etCollege;
    private Button btnUpdate;
    private ImageButton btnBack, btnExit;
    private ShapeableImageView ivProfilePicture, btnChangePhoto;

    // Activity Result Launcher for picking an image
    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    ivProfilePicture.setImageURI(uri);
                    Toast.makeText(this, "Profile picture updated", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Display Views
        tvProfileName = findViewById(R.id.tvProfileName);
        tvCourseDisplay = findViewById(R.id.tvCourseDisplay);
        tvGPADisplay = findViewById(R.id.tvGPADisplay);
        tvCollegeDisplay = findViewById(R.id.tvCollegeDisplay);
        tvLocationDisplay = findViewById(R.id.tvLocationDisplay);
        tvContactDisplay = findViewById(R.id.tvContactDisplay);
        tvEmailDisplay = findViewById(R.id.tvEmailDisplay);

        // Initialize Image Views
        ivProfilePicture = findViewById(R.id.ivProfilePicture);
        btnChangePhoto = findViewById(R.id.btnChangePhoto);

        // Initialize Edit Fields
        etFullName = findViewById(R.id.etFullName);
        etCourse = findViewById(R.id.etCourse);
        etGPA = findViewById(R.id.etGPA);
        etContactNumber = findViewById(R.id.etContactNumber);
        etEmail = findViewById(R.id.etEmail);
        etLocation = findViewById(R.id.etLocation);
        etCollege = findViewById(R.id.etCollege);
        btnUpdate = findViewById(R.id.btnUpdate);

        // Initialize Header Buttons
        btnBack = findViewById(R.id.btnBack);
        btnExit = findViewById(R.id.btnExit);

        // Set edit fields to empty
        etFullName.setText("");
        etCourse.setText("");
        etGPA.setText("");
        etCollege.setText("");
        etContactNumber.setText("");
        etEmail.setText("");
        etLocation.setText("");

        // Handle Image Picker
        btnChangePhoto.setOnClickListener(v -> {
            pickMedia.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });

        // Handle Back and Exit Buttons
        btnBack.setOnClickListener(v -> finish());
        btnExit.setOnClickListener(v -> finishAffinity());

        btnUpdate.setOnClickListener(v -> {
            String updatedName = etFullName.getText().toString();
            String updatedCourse = etCourse.getText().toString();
            String updatedGPA = etGPA.getText().toString();
            String updatedEmail = etEmail.getText().toString();
            String updatedCollege = etCollege.getText().toString();
            String updatedContact = etContactNumber.getText().toString();
            String updatedLocation = etLocation.getText().toString();

            if (updatedName.isEmpty() || updatedCourse.isEmpty() || updatedEmail.isEmpty()) {
                Toast.makeText(this, "Please fill in Name, Course, and Email", Toast.LENGTH_SHORT).show();
            } else {
                // Update Display Card Section
                tvProfileName.setText(updatedName);
                tvCourseDisplay.setText(updatedCourse);
                tvGPADisplay.setText("GPA: " + updatedGPA);
                tvCollegeDisplay.setText(updatedCollege);
                tvLocationDisplay.setText("Location: " + updatedLocation);
                tvContactDisplay.setText("Contact: " + updatedContact);
                tvEmailDisplay.setText("Email: " + updatedEmail);
                
                Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}