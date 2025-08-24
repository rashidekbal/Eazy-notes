package com.rtech.eazynotes;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.rtech.eazynotes.Core.Db.DatabaseHelper;
import com.rtech.eazynotes.Core.Db.Schema;
import com.rtech.eazynotes.adapters.NoteListAdapter;
import com.rtech.eazynotes.databinding.ActivityHomeBinding;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    ActivityHomeBinding mainXml;
    List<Schema> noteList;
    StaggeredGridLayoutManager layoutManager;
    NoteListAdapter adapter;
    boolean firstLoad=true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainXml=ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(mainXml.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        noteList=new ArrayList<>();
        firstLoad=false;
        loadNotes();
        setClickListeners();

    }

    private void loadNotes() {

        noteList=DatabaseHelper.getDbInstance(HomeActivity.this).databaseDAO().getAllNotes();
        if(!noteList.isEmpty()){
            layoutManager=new StaggeredGridLayoutManager(2,StaggeredGridLayoutManager.VERTICAL);
            adapter=new NoteListAdapter(HomeActivity.this,noteList);
            mainXml.noteListRecyclerView.setLayoutManager(layoutManager);
            mainXml.noteListRecyclerView.setAdapter(adapter);
            adapter.notifyDataSetChanged();
            mainXml.tools.setVisibility(View.GONE);
            mainXml.noteListRecyclerView.setVisibility(View.VISIBLE);



        }else{
            mainXml.tools.setVisibility(View.VISIBLE);
            mainXml.noteListRecyclerView.setVisibility(View.GONE);
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
           if(!firstLoad){
               loadNotes();
           }

    }


    private void setClickListeners() {
        mainXml.addNoteBtn.setOnClickListener(v->{
            startActivity(new Intent(HomeActivity.this,EditorActivity.class));
        });
    }

}