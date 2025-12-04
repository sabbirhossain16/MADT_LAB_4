package com.example.notesapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.notesapp.model.Note;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SharedPrefsNoteStorage implements NoteStorage {

    private static final String PREFS_NAME = "notes_prefs";
    private static final String KEY_NOTES_JSON = "notes_json";

    @Override
    public List<Note> loadNotes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_NOTES_JSON, "[]");

        List<Note> notes = new ArrayList<>();
        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String name = obj.getString("name");
                String content = obj.getString("content");
                notes.add(new Note(name, content));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return notes;
    }

    @Override
    public void saveNote(Context context, Note note) {
        List<Note> notes = loadNotes(context);
        notes.add(note);
        saveAll(context, notes);
    }

    @Override
    public void deleteNote(Context context, String noteName) {
        List<Note> notes = loadNotes(context);
        List<Note> remaining = new ArrayList<>();
        for (Note n : notes) {
            if (!n.getName().equals(noteName)) {
                remaining.add(n);
            }
        }
        saveAll(context, remaining);
    }

    private void saveAll(Context context, List<Note> notes) {
        JSONArray array = new JSONArray();
        for (Note n : notes) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("name", n.getName());
                obj.put("content", n.getContent());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            array.put(obj);
        }

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_NOTES_JSON, array.toString()).apply();
    }
}
