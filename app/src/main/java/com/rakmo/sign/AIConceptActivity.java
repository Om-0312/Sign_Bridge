package com.rakmo.sign;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.VideoView;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;

public class AIConceptActivity extends AppCompatActivity {

    TextView txtPhrase, txtStatus;
    VideoView videoDemo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aiconcept);

        txtPhrase = findViewById(R.id.txtPhrase);
        txtStatus = findViewById(R.id.txtStatus);
        videoDemo = findViewById(R.id.videoDemo);

        String phrase = getIntent().getStringExtra("spokenPhrase");
        txtPhrase.setText("🗣️ You said: \"" + phrase + "\"");
        txtStatus.setText("🤖 AI is generating sign animation for: \"" + phrase + "\"");

        // Load a sample video (you can replace with animated avatar or Lottie later)
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.sample_sign);
        videoDemo.setVideoURI(uri);
        videoDemo.start();
    }
}