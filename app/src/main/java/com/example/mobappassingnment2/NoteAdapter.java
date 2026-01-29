package com.example.mobappassingnment2;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class NoteAdapter extends ArrayAdapter<Task> {

    private final Activity context;
    private final ArrayList<Task> tasks;

    public NoteAdapter(Activity context, ArrayList<Task> tasks) {
        super(context, R.layout.custom_note_item, tasks);
        this.context = context;
        this.tasks = tasks;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.custom_note_item, null, true);

        TextView titleView = rowView.findViewById(R.id.titleText);
        TextView contentView = rowView.findViewById(R.id.contentText);
        TextView categoryView = rowView.findViewById(R.id.categoryText);
        TextView statusView = rowView.findViewById(R.id.statusText);

        Task task = tasks.get(position);
        titleView.setText(task.getTitle());
        contentView.setText(task.getDescription());
        categoryView.setText("Category: " + task.getCategory());
        statusView.setText("Status: " + task.getStatus());

        return rowView;
    }
}
