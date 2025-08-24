package com.rtech.eazynotes;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rtech.eazynotes.Core.Db.DatabaseHelper;
import com.rtech.eazynotes.Core.Db.Schema;
import com.rtech.eazynotes.databinding.ActivityEditorBinding;

import java.util.Date;

public class EditorActivity extends AppCompatActivity {
    ActivityEditorBinding mainXml;
    Schema noteSchema;
    int id;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainXml=ActivityEditorBinding.inflate(getLayoutInflater());
        setContentView(mainXml.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        id=getIntent().getIntExtra("id",-1);
        if(id==-1){
            startNewNote();
        }else{
            SetNoteEditor(id);

        }
        setClickListeners();


    }

    private void setClickListeners() {
        mainXml.backBtn.setOnClickListener(v->{
            finish();

        });

    }

    private void SetNoteEditor(int id) {
        loadNote(id);
        if(noteSchema!=null){
            mainXml.titleEditText.setText(noteSchema.getTitle());
            mainXml.contentEditText.setText(noteSchema.getData());
        }else{
            finish();
            Toast.makeText(this, "something went wrong", Toast.LENGTH_SHORT).show();
        }
    }

    private void startNewNote() {
        mainXml.titleEditText.setText("");
        mainXml.contentEditText.setText("");

    }


    private void loadNote(int id){
        noteSchema=DatabaseHelper.getDbInstance(EditorActivity.this).databaseDAO().getNote(id);
    }


    @Override
    protected void onPause() {
        if(id==-1){
            if(mainXml.titleEditText.getText().toString().trim().isEmpty() && mainXml.contentEditText.getText().toString().trim().isEmpty()){
                Toast.makeText(EditorActivity.this,"Empty Note discarded",Toast.LENGTH_SHORT).show();
            }else{
                noteSchema=new Schema();
                noteSchema.setTitle(mainXml.titleEditText.getText().toString().trim());
                noteSchema.setData(mainXml.contentEditText.getText().toString().trim());
                noteSchema.setDate_time(new Date().toString());
                DatabaseHelper.getDbInstance(this).databaseDAO().addNote(noteSchema);
                Toast.makeText(this, "saved", Toast.LENGTH_SHORT).show();

            }



        }else{
            if(mainXml.titleEditText.getText().toString().trim().isEmpty() && mainXml.contentEditText.getText().toString().trim().isEmpty()){
                DatabaseHelper.getDbInstance(EditorActivity.this).databaseDAO().deleteNote(id);
                Toast.makeText(EditorActivity.this,"Empty Note discarded",Toast.LENGTH_SHORT).show();
            }else{
                noteSchema.setTitle(mainXml.titleEditText.getText().toString().trim());
                noteSchema.setData(mainXml.contentEditText.getText().toString().trim());
                DatabaseHelper.getDbInstance(EditorActivity.this).databaseDAO().updateNote(noteSchema);
                Toast.makeText(this, "saved", Toast.LENGTH_SHORT).show();
            }

        }
        super.onPause();
    }
}