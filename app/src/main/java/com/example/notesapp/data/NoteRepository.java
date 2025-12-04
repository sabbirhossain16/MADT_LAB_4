package com.example.notesapp.data;

import android.content.Context;

import com.example.notesapp.model.Note;

import java.util.List;

public class NoteRepository {

    // current selected storage type; default is SharedPreferences
    private static StorageType currentStorageType = StorageType.SHARED_PREFERENCES;

    public static void setStorageType(StorageType storageType) {
        currentStorageType = storageType;
    }

    public static StorageType getStorageType() {
        return currentStorageType;
    }

    private static NoteStorage getStorage() {
        if (currentStorageType == StorageType.FILE) {
            return new FileNoteStorage();
        } else {
            return new SharedPrefsNoteStorage();
        }
    }

    public static List<Note> loadNotes(Context context) {
        return getStorage().loadNotes(context);
    }

    public static void saveNote(Context context, Note note) {
        getStorage().saveNote(context, note);
    }

    public static void deleteNote(Context context, String noteName) {
        getStorage().deleteNote(context, noteName);
    }
}
