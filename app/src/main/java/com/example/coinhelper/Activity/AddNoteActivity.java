package com.example.coinhelper.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import com.example.coinhelper.Bean.Note;
import com.example.coinhelper.Manage.NoteManager;
import com.example.coinhelper.R;
import com.example.coinhelper.utils.MySesseion;
import com.example.coinhelper.utils.TimeUtility;

import java.util.List;

public class AddNoteActivity extends AppCompatActivity {
    private ImageButton subImaBtn;
    private EditText titleEditText ;
    private EditText contentEditText ;
    private Note note = new Note();
    private NoteManager noteManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        subImaBtn = findViewById(R.id.note_btn_sub);
        titleEditText = findViewById(R.id.editText2);
        contentEditText = findViewById(R.id.editText3);
        noteManager = new NoteManager(this);
        subImaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = titleEditText.getText().toString();
                String content = contentEditText.getText().toString();
                note.setTitle(title);
                note.setBody(content);
                note.setDate(TimeUtility.getCurrentLocalTime());
                note.setUsername(MySesseion.USER.getUsername());
                noteManager.addNote(note);
//                List<Note> noteList = noteManager.getAllNotesByUsername(MySesseion.USER.getUsername());
                finish();
            }
        });
    }
}