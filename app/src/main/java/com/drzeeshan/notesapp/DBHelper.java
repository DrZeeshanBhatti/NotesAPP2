package com.drzeeshan.notesapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "notes_db";
    private static final int DB_VERSION = 1;

    private static final String TBL_NOTES = "notes";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // called once when DB is created
    @Override
    public void onCreate(SQLiteDatabase db) {
        String create = "CREATE TABLE " + TBL_NOTES +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, content TEXT)";
        db.execSQL(create);
    }

    // for simplicity drop+create on upgrade
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TBL_NOTES);
        onCreate(db);
    }

    // Insert a note
    public long insertNote(String title, String content) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("content", content);
        long id = db.insert(TBL_NOTES, null, v);
        db.close();
        return id;
    }

    // Get one note by id
    public Note getNoteById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, title, content FROM " + TBL_NOTES + " WHERE id = ?",
                new String[]{String.valueOf(id)});
        Note note = null;
        if (c.moveToFirst()) {
            note = new Note(c.getInt(0), c.getString(1), c.getString(2));
        }
        c.close();
        return note;
    }

    // Get all notes (most recent first)
    public List<Note> getAllNotes() {
        List<Note> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, title, content FROM " + TBL_NOTES + " ORDER BY id DESC", null);
        if (c.moveToFirst()) {
            do {
                list.add(new Note(c.getInt(0), c.getString(1), c.getString(2)));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // Optional: delete note
    public int deleteNote(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TBL_NOTES, "id = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}
