package com.example.studentmanager.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sqlite.R;
import com.example.studentmanager.dal.DBHelper;

public class ScoreActivity extends AppCompatActivity {
    ListView lvScores;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        lvScores = findViewById(R.id.lvScores);
        dbHelper = new DBHelper(this);

        displayScores();
    }

    private void displayScores() {
        Cursor cursor = dbHelper.getScores();
        
        // Cột trong Cursor
        String[] from = new String[]{"name", "subject", "score"};
        
        // ID tương ứng trong layout item_score.xml
        int[] to = new int[]{R.id.tvName, R.id.tvSubject, R.id.tvScore}; 
        
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.item_score, // Sử dụng layout tùy biến mới tạo
                cursor,
                from,
                to,
                0
        );

        lvScores.setAdapter(adapter);
    }
}
