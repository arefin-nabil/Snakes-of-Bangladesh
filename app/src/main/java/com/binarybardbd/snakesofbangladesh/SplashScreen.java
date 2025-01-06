package com.binarybardbd.snakesofbangladesh;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bdtopcoder.smartadmob.AdmobAd;
import com.binarybardbd.snakesofbangladesh.homefragments.HomeActivity;

public class SplashScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);


        ImageView imageView = findViewById(R.id.imageView);
        TextView textView = findViewById(R.id.textView);

        // Load animations
        Animation slideTopToBottom = AnimationUtils.loadAnimation(this, R.anim.slide_top_to_bottom);

        // Start animations
        imageView.startAnimation(slideTopToBottom);
        textView.startAnimation(slideTopToBottom);

        AdmobAd admobAd = new AdmobAd(this);
        admobAd.initializeAdmobAd();
        admobAd.loadAdmobInterstitialAd();

//=============== handle splash screen ==========================
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashScreen.this, HomeActivity.class);
                startActivity(intent);
                finish();
                //slide in, out animation for activity
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        }, 2000);
//=============== handle splash screen ==========================


    }
}