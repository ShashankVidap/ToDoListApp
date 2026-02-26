package com.example.todolist;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.database_final_practise.DBHelper;
import com.example.todolist.*;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> arr;
    ListView list;
    ArrayAdapter<String> adapter;
    com.example.database_final_practise.DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);


        list=findViewById(R.id.list);
        arr=new ArrayList<>();
        db=new DBHelper(MainActivity.this);
        db.getWritableDatabase();
        Cursor cursor=db.getAllData();
        while(cursor.moveToNext())
        {
            //int id=cursor.getInt(0);
            String name=cursor.getString(1);
            String status=cursor.getString(2);
            arr.add(name+" "+"["+status+"]");
        }
        adapter=new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,arr);
        list.setAdapter(adapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String item=parent.getItemAtPosition(position).toString();

                String taskname=item.substring(0,item.lastIndexOf(" ["));

                Toast.makeText(MainActivity.this, "Clicked "+taskname, Toast.LENGTH_SHORT).show();
                AlertDialog.Builder builder=new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(taskname);
                //builder.setCancelable(false);
                builder.setNegativeButton("EDIT ", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent=new Intent(MainActivity.this,Update.class);
                        intent.putExtra("name",taskname);
                        startActivity(intent);
                    }
                });

                builder.setNeutralButton("Mark as Completed", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        db=new DBHelper(MainActivity.this);
                        db.getWritableDatabase();
                        boolean result=db.markAsCompleted(taskname);
                        if(result)
                        {
                            Toast.makeText(MainActivity.this, "Done!", Toast.LENGTH_SHORT).show();
                            onResume();
                        }
                        else
                        {
                            Toast.makeText(MainActivity.this, "Something went wrong!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                builder.setPositiveButton("DELETE", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent=new Intent(MainActivity.this,Delete.class);
                        intent.putExtra("name",taskname);
                        startActivity(intent);
                    }
                });

                builder.show();

            }
        });



        Button add=findViewById(R.id.add);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,NewTask.class);
                startActivity(intent);
            }
        });
    }

    public void onResume()
    {
        super.onResume();
        arr.clear();
        adapter.notifyDataSetChanged();
        Cursor cursor=db.getAllData();
        while(cursor.moveToNext())
        {
            //int id=cursor.getInt(0);
            String name=cursor.getString(1);
            String status=cursor.getString(2);
            arr.add(name+" "+"["+status+"]");
        }
        adapter.notifyDataSetChanged();
    }




    public void onBackPressed()
    {
        AlertDialog.Builder builder=new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Exit?");
        builder.setMessage("Do you want to exit the application?");
        builder.setPositiveButton("Exit", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        builder.setNegativeButton("Cancel",null);

        builder.show();
    }

}