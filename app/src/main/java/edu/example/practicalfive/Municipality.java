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
        int summaryIndex;
        int themeColor;
        int image;
        switch (municipality) {
            case "Beijing": summaryIndex=0; themeColor=R.color.municipality_beijing; image=R.drawable.beijing; website="https://english.beijing.gov.cn/"; break;
            case "Shanghai": summaryIndex=1; themeColor=R.color.municipality_shanghai; image=R.drawable.shanghai; website="https://english.shanghai.gov.cn/"; break;
            case "Chongqing": summaryIndex=2; themeColor=R.color.municipality_chongqing; image=R.drawable.chongqing; website="https://english.cq.gov.cn/"; break;
            case "Tianjin": summaryIndex=3; themeColor=R.color.municipality_tianjin; image=R.drawable.tianjin; website="https://en.tj.gov.cn/"; break;
            default: finish(); return;
        }
        String[] summaries = getResources().getStringArray(R.array.municipalities_array);
        informationView.setText(summaries[summaryIndex]);
        int color = getColor(themeColor);
        nameView.setBackgroundColor(color);
        informationView.setTextColor(color);
        visitButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(color));
        imageView.setImageResource(image);
        imageView.setContentDescription(getString(imageDescription(municipality)));
        visitButton.setOnClickListener(v -> {
            Intent browser = new Intent(Intent.ACTION_VIEW, Uri.parse(website));
            try { startActivity(browser); }
            catch (ActivityNotFoundException ex) { Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show(); }
        });
    }
    private int imageDescription(String city) {
        switch (city) {
            case "Beijing": return R.string.beijing_image_description;
            case "Shanghai": return R.string.shanghai_image_description;
            case "Tianjin": return R.string.tianjin_image_description;
            default: return R.string.chongqing_image_description;
        }
    }
}
