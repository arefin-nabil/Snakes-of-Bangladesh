package com.binarybardbd.snakesofbangladesh.homefragments;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bdtopcoder.smartadmob.AdmobAd;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.ArticleListFragment;
import com.binarybardbd.snakesofbangladesh.listfragments.ListFragmentActivity;
import com.binarybardbd.snakesofbangladesh.listfragments.QnaListFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity {
    BottomNavigationView bottomnav;
    long backPressedTime;
    Toast backPressedToast;
    TextView tooltitel;
    NavigationView navigationid;
    DrawerLayout drawerid;
    MaterialToolbar Mtoolbarid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_home);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawerid), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        askNotificationPermission();


        AdmobAd admobAd = new AdmobAd(this);
        admobAd.initializeAdmobAd();
        admobAd.loadAdmobInterstitialAd();


        bottomnav = findViewById(R.id.bottomnav);
        tooltitel = findViewById(R.id.tooltitel);
        Mtoolbarid = findViewById(R.id.Mtoolbarid);
        drawerid = findViewById(R.id.drawerid);
        navigationid = findViewById(R.id.navigationid);


        // Setup ActionBarDrawerToggle
        setSupportActionBar(Mtoolbarid);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                HomeActivity.this, drawerid, Mtoolbarid, R.string.open, R.string.close);
        drawerid.addDrawerListener(toggle);
        //built in menu icon
        toggle.syncState();
        boolean isDarkMode = (this.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        if (isDarkMode) {
            toggle.getDrawerArrowDrawable().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }else {
            toggle.getDrawerArrowDrawable().setColorFilter(getResources().getColor(android.R.color.black), PorterDuff.Mode.SRC_ATOP);
        }
        //---------------------------------Toolbar Finish-----------------------------------


        //=================Home page=================
        if (savedInstanceState == null) {
            loadHomeFragment();
        }
        //=================Home page=================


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
                    if (!(currentFragment instanceof QnaListFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new QnaListFragment());
                        fragmentTransaction.commit();
                    }
                } else if (menuItem.getItemId() == R.id.article) {
                    if (!(currentFragment instanceof ArticleListFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new ArticleListFragment());
                        fragmentTransaction.commit();

                    }
                }

                return true;
            }
        });
        //==================== Bottom Navigation =================



        //=========================== Navigation Drawer ===========================
        navigationid.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                FragmentManager fragmentManager = getSupportFragmentManager();
                Fragment currentFragment = fragmentManager.findFragmentById(R.id.framelayout);
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                if (menuItem.getItemId() == R.id.home) {
                    if (!(currentFragment instanceof HomeFragment)) {
                        fragmentTransaction.replace(R.id.framelayout, new HomeFragment());
                        fragmentTransaction.commit();
                        // Update Bottom Navigation item
                        bottomnav.setSelectedItemId(R.id.home);  // Select home item in bottom navigation
                    }

                }else if (menuItem.getItemId() == R.id.faquestion) {
                    Intent intent = new Intent(HomeActivity.this, ListFragmentActivity.class);
                    intent.putExtra("load_fragment", "RescuerListFragment");
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }else if (menuItem.getItemId() == R.id.article) {
                    Intent intent = new Intent(HomeActivity.this, ListFragmentActivity.class);
                    intent.putExtra("load_fragment", "ArticleListFragment");
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }else if (menuItem.getItemId() == R.id.shareapp) {
                    shareapp();
                }else if (menuItem.getItemId() == R.id.aboutus) {
                    Intent intent = new Intent(HomeActivity.this, ListFragmentActivity.class);
                    intent.putExtra("load_fragment", "AboutAppFragment");
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }else if (menuItem.getItemId() == R.id.exitapp) {
                    showExitDialog();
                }else if (menuItem.getItemId() == R.id.contactus) {
                    showContactUsDialog();
                }else if (menuItem.getItemId() == R.id.privacypolicy) {
                    Intent intent = new Intent(HomeActivity.this, ListFragmentActivity.class);
                    intent.putExtra("load_fragment", "WebFragment");
                    startActivity(intent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }else if (menuItem.getItemId() == R.id.wildlifeact) {
                    showWildlifeActDialog();
                }else if (menuItem.getItemId() == R.id.rateus){
                    rateus();
                }else if (menuItem.getItemId() == R.id.updatenow){
                    rateus();
                }

                // Close drawer after selection
                drawerid.closeDrawer(GravityCompat.START);

                return false;
            }
        });
        //=========================== Navigation Drawer ===========================


        //---------- Back Button -----------
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {

                // Check if the navigation drawer is open
                if (drawerid.isDrawerOpen(GravityCompat.START)) {
                    // If the drawer is open, close it
                    drawerid.closeDrawer(GravityCompat.START);
                } else {
                    // If the drawer is closed, handle back press logic
                    Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.framelayout);

                    if (currentFragment instanceof HomeFragment) {  // Ensure the fragment name starts with uppercase
                        // If the user is already on the HomeFragment, show a Toast and exit on second back press
                        if (backPressedTime + 2000 > System.currentTimeMillis()) {
                            // Exit the app completely
                            finish();  // This will close the activity
                            return;
                        } else {
                            // Show Toast when back button is pressed the first time
                            backPressedToast = Toast.makeText(HomeActivity.this, "Press again to exit", Toast.LENGTH_SHORT);
                            backPressedToast.show();
                        }

                        backPressedTime = System.currentTimeMillis();
                    } else {
                        // Update the BottomNavigationView icon to reflect the HomeFragment selection
                        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomnav);
                        bottomNavigationView.setSelectedItemId(R.id.home); // Use the ID of your home item in the BottomNavigationView
                    }
                }

            }
        });
        //---------- Back Button -----------

    }

    //====================== Access about us from ToolBar Menu ========================
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu from the XML file
        getMenuInflater().inflate(R.menu.toolmenu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.applogo) {
            Intent intent = new Intent(HomeActivity.this, ListFragmentActivity.class);
            intent.putExtra("load_fragment", "AboutAppFragment");
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            return false;
        }
        return super.onOptionsItemSelected(item);
    }
    //====================== Access about us from ToolBar Menu ========================
    //======================== call Home Fragment ========================
    private void loadHomeFragment() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        HomeFragment homeFragment = new HomeFragment();

        fragmentTransaction.replace(R.id.framelayout, homeFragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }
    //======================== call Home Fragment ========================

    private void shareapp(){
        // The URL of your app on the Google Play Store
        String appPackageName = this.getPackageName(); // This gets your app's package name dynamically
        String appLink = "https://play.google.com/store/apps/details?id=" + appPackageName;

        // Create an Intent to share the app
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "সাপ নিয়ে কৌতূহল? এক ক্লিকেই সব জানতে ডাউনলোড করুন!");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "সাপ নিয়ে কৌতূহল? এক ক্লিকেই সব জানতে ডাউনলোড করুন! " + appLink);

        // Use the chooser to allow the user to choose their preferred app to share with
        Intent chooser = Intent.createChooser(shareIntent, "Share app via");
        startActivity(chooser);
    }

    private void showWildlifeActDialog() {
        // Inflate the custom layout
        LayoutInflater inflater = getLayoutInflater();
        View customView = inflater.inflate(R.layout.wildlifeactdialog, null);

        Button closebutton = customView.findViewById(R.id.closebutton);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(customView);
        AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        // dialog btn workable
        closebutton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=wildlife+act+2012"));
            startActivity(intent);
            dialog.dismiss();

        });

        dialog.show();
    }
    //====================== contact us Alert Dialog ========================

    private void showContactUsDialog() {
        // Inflate the custom layout
        LayoutInflater inflater = getLayoutInflater();
        View customView = inflater.inflate(R.layout.contactusdialog, null);

        AppCompatButton emailbutton = customView.findViewById(R.id.emailbutton);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(customView);
        AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        // dialog btn workable
        emailbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open email app with predefined email
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"nurularefinnabil@gmail.com"}); // Recipient
                intent.putExtra(Intent.EXTRA_SUBJECT, "Default Subject");

                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException ex) {
                    // Handle the case where Gmail is not installed
                    Intent fallbackIntent = new Intent(Intent.ACTION_SENDTO);
                    fallbackIntent.setData(Uri.parse("mailto:nurularefinnabil@gmail.com"));
                    startActivity(Intent.createChooser(fallbackIntent, "Send Email"));
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    private void rateus() {
        String packageName = this.getPackageName(); // Get your app's package name dynamically
        try {
            // Direct link to the Play Store app
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException e) {
            // Fallback to browser if Play Store app is unavailable
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    private void showExitDialog() {
        // Inflate the custom layout
        LayoutInflater inflater = getLayoutInflater();
        View customView = inflater.inflate(R.layout.exitdialog, null);

        AppCompatButton dialogButtonYes = customView.findViewById(R.id.yesbtn);
        AppCompatButton dialogButtonNo = customView.findViewById(R.id.nobtn);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(customView);
        AlertDialog dialog = builder.create();

        // background transparent
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        // dialog btn workable
        dialogButtonYes.setOnClickListener(v -> finishAffinity());
        dialogButtonNo.setOnClickListener(v -> dialog.dismiss());


        dialog.show();
    }

    // Declare the launcher at the top of your Activity/Fragment:
    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    // FCM SDK (and your app) can post notifications.
                } else {
                    // TODO: Inform user that that your app will not show notifications.
                }
            });

    private void askNotificationPermission() {
        // This is only necessary for API level >= 33 (TIRAMISU)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                    PackageManager.PERMISSION_GRANTED) {

            } else if (shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)) {

                LayoutInflater inflater = getLayoutInflater();
                View customView = inflater.inflate(R.layout.exitdialog, null);

                TextView dialog_message = customView.findViewById(R.id.dialog_message);

                dialog_message.setText("নতুন আর্টিকেলের আপডেট পেতে নোটিফিকেশন চালু করুন!");

                AppCompatButton dialogButtonYes = customView.findViewById(R.id.yesbtn);
                AppCompatButton dialogButtonNo = customView.findViewById(R.id.nobtn);

                dialogButtonYes.setText("চালু");
                dialogButtonNo.setText("বন্ধ");

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setView(customView);
                AlertDialog dialog = builder.create();

                // background transparent
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

                // dialog btn workable
                dialogButtonYes.setOnClickListener(v -> {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
                    dialog.dismiss();
                });
                dialogButtonNo.setOnClickListener(v -> dialog.dismiss());


                dialog.show();

            } else {

                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

}