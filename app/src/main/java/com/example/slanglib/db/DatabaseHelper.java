package com.example.slanglib.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.slanglib.WordItem;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "slang.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_SAVES = "saves";
    private static final String COL_SAVES_TERM = "term";
    private static final String COL_SAVES_DEFINITION = "definition";
    private static final String COL_SAVES_EXAMPLE = "example";
    private static final String COL_SAVES_SOURCE = "source";
    private static final String COL_SAVES_PARTOFSPEECH = "part_of_speech";
    private static final String COL_SAVES_SOURCEURL = "source_url";
    private static final String COL_SAVES_FLAGGED = "flagged";

    private static final String CREATE_TABLE_SAVES = "CREATE TABLE " + TABLE_SAVES + " ("
            + COL_SAVES_TERM + " TEXT,"
            + COL_SAVES_DEFINITION + " TEXT,"
            + COL_SAVES_EXAMPLE + " TEXT,"
            + COL_SAVES_SOURCE + " TEXT,"
            + COL_SAVES_PARTOFSPEECH + " TEXT,"
            + COL_SAVES_SOURCEURL + " TEXT,"
            + COL_SAVES_FLAGGED + " INT,"
            + "id INTEGER PRIMARY KEY AUTOINCREMENT"
            + ");";
    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_SAVES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void save(WordItem item) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_SAVES_TERM, item.getTerm());
        values.put(COL_SAVES_DEFINITION, item.getDefinition());
        values.put(COL_SAVES_SOURCEURL, item.getSourceUrl());
        values.put(COL_SAVES_SOURCE, item.getSource());
        values.put(COL_SAVES_EXAMPLE, item.getExample());
        values.put(COL_SAVES_PARTOFSPEECH, item.getPartOfSpeech());
        values.put(COL_SAVES_FLAGGED, item.isFlagged() ? 1 : 0);

        db.insertOrThrow(TABLE_SAVES, null, values);
    }

    public void delete(WordItem item) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_SAVES, "id = ?", new String[]{String.valueOf(item.getId())});
    }

    public ArrayList<WordItem> all() {
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<WordItem> list = new ArrayList<>();
        Cursor cursor =  db.rawQuery("SELECT * FROM " + TABLE_SAVES, null);
        while (cursor.moveToNext()) {
            WordItem item = new WordItem(
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_TERM)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_DEFINITION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_EXAMPLE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_SOURCE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_PARTOFSPEECH)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_SAVES_SOURCEURL)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_SAVES_TERM)) != 0,
                    cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                    );
            list.add(item);
        }
        cursor.close();
        return list;
    }
}
