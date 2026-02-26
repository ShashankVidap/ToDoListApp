package com.example.todolist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.database_final_practise.DBHelper;

public class Delete extends AppCompatActivity {

    com.example.database_final_practise.DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete);
        String name=getIntent().getStringExtra("name").toString();
        db=new DBHelper(Delete.this);
         int id=db.fetchID(name);

         db.deleteData(id);
        Toast.makeText(Delete.this, "Deleted", Toast.LENGTH_SHORT).show();
        finish();

    }
}