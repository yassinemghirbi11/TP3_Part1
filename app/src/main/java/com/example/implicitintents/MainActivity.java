package com.example.implicitintents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;

public class MainActivity extends AppCompatActivity {

    private EditText mWebsiteEditText;
    private EditText mLocationEditText;
    private EditText mShareEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mWebsiteEditText  = findViewById(R.id.website_edittext);
        mLocationEditText = findViewById(R.id.location_edittext);
        mShareEditText    = findViewById(R.id.share_edittext);

        Button openWebsiteButton  = findViewById(R.id.open_website_button);
        Button openLocationButton = findViewById(R.id.open_location_button);
        Button shareTextButton    = findViewById(R.id.share_text_button);

        // ── 1. Open Website ──────────────────────────────────────
        openWebsiteButton.setOnClickListener(v -> {
            String url = mWebsiteEditText.getText().toString().trim();
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "http://" + url;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            try {
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "No browser app found!", Toast.LENGTH_SHORT).show();
            }
        });

        // ── 2. Open Location ─────────────────────────────────────
        openLocationButton.setOnClickListener(v -> {
            String location = mLocationEditText.getText().toString().trim();
            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
            Intent intent = new Intent(Intent.ACTION_VIEW, geoUri);
            try {
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "No maps app found!", Toast.LENGTH_SHORT).show();
            }
        });

        // ── 3. Share Text ─────────────────────────────────────────
        shareTextButton.setOnClickListener(v -> {
            String text = mShareEditText.getText().toString().trim();
            ShareCompat.IntentBuilder
                    .from(MainActivity.this)
                    .setType("text/plain")
                    .setChooserTitle("Share this text with:")
                    .setText(text)
                    .startChooser();
        });
    }
}