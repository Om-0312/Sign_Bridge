package com.rakmo.sign;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rakmo.sign.ai.SignAssistant;
import com.rakmo.sign.utils.SavedPhrasesManager;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final int REQUEST_CODE_SPEECH_INPUT = 1;

    private Button btnSpeak, btnSaved, btnTryAI;
    private SignAssistant assistant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        assistant = new SignAssistant(this);
        btnSpeak  = findViewById(R.id.btnSpeak);
        btnSaved  = findViewById(R.id.btnSaved);
        btnTryAI  = findViewById(R.id.btnTryAI);

        btnSpeak.setOnClickListener(v -> startSpeechToText());

        btnSaved.setOnClickListener(v ->
                startActivity(new Intent(this, SavedPhrasesActivity.class))
        );

        btnTryAI.setOnClickListener(v -> {
            Intent i = new Intent(this, SignBridgeCamera.class);
            startActivity(i);
        });
    }

    private void startSpeechToText() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault());
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT,
                "Speak now…");

        try {
            startActivityForResult(intent, REQUEST_CODE_SPEECH_INPUT);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this,
                    "Speech recognition not supported",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_SPEECH_INPUT
                && resultCode == RESULT_OK
                && data != null) {

            String spoken = data.getStringArrayListExtra(
                            RecognizerIntent.EXTRA_RESULTS)
                    .get(0)
                    .toLowerCase()
                    .trim();

            Toast.makeText(this,
                    "You said: " + spoken,
                    Toast.LENGTH_SHORT).show();

            String key = assistant.interpretPhrase(spoken);
            if (key != null) {
                playPhrase(key);
            } else {
                Intent i = new Intent(this, AIConceptActivity.class);
                i.putExtra("spokenPhrase", spoken);
                startActivity(i);
            }
        }
    }

    private void playPhrase(String phraseKey) {
        if (phraseKey == null || phraseKey.isEmpty()) {
            Toast.makeText(this,
                    "Invalid phrase",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int resId = assistant.getVideoForPhrase(phraseKey);
        Log.d("MainActivity", "Phrase: " + phraseKey + ", VideoResId: " + resId);

        if (resId < 0) {
            Toast.makeText(this,
                    "Video missing for “" + phraseKey + "”",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        SavedPhrasesManager.addPhrase(this, phraseKey);
        Intent i = new Intent(this, VideoActivity.class);
        i.putExtra("videoResId", resId);
        i.putExtra("phrase", phraseKey);
        startActivity(i);
    }
}