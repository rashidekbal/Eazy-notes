package com.rtech.eazynotes.Core.Db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;


import java.util.List;

@Dao
public interface DbDao {
    @Query("select * from NOTES")
    List<Schema> getAllNotes();
    @Insert
    void addNote(Schema data);
    @Update
    void updateNote(Schema data);
    @Query("delete from NOTES where id=:id")
    void deleteNote(int id);
    @Query("select * from NOTES where id=:id")
    Schema getNote(int id);



}
