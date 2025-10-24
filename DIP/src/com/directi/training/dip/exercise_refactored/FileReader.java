package com.directi.training.dip.exercise_refactored;

import java.io.BufferedReader;
import java.io.IOException;

public class FileReader implements IReader
{
    private String _filename;

    public FileReader(String filename)
    {
        _filename = filename;
    }

    @Override
    public String read()
    {
        BufferedReader reader = null;
        StringBuilder content = new StringBuilder();
        try {
            reader = new BufferedReader(new java.io.FileReader(_filename));
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        } catch (IOException e) {
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                }
            }
        }
        return content.toString();
    }
}

