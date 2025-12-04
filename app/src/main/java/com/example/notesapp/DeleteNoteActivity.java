package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.example.notesapp.data.NoteRepository;
import com.example.notesapp.model.Note;

import java.util.ArrayList;
import java.util.List;

public class DeleteNoteActivity extends AppCompatActivity {

    private ListView listViewDelete;
    private Button buttonDelete;
    private List<String> noteNames = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_note);
        setTitle(getString(R.string.delete_note_title));

        listViewDelete = findViewById(R.id.listViewDelete);
        buttonDelete = findViewById(R.id.buttonDelete);

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_single_choice, noteNames);
        listViewDelete.setAdapter(adapter);
        listViewDelete.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        loadNotes();

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int position = listViewDelete.getCheckedItemPosition();
                if (position == ListView.INVALID_POSITION) {
                    Toast.makeText(DeleteNoteActivity.this,
                            getString(R.string.toast_select_note),
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                String nameToDelete = noteNames.get(position);
                NoteRepository.deleteNote(DeleteNoteActivity.this, nameToDelete);
                finish(); // back to main screen
            }
        });
    }

    private void loadNotes() {
        noteNames.clear();
        List<Note> notes = NoteRepository.loadNotes(this);
        for (Note n : notes) {
            noteNames.add(n.getName());
        }
        adapter.notifyDataSetChanged();
    }
}
