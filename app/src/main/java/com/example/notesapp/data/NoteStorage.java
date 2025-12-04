package com.example.notesapp.data;

import android.content.Context;

import com.example.notesapp.model.Note;

import java.util.List;

public interface NoteStorage {
    List<Note> loadNotes(Context context);
    void saveNote(Context context, Note note);
    void deleteNote(Context context, String noteName);
}
