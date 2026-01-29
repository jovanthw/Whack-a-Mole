package com.example.mobappassingnment2;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.Toolbar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    static ArrayList<Task> tasks = new ArrayList<>();
    static NoteAdapter arrayAdapter;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.main_menu, menu);
        getMenuInflater().inflate(R.menu.main_menu, menu);
        //return true
        return super.onCreateOptionsMenu(menu);

    }
/*
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        super.onOptionsItemSelected(item);
        if (item.getItemId() == R.id.add_note) {
            Intent intent = new Intent(getApplicationContext(), note_editor.class);
            intent.putExtra("noteId", -1);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.about_us) {
            Intent intent = new Intent(getApplicationContext(), com.example.mobappassingnment2.AboutUsActivity.class);
            startActivity(intent);
            return true;
        }
        return false;
    }*/
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.add_note) {
            // Handle "Add note"
            Toast.makeText(this, "Add note clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.about_us) {
            // Handle "About us"
            Toast.makeText(this, "About us clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);

        loadTasksFromSharedPreferences();

        arrayAdapter = new NoteAdapter(this, tasks);
        listView.setAdapter(arrayAdapter);

        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            Intent intent = new Intent(getApplicationContext(), note_editor.class);
            intent.putExtra("noteId", i);
            startActivity(intent);
        });

        listView.setOnItemLongClickListener((adapterView, view, i, l) -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Are you sure?")
                    .setMessage("Do you want to delete this note?")
                    .setPositiveButton("Yes", (dialogInterface, which) -> {
                        tasks.remove(i);
                        arrayAdapter.notifyDataSetChanged();
                        saveTasksToSharedPreferences(getApplicationContext());

                        Toast.makeText(getApplicationContext(), "Note deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        });

    }



    public static void saveTasksToSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.example.assignment2", Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>();
        for (Task task : tasks) {
            set.add(task.serialize());
        }
        sharedPreferences.edit().putStringSet("tasks", set).apply();
    }

    public static void loadTasksFromSharedPreferences() {
        SharedPreferences sharedPreferences = com.example.mobappassingnment2.App.getContext().getSharedPreferences("com.example.assignment2", Context.MODE_PRIVATE);
        Set<String> set = sharedPreferences.getStringSet("tasks", null);
        tasks.clear();
        if (set != null) {
            for (String serialized : set) {
                tasks.add(Task.deserialize(serialized));
            }
        } else {
            tasks.add(new Task("Untitled", "Example note", "general", "pending"));
        }
    }


}
