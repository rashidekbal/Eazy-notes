package com.rtech.eazynotes.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rtech.eazynotes.Core.Db.Schema;
import com.rtech.eazynotes.EditorActivity;
import com.rtech.eazynotes.HomeActivity;
import com.rtech.eazynotes.R;

import java.util.List;

public class NoteListAdapter extends RecyclerView.Adapter<NoteListAdapter.viewHolder>{
    Context context;
    List<Schema> noteList;
    public NoteListAdapter(Context context, List<Schema> noteList){
        this.context=context;
        this.noteList=noteList;

    }
    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.note_card,parent,false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        holder.title.setText(noteList.get(position).getTitle());
        holder.data.setText(noteList.get(position).getData());
        holder.mainLayout.setOnClickListener(v->{
            context.startActivity(new Intent(context, EditorActivity.class).putExtra("id",noteList.get(position).getId()));
        });

    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {
        TextView title,data;
        LinearLayout mainLayout;
        public viewHolder(@NonNull View itemView) {
            super(itemView);
            title=itemView.findViewById(R.id.title);
            data=itemView.findViewById(R.id.data);
            mainLayout=itemView.findViewById(R.id.parent);

        }
    }
}
