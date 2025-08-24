package com.rtech.eazynotes.Core.Db;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;


@Entity(tableName = DatabaseHelper.DB_NAME)
public class Schema {
    @PrimaryKey (autoGenerate = true)
    private int id;
    @ColumnInfo(name="title")
    private String title;
    @ColumnInfo (name="data")
    private String data;
    @ColumnInfo(name="time")
    private String date_time;
    @ColumnInfo(name="textColor")
    private String textColor;
    @ColumnInfo(name="bgColor")
    private String bgColor;


    public void setId(int id) {
        this.id = id;
    }

    public Schema(int id, String title, String data, String date_time, String textColor, String bgColor){
        this.id=id;
        this.title=title;
        this.data=data;
        this.date_time=date_time;
        this.textColor=textColor;
        this.bgColor=bgColor;

    }
    @Ignore
    public Schema(String title, String data, String date_time, String textColor, String bgColor){
        this.title=title;
        this.data=data;
        this.date_time=date_time;
        this.textColor=textColor;
        this.bgColor=bgColor;
    }
    @Ignore
    public Schema(){
        //empty constructor
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDate_time() {
        return date_time;
    }

    public void setDate_time(String date_time) {
        this.date_time = date_time;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public String getBgColor() {
        return bgColor;
    }

    public void setBgColor(String bgColor) {
        this.bgColor = bgColor;
    }
}
