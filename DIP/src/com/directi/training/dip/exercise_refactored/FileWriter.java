package com.directi.training.dip.exercise_refactored;

import java.io.BufferedWriter;
import java.io.IOException;

public class FileWriter implements IWriter
{
    private String _filename;

    public FileWriter(String filename)
    {
        _filename = filename;
    }

    @Override
    public void write(String data)
    {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new java.io.FileWriter(_filename));
            writer.write(data);
        } catch (IOException e) {
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                }
            }
        }
    }
}

