package com.rakmo.sign;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class VideoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);

        TextView phraseText = findViewById(R.id.phraseTextView);
        VideoView vv  = findViewById(R.id.videoView);
        Button replay = findViewById(R.id.replayButton);
        Button back   = findViewById(R.id.backButton);

        int vid = getIntent().getIntExtra("videoResId", -1);
        String phrase = getIntent().getStringExtra("phrase");
        phraseText.setText(phrase != null ? phrase : "—");

        if (vid < 0 || phrase == null) {
            Toast.makeText(this,
                    "Missing content",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Uri uri = Uri.parse("android.resource://"
                + getPackageName() + "/" + vid);
        vv.setVideoURI(uri);
        vv.start();

        replay.setOnClickListener(v -> {
            vv.seekTo(0);
            vv.start();
        });
        back.setOnClickListener(v -> finish());
    }
}