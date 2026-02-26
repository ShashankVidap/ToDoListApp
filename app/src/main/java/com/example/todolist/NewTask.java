package com.example.todolist;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.database_final_practise.DBHelper;

import java.util.ArrayList;


public class NewTask extends AppCompatActivity {

    com.example.database_final_practise.DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_new_task);

        Button save=findViewById(R.id.save);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int found=0;
                EditText name = findViewById(R.id.name);
                String getName = name.getText().toString();
                db=new DBHelper(NewTask.this);
                db.getWritableDatabase();
                Cursor cursor=db.getAllData();
                while(cursor.moveToNext())
                {
                    String taskname=cursor.getString(1);
                    String status=cursor.getString(2);
                    if(taskname.equals(getName)&& status.equals("Active"))
                    {
                        found=1;
                    }
                }
                if(getName.isEmpty())
                {
                    Toast.makeText(NewTask.this, "Please Enter Task", Toast.LENGTH_SHORT).show();
                    return;
                }

                if(found==0)
                {
                    db = new DBHelper(NewTask.this);
                    db.getWritableDatabase();
                    long result = db.insertData(getName, "Active");
                    if (result != -1)
                    {
                        Toast.makeText(NewTask.this, "Task Added", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                    else
                    {
                        Toast.makeText(NewTask.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                }
                else
                {
                    Toast.makeText(NewTask.this, "Task Already Exists", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}