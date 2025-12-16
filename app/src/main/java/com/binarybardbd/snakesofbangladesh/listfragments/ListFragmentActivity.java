package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.homefragments.WebFragment;

public class ListFragmentActivity extends AppCompatActivity {
    FrameLayout frameLayout;
    ImageView backbtn;
    TextView tooltitel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_search_fragment);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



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

//        String fragmentToLoad4 = getIntent().getStringExtra("load_fragment");
//        if ("MediHospListFragment".equals(fragmentToLoad4)) {
//            fragmentTransaction.replace(R.id.framelayout1, new MediHospListFragment());
//        }
//
//        String fragmentToLoad5 = getIntent().getStringExtra("load_fragment");
//        if ("ZelaHospListFragment".equals(fragmentToLoad5)) {
//            fragmentTransaction.replace(R.id.framelayout1, new ZelaHospListFragment());
//        }

        String fragmentToLoad7 = getIntent().getStringExtra("load_fragment");
        if ("AboutAppFragment".equals(fragmentToLoad7)) {
            //menuFragment theke eikhane dtaa ana hoyse
            fragmentTransaction.replace(R.id.framelayout1, new AboutAppFragment());
        }

        String fragmentToLoad8 = getIntent().getStringExtra("load_fragment");
        if ("EmergencyFragment".equals(fragmentToLoad8)) {
            //home fragment theke data eikhane parse kora hoyeche
            fragmentTransaction.replace(R.id.framelayout1, new EmergencyFragment());
        }

        String fragmentToLoad9 = getIntent().getStringExtra("load_fragment");
        if ("BerescuerFragment".equals(fragmentToLoad9)) {
            //home er rescuer fragment theke data eikhane parse kora hoyeche
            fragmentTransaction.replace(R.id.framelayout1, new BeRescuerFragment());
        }


        String fragmentToLoad10 = getIntent().getStringExtra("load_fragment");
        if ("PhotoViewFragment".equals(fragmentToLoad10)) {

            //Poster fragment theke data eikhan parse kora hoyeche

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


        String fragmentToLoad11 = getIntent().getStringExtra("load_fragment");
        if ("PhotoView".equals(fragmentToLoad11)) {

            //snake detail fragment theke data eikhane parse kora hoyeche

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

        String fragmentToLoad12 = getIntent().getStringExtra("load_fragment");
        if ("HospFragment".equals(fragmentToLoad12)) {
            //home fragment theke data aeikhane ashche
            fragmentTransaction.replace(R.id.framelayout1, new HospFragment());
        }

        String fragmentToLoad13 = getIntent().getStringExtra("load_fragment");
        if ("WebFragment".equals(fragmentToLoad13)) {
            //home fragment theke data aeikhane ashche
            fragmentTransaction.replace(R.id.framelayout1, new WebFragment());
        }



    }


}