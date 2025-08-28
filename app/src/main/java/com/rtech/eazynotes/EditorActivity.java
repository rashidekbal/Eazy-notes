package com.rtech.eazynotes;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rtech.eazynotes.Core.Db.DatabaseHelper;
import com.rtech.eazynotes.Core.Db.Schema;
import com.rtech.eazynotes.databinding.ActivityEditorBinding;

import java.util.Date;

public class EditorActivity extends AppCompatActivity {
    ActivityEditorBinding mainXml;
    Schema noteSchema;
    int id;
    BottomSheetDialog bottomSheetDialog;
    FrameLayout bottomSheetFrameLayout;
    BottomSheetBehavior<FrameLayout> bottomSheetBehavior;
    String bgColor="#FFFFFFFF";
    String textColor="#FF000000";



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
        prepareBottomSheet();
        id=getIntent().getIntExtra("id",-1);
        if(id==-1){
            startNewNote();
        }else{
            SetNoteEditor(id);

        }
        setClickListeners();



    }

    private void prepareBottomSheet() {
        bottomSheetDialog=new BottomSheetDialog(this);
        bottomSheetFrameLayout=bottomSheetDialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
        bottomSheetDialog.setCancelable(true);
        if(bottomSheetFrameLayout != null){
            bottomSheetBehavior=BottomSheetBehavior.from(bottomSheetFrameLayout);
            bottomSheetBehavior.setFitToContents(true);
        }


    }

    private void setClickListeners() {
        mainXml.backBtn.setOnClickListener(v->{
            finish();

        });
        mainXml.backgroundColorBtn.setOnClickListener(v->{
            bottomSheetDialog.setContentView(R.layout.color_selector);
            showBgADialog();


        });
        mainXml.textColorBtn.setOnClickListener(v->{
            bottomSheetDialog.setContentView(R.layout.color_selector);
            showTextColorDialog();


        });
        mainXml.optionsBtn.setOnClickListener(v->{
            showOptionsDialog();


        });

    }

    private void showTextColorDialog() {
        String type="textColor";
      setSelector(type);
      bottomSheetDialog.show();
    }

    private void showOptionsDialog() {
        bottomSheetDialog.show();
        
    }

    private void showBgADialog() {
        String type="background";
        setSelector(type);
        bottomSheetDialog.show();
    }

    private void SetNoteEditor(int id) {
        loadNote(id);
        if(noteSchema!=null){
            mainXml.titleEditText.setText(noteSchema.getTitle());
            mainXml.contentEditText.setText(noteSchema.getData());
            mainXml.main.setBackgroundColor(Color.parseColor(noteSchema.getBgColor()));
            mainXml.titleEditText.setTextColor(Color.parseColor(noteSchema.getTextColor()));
            mainXml.contentEditText.setTextColor(Color.parseColor(noteSchema.getTextColor()));
            bgColor=noteSchema.getBgColor();
            textColor=noteSchema.getTextColor();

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
                noteSchema.setBgColor(bgColor);
                noteSchema.setTextColor(textColor);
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
                noteSchema.setDate_time(new Date().toString());
                noteSchema.setBgColor(bgColor);
                noteSchema.setTextColor(textColor);
                DatabaseHelper.getDbInstance(EditorActivity.this).databaseDAO().updateNote(noteSchema);
                Toast.makeText(this, "saved", Toast.LENGTH_SHORT).show();
            }

        }
        super.onPause();
    }
    private void setSelector(String type){
        FrameLayout set1=bottomSheetDialog.findViewById(R.id.set1);
        FrameLayout set2=bottomSheetDialog.findViewById(R.id.set2);
        FrameLayout set3=bottomSheetDialog.findViewById(R.id.set3);
        FrameLayout set4=bottomSheetDialog.findViewById(R.id.set4);
        FrameLayout set5=bottomSheetDialog.findViewById(R.id.set5);
        FrameLayout set6=bottomSheetDialog.findViewById(R.id.set6);
        FrameLayout set7=bottomSheetDialog.findViewById(R.id.set7);

        set1.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });
        set2.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });

        set3.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });
        set4.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });
        set5.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });
        set6.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });
        set7.setOnClickListener(v->{
            setColor(v.getTag().toString(),type);

        });

    }
    private void setColor(String color,String type){
        if(type.equals("background")){
            bgColor=color;
            mainXml.main.setBackgroundColor(Color.parseColor(color));
        }else{
            textColor=color;
            mainXml.titleEditText.setTextColor(Color.parseColor(color));
            mainXml.contentEditText.setTextColor(Color.parseColor(color));
        }
        bottomSheetDialog.dismiss();

    }
}