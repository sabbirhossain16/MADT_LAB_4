package com.example.notesapp.data;

import android.content.Context;

import com.example.notesapp.model.Note;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class FileNoteStorage implements NoteStorage {

    private static final String FILE_NAME = "notes.json";

    @Override
    public List<Note> loadNotes(Context context) {
        List<Note> notes = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(FILE_NAME)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        } catch (IOException e) {
            // file may not exist yet — return empty list
            return notes;
        }

        try {
            JSONArray array = new JSONArray(sb.toString());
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

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)))) {
            writer.write(array.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
