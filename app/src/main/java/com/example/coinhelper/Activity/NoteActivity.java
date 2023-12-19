package com.example.coinhelper.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Adapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;

import com.example.coinhelper.Adapter.NoteAdapter;
import com.example.coinhelper.Bean.Note;
import com.example.coinhelper.Manage.NoteManager;
import com.example.coinhelper.R;
import com.example.coinhelper.utils.MySesseion;

import java.util.List;

public class NoteActivity extends AppCompatActivity {
    private ImageView addImageView;
    private List<Note> noteList;
    private NoteManager noteManager;
    private NoteAdapter noteAdapter;
    private ListView noteListView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);
        addImageView = findViewById(R.id.note_addnote);
        noteManager = new NoteManager(this);
        noteListView = findViewById(R.id.note_listview);
        Inteview();
        addImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                 Intent intent = new Intent(NoteActivity.this, AddNoteActivity.class);
                 startActivity(intent);
            }
        });
    }
    @Override
    public void onResume() {
        super.onResume();
        Inteview();
    }
    private void Inteview(){
        noteList = noteManager.getAllNotesByUsername(MySesseion.USER.getUsername());
        noteAdapter = new NoteAdapter(this,noteList);
        noteListView.setAdapter(noteAdapter);
    }
}