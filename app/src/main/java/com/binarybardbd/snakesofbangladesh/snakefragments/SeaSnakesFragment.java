package com.binarybardbd.snakesofbangladesh.snakefragments;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.binarybardbd.snakesofbangladesh.R;
//import com.binarybardbd.snakesofbangladesh.adapter.DataFetch;
import com.binarybardbd.snakesofbangladesh.adapter.SnakeAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

public class SeaSnakesFragment extends Fragment {

    LinearLayout loadinglottie;
    RecyclerView recyclerView;
    LottieAnimationView lottieAnimationView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    SnakeAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sea_snakes, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        loadinglottie = view.findViewById(R.id.loadinglottie);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new SnakeAdapter(getContext(), arrayList, Color.parseColor("#a9b2fe"));
        recyclerView.setAdapter(adapter);

        loadinglottie.setVisibility(View.VISIBLE);

        loadDataFromAssets();

        return view;
    }

    private void loadDataFromAssets() {
        try {
            String jsonString = loadJSONFromAsset("json/seasnakes.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);

                    String snakebangname = jsnarray.getString("snakebangname");
                    String snakeengname = jsnarray.getString("snakeengname");
                    String snakesciname = jsnarray.getString("snakesciname");
                    String identity = jsnarray.getString("identity");
                    String detail = jsnarray.getString("detail");
                    String ending = jsnarray.getString("ending");
                    String image1 = jsnarray.getString("image1");
                    String image2 = jsnarray.getString("image2");
                    String image3 = jsnarray.getString("image3");

                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("snakebangname", snakebangname);
                    hashMap.put("snakeengname", snakeengname);
                    hashMap.put("snakesciname", snakesciname);
                    hashMap.put("identity", identity);
                    hashMap.put("detail", detail);
                    hashMap.put("ending", ending);
                    hashMap.put("image1", image1);
                    hashMap.put("image2", image2);
                    hashMap.put("image3", image3);

                    arrayList.add(hashMap);
                }

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        loadinglottie.setVisibility(View.GONE);
                        adapter.notifyDataSetChanged();
                        recyclerView.setVisibility(View.VISIBLE);
                    });
                }
            }

        } catch (JSONException e) {
            Log.e("JSON Error", "Error parsing nonvenom.json", e);
            handleError();
        }
    }

    private String loadJSONFromAsset(String fileName) {
        String json = null;
        try {
            InputStream is = getContext().getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            Log.e("Asset Error", "Error reading " + fileName, ex);
            handleError();
            return null;
        }
        return json;
    }

    private void handleError() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> {
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error loading data", Toast.LENGTH_SHORT).show();
            });
        }
    }

}