package com.example.studentmanager.dal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "StudentDB";
    public static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createAccounts =
                "CREATE TABLE Accounts(" +
                        "username TEXT PRIMARY KEY," +
                        "password TEXT," +
                        "role TEXT)";

        String createStudents =
                "CREATE TABLE Students(" +
                        "code TEXT PRIMARY KEY," +
                        "name TEXT," +
                        "className TEXT)";

        String createScores =
                "CREATE TABLE Scores(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "codeStudent TEXT," +
                        "subject TEXT," +
                        "score REAL)";

        db.execSQL(createAccounts);
        db.execSQL(createStudents);
        db.execSQL(createScores);

        db.execSQL("INSERT INTO Accounts VALUES('admin','123','admin')");

        db.execSQL("INSERT INTO Students VALUES('B22DCCN588','To An An','NHOM1')");
        db.execSQL("INSERT INTO Students VALUES('B22DCCN559','Lai Thi Ha','NHOM1')");

        db.execSQL("INSERT INTO Scores(codeStudent,subject,score) VALUES('B22DCCN588','PTUD cho TBDD',8)");
        db.execSQL("INSERT INTO Scores(codeStudent,subject,score) VALUES('B22DCCN588','LTHDT',5)");
        db.execSQL("INSERT INTO Scores(codeStudent,subject,score) VALUES('B22DCCN559','PTUD cho TBDD',4)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Scores");
        db.execSQL("DROP TABLE IF EXISTS Students");
        db.execSQL("DROP TABLE IF EXISTS Accounts");
        onCreate(db);
    }

    public boolean insertAccount(String username, String password, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        values.put("role", role);
        long result = db.insert("Accounts", null, values);
        return result != -1;
    }

    public boolean insertStudent(String code, String name, String className) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("code", code);
        values.put("name", name);
        values.put("className", className);
        long result = db.insert("Students", null, values);
        return result != -1;
    }

    public boolean insertScore(String codeStudent, String subject, double score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("codeStudent", codeStudent);
        values.put("subject", subject);
        values.put("score", score);
        long result = db.insert("Scores", null, values);
        return result != -1;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM Accounts WHERE username=? AND password=?",
                new String[]{username, password}
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public Cursor getScores() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT s.id AS _id, st.name, s.subject, s.score " +
                        "FROM Scores s JOIN Students st " +
                        "ON s.codeStudent = st.code",
                null
        );
    }
}
