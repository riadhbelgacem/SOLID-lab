package com.directi.training.dip.exercise_refactored;

import com.directi.training.dip.exercise.MyDatabase;

public class DatabaseWriter implements IWriter
{
    private MyDatabase _database;

    public DatabaseWriter(MyDatabase database)
    {
        _database = database;
    }

    @Override
    public void write(String data)
    {
        _database.write(data);
    }
}

