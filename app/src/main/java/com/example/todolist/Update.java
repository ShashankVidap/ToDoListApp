package com.example.todolist;

import android.content.Intent;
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

public class Update extends AppCompatActivity {

    com.example.database_final_practise.DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);
        String name= getIntent().getStringExtra("name").toString();
        EditText newName=findViewById(R.id.updateName);
        newName.setText(name);

        Button update=findViewById(R.id.update);
        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText newName=findViewById(R.id.updateName);
                String updatedName=newName.getText().toString();

                db=new DBHelper(Update.this);
                db.getWritableDatabase();
                String name= getIntent().getStringExtra("name").toString();
                int id=db.fetchID(name);

                boolean result=db.updateData(id,updatedName);
                if(result)
                {
                    Toast.makeText(Update.this, "Updated", Toast.LENGTH_SHORT).show();
                    finish();
                }
                else{
                    Toast.makeText(Update.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                   finish();
                }

            }
        });





    }
}