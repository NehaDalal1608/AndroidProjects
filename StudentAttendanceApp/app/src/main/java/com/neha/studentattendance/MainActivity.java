package com.neha.studentattendance;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.util.Log;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRoll, etCourse;
    RadioGroup radioGender;
    CheckBox cbJava, cbPython, cbAndroid;
    Button btnSave;
    Button btnViewStudents;
    Spinner spinnerClass;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_entry);

        // Database initialize
        dbHelper = new DatabaseHelper(this);
        dbHelper.getWritableDatabase();
        Log.d("DB_CHECK", "DATABASE OPENED");

        // UI link
        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etCourse = findViewById(R.id.etCourse);
        radioGender = findViewById(R.id.radioGender);

        cbJava = findViewById(R.id.cbJava);
        cbPython = findViewById(R.id.cbPython);
        cbAndroid = findViewById(R.id.cbAndroid);

        btnSave = findViewById(R.id.btnSave);
        btnViewStudents = findViewById(R.id.btnViewStudents);

        spinnerClass = findViewById(R.id.spinnerClass);

        // Spinner setup
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.class_list,
                android.R.layout.simple_spinner_item
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerClass.setAdapter(adapter);

        // ================= SAVE BUTTON =================

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString().trim();
                String roll = etRoll.getText().toString().trim();
                String course = etCourse.getText().toString().trim();
                String selectedClass = spinnerClass.getSelectedItem().toString();

                int selectedGenderId = radioGender.getCheckedRadioButtonId();

                boolean subjectSelected =
                        cbJava.isChecked() ||
                                cbPython.isChecked() ||
                                cbAndroid.isChecked();

                // VALIDATION

                if (name.isEmpty()) {
                    showMsg("Name not filled");
                }
                else if (roll.isEmpty()) {
                    showMsg("Roll number not filled");
                }
                else if (course.isEmpty()) {
                    showMsg("Course not filled");
                }
                else if (selectedClass.equals("Select Class")) {
                    showMsg("Please select class");
                }
                else if (selectedGenderId == -1) {
                    showMsg("Gender not selected");
                }
                else if (!subjectSelected) {
                    showMsg("Select at least one subject");
                }
                else {

                    // Get Gender
                    RadioButton selectedGenderBtn = findViewById(selectedGenderId);
                    String gender = selectedGenderBtn.getText().toString();

                    // Get Subjects
                    StringBuilder subjectsBuilder = new StringBuilder();

                    if (cbJava.isChecked())
                        subjectsBuilder.append("Java ");

                    if (cbPython.isChecked())
                        subjectsBuilder.append("Python ");

                    if (cbAndroid.isChecked())
                        subjectsBuilder.append("Android ");

                    String subjects = subjectsBuilder.toString().trim();

                    // Insert into DB
                    boolean inserted = dbHelper.insertStudent(
                            name,
                            roll,
                            course,
                            selectedClass,
                            gender,
                            subjects
                    );

                    if (inserted) {
                        showMsg("Student Saved Successfully!");
                        clearFields();
                    } else {
                        showMsg("Error saving student");
                    }
                }
            }
        });

        // ================= VIEW STUDENTS BUTTON =================

        btnViewStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, ViewStudentsActivity.class);
                startActivity(intent);

            }
        });
    }

    private void showMsg(String msg){
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    private void clearFields(){
        etName.setText("");
        etRoll.setText("");
        etCourse.setText("");
        spinnerClass.setSelection(0);
        radioGender.clearCheck();
        cbJava.setChecked(false);
        cbPython.setChecked(false);
        cbAndroid.setChecked(false);
    }
}