package com.example.mobappassingnment2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class note_editor extends AppCompatActivity {

    int noteId;
    EditText titleEditText, contentEditText;
    Spinner categorySpinner, statusSpinner;
    Button doneButton;

    String[] categories = {"general", "KIV", "important", "urgent"};
    String[] statuses = {"pending", "in progress", "completed"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_editor);

        titleEditText = findViewById(R.id.titleEditText);
        contentEditText = findViewById(R.id.contentEditText);
        categorySpinner = findViewById(R.id.categorySpinner);
        statusSpinner = findViewById(R.id.statusSpinner);
        doneButton = findViewById(R.id.doneButton);

        // Setup spinners
        categorySpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));
        statusSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, statuses));

        Intent intent = getIntent();
        noteId = intent.getIntExtra("noteId", -1);

        if (noteId != -1) {
            Task task = com.example.mobappassingnment2.MainActivity.tasks.get(noteId);
            titleEditText.setText(task.getTitle());
            contentEditText.setText(task.getDescription());
            categorySpinner.setSelection(getIndex(categories, task.getCategory()));
            statusSpinner.setSelection(getIndex(statuses, task.getStatus()));
        }

        doneButton.setOnClickListener(view -> {
            String title = titleEditText.getText().toString().trim();
            String description = contentEditText.getText().toString().trim();
            String category = categorySpinner.getSelectedItem().toString();
            String status = statusSpinner.getSelectedItem().toString();

            if (title.isEmpty()) title = "Untitled";

            Task task = new Task(title, description, category, status);

            if (noteId != -1) {
                com.example.mobappassingnment2.MainActivity.tasks.set(noteId, task);
            } else {
                com.example.mobappassingnment2.MainActivity.tasks.add(task);
            }

            com.example.mobappassingnment2.MainActivity.saveTasksToSharedPreferences(getApplicationContext());
            com.example.mobappassingnment2.MainActivity.arrayAdapter.notifyDataSetChanged();

            Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private int getIndex(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equalsIgnoreCase(value)) return i;
        }
        return 0;
    }
}
