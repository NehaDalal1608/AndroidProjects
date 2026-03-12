package com.neha.studentattendance;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.AdapterView;
import android.view.View;
import android.content.DialogInterface;

import java.util.ArrayList;

public class ViewStudentsActivity extends AppCompatActivity {

    ListView listView;
    DatabaseHelper dbHelper;

    ArrayList<String> studentList;
    ArrayList<String> idList;

    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        listView = findViewById(R.id.listViewStudents);

        dbHelper = new DatabaseHelper(this);

        // ✅ Initialize lists BEFORE loading data
        studentList = new ArrayList<>();
        idList = new ArrayList<>();

        loadStudents();

        // ⭐ LONG PRESS DELETE
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {

            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                String studentId = idList.get(position);

                showDeleteDialog(studentId);

                return true;
            }
        });
    }

    private void loadStudents(){

        studentList.clear();
        idList.clear();

        Cursor cursor = dbHelper.getAllStudents();

        if(cursor.getCount() == 0){
            Toast.makeText(this,"No Students Found",Toast.LENGTH_SHORT).show();
            return;
        }

        while(cursor.moveToNext()){

            idList.add(cursor.getString(0));

            String student =
                    "ID: " + cursor.getString(0) + "\n" +
                            "Name: " + cursor.getString(1) + "\n" +
                            "Roll: " + cursor.getString(2) + "\n" +
                            "Course: " + cursor.getString(3) + "\n" +
                            "Class: " + cursor.getString(4) + "\n" +
                            "Gender: " + cursor.getString(5) + "\n" +
                            "Subjects: " + cursor.getString(6);

            studentList.add(student);
        }
        cursor.close();
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                studentList
        );

        listView.setAdapter(adapter);
    }

    private void showDeleteDialog(String studentId){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Delete Student");
        builder.setMessage("Are you sure you want to delete this student?");

        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                dbHelper.deleteStudent(studentId);

                Toast.makeText(ViewStudentsActivity.this,
                        "Student Deleted",
                        Toast.LENGTH_SHORT).show();

                loadStudents();
            }
        });

        builder.setNegativeButton("NO", null);

        builder.show();
    }
}