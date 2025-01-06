package com.binarybardbd.snakesofbangladesh.listfragments;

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

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AboutAppFragment;

public class SearchFragmentActivity extends AppCompatActivity {
    FrameLayout frameLayout;
    ImageView backbtn;
    TextView tooltitel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_fragment);

        frameLayout = findViewById(R.id.framelayout1);
        backbtn = findViewById(R.id.backbtn);
        tooltitel = findViewById(R.id.tooltitel);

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
        if ("RescuerListFragment".equals(fragmentToLoad1)) {
            fragmentTransaction.replace(R.id.framelayout1, new RescuerListFragment());
        }

        String fragmentToLoad2 = getIntent().getStringExtra("load_fragment");
        if ("QnaListFragment".equals(fragmentToLoad2)) {
            fragmentTransaction.replace(R.id.framelayout1, new QnaListFragment());
        }

        String fragmentToLoad3 = getIntent().getStringExtra("load_fragment");
        if ("ArticleListFragment".equals(fragmentToLoad3)) {
            fragmentTransaction.replace(R.id.framelayout1, new ArticleListFragment());
        }

        String fragmentToLoad4 = getIntent().getStringExtra("load_fragment");
        if ("MediHospListFragment".equals(fragmentToLoad4)) {
            fragmentTransaction.replace(R.id.framelayout1, new MediHospListFragment());
        }

        String fragmentToLoad5 = getIntent().getStringExtra("load_fragment");
        if ("ZelaHospListFragment".equals(fragmentToLoad5)) {
            fragmentTransaction.replace(R.id.framelayout1, new ZelaHospListFragment());
        }

        String fragmentToLoad6 = getIntent().getStringExtra("load_fragment");
        if ("MenuFragment".equals(fragmentToLoad6)) {
            fragmentTransaction.replace(R.id.framelayout1, new MenuFragment());
        }

        String fragmentToLoad7 = getIntent().getStringExtra("load_fragment");
        if ("AboutAppFragment".equals(fragmentToLoad7)) {
            fragmentTransaction.replace(R.id.framelayout1, new AboutAppFragment());
        }

    }


}