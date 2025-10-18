package com.rakmo.sign;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rakmo.sign.ai.SignAssistant;
import com.rakmo.sign.utils.SavedPhrasesManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SavedPhrasesActivity extends AppCompatActivity {
    private RecyclerView phraseGridSaved;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_phrases);

        phraseGridSaved = findViewById(R.id.phraseGridSaved);
        phraseGridSaved.setLayoutManager(new GridLayoutManager(this, 2));

        Set<String> saved = SavedPhrasesManager.getAll(this);
        List<String> list = new ArrayList<>(saved);

        PhraseAdapter adapter = new PhraseAdapter(list, phrase -> {
            int vid = new SignAssistant(this).getVideoForPhrase(phrase);
            Log.d("SavedPhrases", "Phrase: " + phrase + ", VideoResId: " + vid);

            if (vid < 0) {
                Toast.makeText(this,
                        "No video for “" + phrase + "”",
                        Toast.LENGTH_SHORT).show();
            } else {
                Intent i = new Intent(this, VideoActivity.class);
                i.putExtra("videoResId", vid);
                i.putExtra("phrase", phrase);
                startActivity(i);
            }
        });

        phraseGridSaved.setAdapter(adapter);
    }
}