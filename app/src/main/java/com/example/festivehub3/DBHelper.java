package com.example.festivehub3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "events.db";
    public DBHelper(Context context) {
        super(context, DB_NAME, null, 2);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE events (event_id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, description TEXT, date TEXT, location TEXT)");
        db.execSQL("CREATE TABLE users (user_id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, email TEXT)");
        db.execSQL("CREATE TABLE user_event (id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, event_id INTEGER)");

        db.execSQL("INSERT INTO events (title, description, date, location) VALUES " +
                "('Music Festival', 'An amazing night filled with music and dancing.', '2025-05-10', 'Central Park')," +
                "('Tech Expo', 'Explore the future of technology and innovation.', '2025-06-01', 'Convention Center')," +
                "('Food Carnival', 'Taste dishes from all around the world.', '2025-05-20', 'City Square')," +
                "('Book Fair', 'A paradise for book lovers and authors.', '2025-06-15', 'Library Grounds')," +
                "('Art Exhibition', 'Experience local and international artworks.', '2025-07-01', 'Modern Art Gallery')");
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS events");
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS user_event");
        onCreate(db);
    }

    public void registerUserToEvent(int userId, int eventId) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM user_event WHERE user_id=? AND event_id=?", new String[]{String.valueOf(userId), String.valueOf(eventId)});
        if (!cursor.moveToFirst()) {
            ContentValues cv = new ContentValues();
            cv.put("user_id", userId);
            cv.put("event_id", eventId);
            db.insert("user_event", null, cv);
        }
        cursor.close();
    }

    public List<EventModel> getAllEvents() {
        List<EventModel> events = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM events", null);
        while (c.moveToNext()) {
            events.add(new EventModel(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return events;
    }

    public List<EventModel> getUserEvents(int userId) {
        List<EventModel> events = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT e.* FROM events e INNER JOIN user_event ue ON e.event_id = ue.event_id WHERE ue.user_id=?",
                new String[]{String.valueOf(userId)});
        while (c.moveToNext()) {
            events.add(new EventModel(c.getInt(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return events;
    }

    public void debugLogAllEvents() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM events", null);
        while (c.moveToNext()) {
            System.out.println("Event Title: " + c.getString(1));
        }
        c.close();
    }
}

