package com.neha.studentattendance;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "StudentDB";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_NAME = "students";

    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_ROLL = "roll";
    private static final String COL_COURSE = "course";
    private static final String COL_CLASS = "class";
    private static final String COL_GENDER = "gender";
    private static final String COL_SUBJECTS = "subjects";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // CREATE TABLE
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_NAME + " TEXT,"
                + COL_ROLL + " TEXT,"
                + COL_COURSE + " TEXT,"
                + COL_CLASS + " TEXT,"
                + COL_GENDER + " TEXT,"
                + COL_SUBJECTS + " TEXT"
                + ")";
        db.execSQL(createTable);
    }

    // DATABASE UPGRADE
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // INSERT STUDENT
    public boolean insertStudent(String name, String roll, String course,
                                 String className,
                                 String gender, String subjects) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_NAME, name);
        values.put(COL_ROLL, roll);
        values.put(COL_COURSE, course);
        values.put(COL_CLASS, className);
        values.put(COL_GENDER, gender);
        values.put(COL_SUBJECTS, subjects);

        long result = db.insert(TABLE_NAME, null, values);

        return result != -1;
    }

    // GET ALL STUDENTS
    public Cursor getAllStudents() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME,
                null
        );

        return cursor;
    }
    public void deleteStudent(String id){

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                "students",
                "id=?",
                new String[]{id}
        );

    }
}