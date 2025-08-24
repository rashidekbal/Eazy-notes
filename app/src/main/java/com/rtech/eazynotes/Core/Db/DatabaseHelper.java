package com.rtech.eazynotes.Core.Db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.rtech.eazynotes.Constants.ENUM;

@Database(entities = Schema.class,exportSchema = false,version = 1)
public abstract class DatabaseHelper extends RoomDatabase {
    public static final String DB_NAME= "NOTES";
    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getDbInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context,DatabaseHelper.class,DB_NAME).fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }
        return  instance;

    }
    public abstract DbDao databaseDAO();
}
