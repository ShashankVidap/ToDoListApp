package com.example.database_final_practise;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.Context;
import android.content.ContentValues;
import android.widget.Toast;


public class DBHelper extends SQLiteOpenHelper {
    private static final String dbname = "tasks";
    private static final int dbversion = 1;

    public DBHelper(Context context)
    {
        super(context, dbname, null, dbversion);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tasks(id INTEGER PRIMARY KEY AUTOINCREMENT ,name TEXT, status TEXT)");
    }

    public void onUpgrade(SQLiteDatabase db, int old, int newv) {
        db.execSQL("DROP TABLE IF EXISTS tasks");
        onCreate(db);
    }

    public long insertData(String name, String status) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("status", status);
        return db.insert("tasks", null, values);
    }


    public Cursor getAllData() {
        SQLiteDatabase db = getWritableDatabase();
        return db.rawQuery("SELECT * FROM tasks", null);
    }

//    Update

    public boolean updateData(int id, String name) {
        try {
            SQLiteDatabase db = getWritableDatabase();

            db.execSQL("UPDATE tasks SET name='" + name + "' WHERE id='" + id + "'");
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    public boolean deleteData(int id) {
        try {
            SQLiteDatabase db = getWritableDatabase();
            db.execSQL("DELETE FROM tasks WHERE id='" + id + "'");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int fetchID(String name) {
        int id = -1;
        try {
            SQLiteDatabase db = getWritableDatabase();
            Cursor cursor = db.rawQuery("SELECT id from tasks WHERE name='" + name + "'", null);

            if (cursor.moveToNext()) {
                id = cursor.getInt(0);
            }
            cursor.close();
            return id;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return id;
    }

    public boolean markAsCompleted(String name)
    {
        SQLiteDatabase db=getWritableDatabase();
        try
        {
            db.execSQL("UPDATE tasks SET status='Completed' WHERE name='" + name + "'");
            return true;
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return  false;
        }

    }
}




