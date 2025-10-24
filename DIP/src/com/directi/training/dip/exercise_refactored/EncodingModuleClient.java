package com.directi.training.dip.exercise_refactored;

import com.directi.training.dip.exercise.MyDatabase;

public class EncodingModuleClient
{
    public static void main(String[] args)
    {
        IReader fileReader = new FileReader("DIP/src/com/directi/training/dip/exercise/beforeEncryption.txt");
        IWriter fileWriter = new FileWriter("DIP/src/com/directi/training/dip/exercise/afterEncryption.txt");
        EncodingModule encodingModule1 = new EncodingModule(fileReader, fileWriter);
        encodingModule1.encode();

        IReader networkReader = new NetworkReader("http://myfirstappwith.appspot.com/index.html");
        IWriter databaseWriter = new DatabaseWriter(new MyDatabase());
        EncodingModule encodingModule2 = new EncodingModule(networkReader, databaseWriter);
        encodingModule2.encode();
    }
}

