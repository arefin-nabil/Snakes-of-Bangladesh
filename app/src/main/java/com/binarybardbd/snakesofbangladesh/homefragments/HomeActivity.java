package com.binarybardbd.snakesofbangladesh.homefragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bdtopcoder.smartadmob.AdmobAd;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.SearchFragmentActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity {
    BottomNavigationView bottomnav;
    long backPressedTime;
    Toast backPressedToast;
    ImageView menu, aboutapp;
    TextView tooltitel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);



        AdmobAd admobAd = new AdmobAd(this);
        admobAd.initializeAdmobAd();
        admobAd.loadAdmobInterstitialAd();


        bottomnav = findViewById(R.id.bottomnav);
        menu = findViewById(R.id.menu);
        aboutapp = findViewById(R.id.aboutapp);
        tooltitel = findViewById(R.id.tooltitel);

        tooltitel.setOnClickListener(V->{
            loadHomeFragment();
            bottomnav.setSelectedItemId(R.id.home);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        });

        //=================Home page=================
        if (savedInstanceState == null) {
            loadHomeFragment();
        }
        //=================Home page=================

        menu.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "MenuFragment");
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        });

        aboutapp.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, SearchFragmentActivity.class);
            intent.putExtra("load_fragment", "AboutAppFragment");
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        //==================== Bottom Navigation =================
        bottomnav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                FragmentManager fragmentManager = getSupportFragmentManager();
                Fragment currentFragment = fragmentManager.findFragmentById(R.id.framelayout);

                // Begin a transaction only if we're not already on the target fragment
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);

                if (menuItem.getItemId() == R.id.home) {
                    if (!(currentFragment instanceof HomeFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new HomeFragment());
                        fragmentTransaction.commit();
                    }
                } else if (menuItem.getItemId() == R.id.rescuerlist) {
                    if (!(currentFragment instanceof RescuerFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new RescuerFragment());
                        fragmentTransaction.commit();
                    }
                } else if (menuItem.getItemId() == R.id.faquestion) {
                    if (!(currentFragment instanceof QnaFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new QnaFragment());
                        fragmentTransaction.commit();
                    }
                } else if (menuItem.getItemId() == R.id.article) {
                    if (!(currentFragment instanceof ArticleFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new ArticleFragment());
                        fragmentTransaction.commit();

                    }
                }

                return true;
            }
        });
        //==================== Bottom Navigation =================


        //---------- Back Button -----------
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.framelayout);
                if (currentFragment instanceof HomeFragment) {
                    if (backPressedTime + 2000 > System.currentTimeMillis()) {
                        finish();
                        return;
                    } else {
                        backPressedToast = Toast.makeText(HomeActivity.this, "Press again to exit", Toast.LENGTH_SHORT);
                        backPressedToast.show();
                    }
                    backPressedTime = System.currentTimeMillis();
                } else {
                    BottomNavigationView bottomNavigationView = findViewById(R.id.bottomnav);
                    bottomNavigationView.setSelectedItemId(R.id.home);
                }
            }
        });
        //---------- Back Button -----------

    }

    //======================== call Home Fragment ========================
    private void loadHomeFragment() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        // Ensure you use the correct class name with uppercase (HomeFragment)
        HomeFragment homeFragment = new HomeFragment();

        // Replace the current fragment with HomeFragment
        fragmentTransaction.replace(R.id.framelayout, homeFragment);
        fragmentTransaction.addToBackStack(null);  // Optionally add to back stack
        fragmentTransaction.commit();
    }
    //======================== call Home Fragment ========================
}