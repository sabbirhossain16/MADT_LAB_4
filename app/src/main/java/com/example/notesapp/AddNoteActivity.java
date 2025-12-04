package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.notesapp.data.NoteRepository;
import com.example.notesapp.model.Note;

public class AddNoteActivity extends AppCompatActivity {

    private EditText editTextName;
    private EditText editTextContent;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        setTitle(getString(R.string.add_note_title));

        editTextName = findViewById(R.id.editTextName);
        editTextContent = findViewById(R.id.editTextContent);
        buttonSave = findViewById(R.id.buttonSave);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editTextName.getText().toString().trim();
                String content = editTextContent.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(AddNoteActivity.this,
                            getString(R.string.toast_empty_name),
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(content)) {
                    Toast.makeText(AddNoteActivity.this,
                            getString(R.string.toast_empty_content),
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Note note = new Note(name, content);
                NoteRepository.saveNote(AddNoteActivity.this, note);
                finish(); // go back to MainActivity
            }
        });
    }
}
