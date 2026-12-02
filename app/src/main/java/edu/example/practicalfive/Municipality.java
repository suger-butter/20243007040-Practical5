package edu.example.practicalfive;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Activity;


public class Municipality extends Activity {
    private String municipality;
    private String website;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_municipality);
        String supplied = getIntent().getStringExtra(TextProcessor.EXTRA_MUNICIPALITY);
        municipality = TextProcessor.processMunicipality(supplied);
        if (municipality == null) { finish(); return; }

        TextView nameView = findViewById(R.id.municipalityName);
        TextView informationView = findViewById(R.id.municipalityInformation);
        ImageView imageView = findViewById(R.id.municipalityImage);
        Button visitButton = findViewById(R.id.visitSiteButton);
        nameView.setText(municipality);
    }
}
