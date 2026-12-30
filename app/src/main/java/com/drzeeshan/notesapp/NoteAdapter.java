package com.drzeeshan.notesapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteVH> {

    private Context context;
    private List<Note> list;

    public NoteAdapter(Context ctx, List<Note> list) {
        this.context = ctx;
        this.list = list;
    }

    @NonNull
    @Override
    public NoteVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        return new NoteVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteVH holder, int position) {
        Note note = list.get(position);
        holder.tvTitle.setText(note.getTitle());

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, ViewNoteActivity.class);
            i.putExtra("note_id", note.getId());
            context.startActivity(i);
        });

        // Optional: long press delete (simple)
        holder.itemView.setOnLongClickListener(v -> {
            // could call back to activity to delete; kept simple: not implemented here
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class NoteVH extends RecyclerView.ViewHolder {
        TextView tvTitle;
        public NoteVH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvNoteTitle);
        }
    }
}
