package com.binarybardbd.snakesofbangladesh.snakefragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.adapter.TabLayoutAdapter;
import com.binarybardbd.snakesofbangladesh.models.TabModel;
import com.google.android.material.tabs.TabLayout;

import java.util.Arrays;
import java.util.List;

public class SnakeListActivity extends AppCompatActivity {

    TabLayout tablayout;
    ViewPager2 viewpager;
    TextView tooltitel;
    ImageView backbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_snake_list);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tablayout = findViewById(R.id.tablayout);
        viewpager = findViewById(R.id.viewpager);
        backbtn = findViewById(R.id.backbtn);
        tooltitel = findViewById(R.id.tooltitel);

        //---------- Marquee Text for ToolBar -----------
        tooltitel.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        tooltitel.setMarqueeRepeatLimit(-1);
        tooltitel.setSelected(true);
        //---------- Marquee Text for ToolBar ENDS -----------

        backbtn.setOnClickListener(v ->{
            finish();
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        int tabPosition = getIntent().getIntExtra("TAB_POSITION", 0);

        loadtablayout();

        viewpager.setCurrentItem(tabPosition);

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
    }

    public void loadtablayout(){

        List<TabModel> tabs = Arrays.asList(
                new TabModel("সকল সাপ", AllSnakeFragment.class),
                new TabModel("নির্বিষ সাপ", NonVenomFragment.class),
                new TabModel("মৃদু বিষধর সাপ", MidVenomFragment.class),
                new TabModel("বিষধর সাপ", VenomousFragment.class),
                new TabModel("সামুদ্রিক সাপ", SeaSnakesFragment.class)
        );

        for (TabModel tab : tabs) {
            tablayout.addTab(tablayout.newTab().setText(tab.getTitel()));
        }

        tablayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewpager.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}

        });

        viewpager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                tablayout.selectTab(tablayout.getTabAt(position));
            }
        });

        TabLayoutAdapter adapter = new TabLayoutAdapter(this, tabs);
        viewpager.setAdapter(adapter);
    }

}