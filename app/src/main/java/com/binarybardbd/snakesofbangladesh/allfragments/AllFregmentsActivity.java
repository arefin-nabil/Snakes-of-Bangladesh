package com.binarybardbd.snakesofbangladesh.allfragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bdtopcoder.smartadmob.AdmobAd;
import com.binarybardbd.snakesofbangladesh.MyAdmob;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.listfragments.MenuFragment;

public class AllFregmentsActivity extends AppCompatActivity {
    FrameLayout frameLayout;
    ImageView backbtn;
    TextView tooltitel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_fregments);

        frameLayout = findViewById(R.id.framelayout1);
        backbtn = findViewById(R.id.backbtn);
        tooltitel = findViewById(R.id.tooltitel);

        MyAdmob.checkAdStatus(this);

        AdmobAd admobAd = new AdmobAd(this);
        admobAd.loadBanner(findViewById(R.id.bannerAd));

        //---------- Back Button -----------
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });
        //---------- Back Button -----------



        //---------- Marquee Text for ToolBar -----------
        tooltitel.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        tooltitel.setMarqueeRepeatLimit(-1);
        tooltitel.setSelected(true);
        //---------- Marquee Text for ToolBar ENDS -----------

        backbtn.setOnClickListener(v ->{
            finish();
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.commit();



        String fragmentToLoad1 = getIntent().getStringExtra("load_fragment");
        if ("SnakebiteFragment".equals(fragmentToLoad1)) {
            fragmentTransaction.replace(R.id.framelayout1, new SnakebiteFragment());
        }

        String fragmentToLoad2 = getIntent().getStringExtra("load_fragment");
        if ("HospFragment".equals(fragmentToLoad2)) {
            fragmentTransaction.replace(R.id.framelayout1, new HospFragment());
        }

        String fragmentToLoad3 = getIntent().getStringExtra("load_fragment");
        if ("PosterFragment".equals(fragmentToLoad3)) {
            fragmentTransaction.replace(R.id.framelayout1, new PosterFragment());
        }

        String fragmentToLoad4 = getIntent().getStringExtra("load_fragment");
        if ("EmergencyFragment".equals(fragmentToLoad4)) {
            fragmentTransaction.replace(R.id.framelayout1, new EmergencyFragment());
        }

        String fragmentToLoad5 = getIntent().getStringExtra("load_fragment");
        if ("BerescuerFragment".equals(fragmentToLoad5)) {
            fragmentTransaction.replace(R.id.framelayout1, new BeRescuerFragment());
        }

        String fragmentToLoad6 = getIntent().getStringExtra("load_fragment");
        if ("NonVenomFragment".equals(fragmentToLoad6)) {
            Snakedetail();
        }

        String fragmentToLoad7 = getIntent().getStringExtra("load_fragment");
        if ("MidVenomFragment".equals(fragmentToLoad7)) {
            Snakedetail();
        }

        String fragmentToLoad8 = getIntent().getStringExtra("load_fragment");
        if ("VenomousFragment".equals(fragmentToLoad8)) {
            Snakedetail();
        }

        String fragmentToLoad9 = getIntent().getStringExtra("load_fragment");
        if ("SeaSnakesFragment".equals(fragmentToLoad9)) {
            Snakedetail();
        }

        String fragmentToLoad10 = getIntent().getStringExtra("load_fragment");
        if ("ArticleListFragment".equals(fragmentToLoad10)) {
            ArticleDetail();
        }

        String fragmentToLoad11 = getIntent().getStringExtra("load_fragment");
        if ("ArticleFragment".equals(fragmentToLoad11)) {
            ArticleDetail();
        }

        String fragmentToLoad12 = getIntent().getStringExtra("load_fragment");
        if ("PhotoViewFragment".equals(fragmentToLoad12)) {

            Intent intent = getIntent();
            String image = intent.getStringExtra("image");
            PhotoViewFragment PhotoViewFragment = new PhotoViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("image", image);

            PhotoViewFragment.setArguments(bundle);

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.framelayout1, PhotoViewFragment)
                    .commit();

        }

        String fragmentToLoad13 = getIntent().getStringExtra("load_fragment");
        if ("RescuerRequestFragment".equals(fragmentToLoad13)) {
            RescuerRequest();
        }

        String fragmentToLoad14 = getIntent().getStringExtra("load_fragment");
        if ("PhotoView".equals(fragmentToLoad14)) {

            Intent intent = getIntent();
            String image = intent.getStringExtra("image");
            PhotoViewFragment PhotoViewFragment = new PhotoViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("image", image);

            PhotoViewFragment.setArguments(bundle);

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.framelayout1, PhotoViewFragment)
                    .commit();

        }

    }


    private void Snakedetail(){
        //Get data from NonvenomFragment
        Intent intent = getIntent();
        String snakebangname = intent.getStringExtra("snakebangname");
        String snakeengname = intent.getStringExtra("snakeengname");
        String snakesciname = intent.getStringExtra("snakesciname");
        String identity = intent.getStringExtra("identity");
        String detail = intent.getStringExtra("detail");
        String ending = intent.getStringExtra("ending");
        String image1 = intent.getStringExtra("image1");
        String image2 = intent.getStringExtra("image2");
        String image3 = intent.getStringExtra("image3");

        // Pass data to SnakeDetailFragment
        SnakeDetailFragment SnakeDetailFragment = new SnakeDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("snakebangname", snakebangname);
        bundle.putString("snakeengname", snakeengname);
        bundle.putString("snakesciname", snakesciname);
        bundle.putString("identity", identity);
        bundle.putString("detail", detail);
        bundle.putString("ending", ending);
        bundle.putString("image1", image1);
        bundle.putString("image2", image2);
        bundle.putString("image3", image3);
        SnakeDetailFragment.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.framelayout1, SnakeDetailFragment)
                .commit();
    }

    private void ArticleDetail(){
        //Get data from Article list fragment
        Intent intent = getIntent();
        String coverimg = intent.getStringExtra("coverimg");
        String title = intent.getStringExtra("title");
        String author = intent.getStringExtra("author");
        String authorimg = intent.getStringExtra("authorimg");
        String authordesc = intent.getStringExtra("authordesc");
        String text1 = intent.getStringExtra("text1");
        String text2 = intent.getStringExtra("text2");
        String sfacebook = intent.getStringExtra("facebook");

        ArticleDetailFragment ArticleDetailFragment = new ArticleDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("coverimg", coverimg);
        bundle.putString("title", title);
        bundle.putString("author", author);
        bundle.putString("authorimg", authorimg);
        bundle.putString("authordesc", authordesc);
        bundle.putString("text1", text1);
        bundle.putString("text2", text2);
        bundle.putString("facebook", sfacebook);
        ArticleDetailFragment.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.framelayout1, ArticleDetailFragment)
                .commit();

    }
    private void RescuerRequest(){
        //Get data from Article list fragment
        Intent intent = getIntent();
        String image = intent.getStringExtra("image");
        String name = intent.getStringExtra("name");
        String poster = intent.getStringExtra("poster");
        String detail = intent.getStringExtra("detail");
        String regUrl = intent.getStringExtra("regUrl");
        String fbpg = intent.getStringExtra("fbpg");
        String fbgrp = intent.getStringExtra("fbgrp");

        RescuerRequestFragment RescuerRequestFragment = new RescuerRequestFragment();
        Bundle bundle = new Bundle();
        bundle.putString("image", image);
        bundle.putString("name", name);
        bundle.putString("poster", poster);
        bundle.putString("detail", detail);
        bundle.putString("regUrl", regUrl);
        bundle.putString("fbpg", fbpg);
        bundle.putString("fbgrp", fbgrp);

        RescuerRequestFragment.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.framelayout1, RescuerRequestFragment)
                .commit();

    }

}