package com.example.notesapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.example.notesapp.data.NoteRepository;
import com.example.notesapp.data.StorageType;
import com.example.notesapp.model.Note;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewNotes;
    private ArrayAdapter<String> adapter;

    // We keep both: note names for the ListView, and the actual Note objects
    private List<String> noteNames = new ArrayList<>();
    private List<Note> notes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle(getString(R.string.main_title));

        listViewNotes = findViewById(R.id.listViewNotes);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                noteNames
        );
        listViewNotes.setAdapter(adapter);

        // When you tap a note, show its content in a dialog
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position >= 0 && position < notes.size()) {
                    Note selectedNote = notes.get(position);

                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle(selectedNote.getName())
                            .setMessage(selectedNote.getContent())
                            .setPositiveButton("OK", null)
                            .show();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        // Load full Note objects
        notes = NoteRepository.loadNotes(this);

        // Update the list of names
        noteNames.clear();
        for (Note n : notes) {
            noteNames.add(n.getName());
        }

        // Refresh ListView
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_add) {
            startActivity(new Intent(this, AddNoteActivity.class));
            return true;

        } else if (id == R.id.action_delete) {
            startActivity(new Intent(this, DeleteNoteActivity.class));
            return true;

        } else if (id == R.id.action_use_shared_prefs) {
            NoteRepository.setStorageType(StorageType.SHARED_PREFERENCES);
            loadNotes();
            Toast.makeText(this, "Now using SharedPreferences storage", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_use_file) {
            NoteRepository.setStorageType(StorageType.FILE);
            loadNotes();
            Toast.makeText(this, "Now using File storage", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
