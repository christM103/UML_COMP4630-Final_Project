package com.mobileapp.defineit;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class SearchHistoryManager {
    // File to save history

    private static final String File_name = "search_history.txt";

    // max number of words in history
    private static final int  Max_words = 10;

    // add word to the history, if exist moves word to top
    public static synchronized void add_word(Context context, String word){
        if (word == null || word.trim().isEmpty()){
            return;
        }

        File file = new File(context.getFilesDir(), File_name);

        // Get the current history list
        List<String> history = gethistory(context);

        // DEBUG: Check what we're getting
        android.util.Log.d("SearchHistory", "Current history size: " + history.size());
        android.util.Log.d("SearchHistory", "Adding word: " + word);

        // remove existing word
        history.remove(word);

        // add word to top
        history.add(0, word);

        // limit the size
        if(history.size() > Max_words){
            history = history.subList(0, Max_words);
        }

        // DEBUG: Check what we're saving
        android.util.Log.d("SearchHistory", "Saving history size: " + history.size());

        // write to file
        try(FileOutputStream outputStream = new FileOutputStream(file)){
            StringBuilder fh = new StringBuilder();
            for(String w : history){
                fh.append(w).append("\n");
            }
            outputStream.write(fh.toString().getBytes(StandardCharsets.UTF_8));
            android.util.Log.d("SearchHistory", "Successfully saved to file");
        } catch (IOException e){
            android.util.Log.e("SearchHistory", "Error saving: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // get the search history from file
    public static synchronized List<String> gethistory(Context context)
    {
        File file = new File(context.getFilesDir(),File_name);
        List<String> list = new ArrayList<>();

        if(!file.exists()){
            return list;

        }
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null){
                if (!line.trim().isEmpty()){
                    list.add(line.trim());
                }
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return list;
    }


    // clear a specific word from history history
    public static synchronized void remove_word(Context content, String word){
        List<String>history = gethistory(content);
        history.remove(word);
        savehistory(content,history);
    }

    // clear all history
    public static synchronized void clear_history(Context context){
        File file = new File(context.getFilesDir(),File_name);
        if (file.exists()){
            file.delete();
        }
    }

    // save history to file
    private static void savehistory(Context context, List<String> history){
        File file = new File(context.getFilesDir(),File_name);
        try (FileOutputStream outputStream = new FileOutputStream(file)){
            StringBuilder content = new StringBuilder();
            for (String w : history){
                content.append(w).append("\n");
            }
            outputStream.write(content.toString().getBytes(StandardCharsets.UTF_8));
        }catch (IOException e){
            e.printStackTrace();
        }

    }

}
