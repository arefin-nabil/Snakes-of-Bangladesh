package com.binarybardbd.snakesofbangladesh.snakefragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.adapter.DataFetch;
import com.binarybardbd.snakesofbangladesh.adapter.SnakeAdapter;

import java.util.ArrayList;
import java.util.HashMap;

public class SeaSnakesFragment extends Fragment {

    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    LottieAnimationView lottieAnimationView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sea_snakes, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        loadinglottie = view.findViewById(R.id.loadinglottie);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        SnakeAdapter adapter = new SnakeAdapter(getContext(), arrayList, Color.parseColor("#a9b2fe"));
        recyclerView.setAdapter(adapter);

        loadinglottie.setVisibility(View.VISIBLE);

        String url = "https://files.binarybardbd.com/Snakesbd/json/seasnakes.json";
        DataFetch.fetchData(getContext(), url, recyclerView, lottieAnimationView, loadinglottie, arrayList, adapter);

        return view;
    }

}