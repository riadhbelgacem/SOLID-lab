package com.directi.training.dip.exercise_refactored;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class NetworkReader implements IReader
{
    private String _url;

    public NetworkReader(String url)
    {
        _url = url;
    }

    @Override
    public String read()
    {
        StringBuilder content = new StringBuilder();
        try {
            URL url = new URL(_url);
            InputStream in = url.openStream();
            InputStreamReader reader = new InputStreamReader(in);
            int c;
            while ((c = reader.read()) != -1) {
                content.append((char) c);
            }
        } catch (Exception e) {
        }
        return content.toString();
    }
}

