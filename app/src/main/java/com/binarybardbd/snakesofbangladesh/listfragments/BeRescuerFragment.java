package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
// ❌ REMOVE - Volley imports
// import com.android.volley.Request;
// import com.android.volley.RequestQueue;
// import com.android.volley.Response;
// import com.android.volley.VolleyError;
// import com.android.volley.toolbox.JsonArrayRequest;
// import com.android.volley.toolbox.Volley;
import com.bdtopcoder.smartadmob.AdmobAd;
import com.bdtopcoder.smartadmob.AdmobAdCallBack;
import com.binarybardbd.snakesofbangladesh.MyAdmob;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// ✅ ADD - File reading imports
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BeRescuerFragment extends Fragment {
    LinearLayout loadinglottie;
    LottieAnimationView lottieAnimationView;
    RecyclerView recyclerView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    private long lastAdShownTime = 0;
    private static final long AD_INTERVAL = 300000;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_be_rescuer, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        loadinglottie = view.findViewById(R.id.loadinglottie);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);

        MyAdmob.checkAdStatus(getContext());

        AdmobAd admobAd = new AdmobAd(getActivity());
        admobAd.loadAdmobInterstitialAd();

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new MyAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);

        // ❌ REMOVE - Old URL loading code
        /*
        String url = "https://files.binarybardbd.com/Snakesbd/json/berescuer.json";

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        // ... old code
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // ... old code
                    }
                });

        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(arrayRequest);
        */

        // ✅ ADD - Load from assets
        loadRescuerDataFromAssets();

        return view;
    }

    // ✅ ADD - Method to load rescuer data
    private void loadRescuerDataFromAssets() {
        try {
            String jsonString = loadJSONFromAsset("json/berescuer.json");

            if (jsonString != null) {
                JSONArray jsonArray = new JSONArray(jsonString);

                for (int x = 0; x < jsonArray.length(); x++) {
                    JSONObject jsnarray = jsonArray.getJSONObject(x);

                    String image = jsnarray.getString("image");
                    String name = jsnarray.getString("name");
                    String poster = jsnarray.getString("poster");
                    String detail = jsnarray.getString("detail");
                    String regUrl = jsnarray.getString("regUrl");
                    String fbpg = jsnarray.getString("fbpg");
                    String fbgrp = jsnarray.getString("fbgrp");

                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("image", image);
                    hashMap.put("name", name);
                    hashMap.put("poster", poster);
                    hashMap.put("detail", detail);
                    hashMap.put("regUrl", regUrl);
                    hashMap.put("fbpg", fbpg);
                    hashMap.put("fbgrp", fbgrp);

                    arrayList.add(hashMap);
                }

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        MyAdapter adapter = new MyAdapter(getContext(), arrayList);
                        recyclerView.setAdapter(adapter);
                        loadinglottie.setVisibility(View.GONE);
                    });
                }
            }

        } catch (JSONException e) {
            Log.e("BeRescuerFragment", "JSON Parsing Error", e);
            handleError();
        }
    }

    // ✅ ADD - Helper to read JSON from assets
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
            return null;
        }
        return json;
    }

    // ✅ ADD - Error handler
    private void handleError() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> {
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Error loading rescuer data", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
        private final Context context;
        private final List<HashMap<String, String>> dataList;

        public MyAdapter(Context context, List<HashMap<String, String>> dataList) {
            this.context = context;
            this.dataList = dataList;
        }

        public class MyViewHolder extends RecyclerView.ViewHolder {
            ImageView image;
            TextView name;
            AppCompatButton seemorebtn;

            public MyViewHolder(@NonNull View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.image);
                name = itemView.findViewById(R.id.name);
                seemorebtn = itemView.findViewById(R.id.seemorebtn);
            }
        }

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.berescueritem, parent, false);
            return new MyViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

            String imageUrl = dataList.get(position).get("image");
            String sname = dataList.get(position).get("name");
            String poster = dataList.get(position).get("poster");
            String detail = dataList.get(position).get("detail");
            String regUrl = dataList.get(position).get("regUrl");
            String fbpg = dataList.get(position).get("fbpg");
            String fbgrp = dataList.get(position).get("fbgrp");

            holder.name.setText(sname);

            Glide.with(context)
                    .load(imageUrl)
                    .fitCenter()
                    .circleCrop()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.image);

            holder.seemorebtn.setOnClickListener(v -> {
                long currentTime = System.currentTimeMillis();

                if (currentTime - lastAdShownTime >= AD_INTERVAL) {
                    new AdmobAd(getActivity(), new AdmobAdCallBack() {
                        @Override
                        public void onAdDismissed() {

                            lastAdShownTime = System.currentTimeMillis();

                            Intent intent = new Intent(context, AllFregmentsActivity.class);
                            intent.putExtra("load_fragment", "RescuerRequestFragment");
                            intent.putExtra("image", imageUrl);
                            intent.putExtra("name", sname);
                            intent.putExtra("poster", poster);
                            intent.putExtra("detail", detail);
                            intent.putExtra("regUrl", regUrl);
                            intent.putExtra("fbpg", fbpg);
                            intent.putExtra("fbgrp", fbgrp);

                            context.startActivity(intent);
                            requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                    }).showAdmobInterstitial(true);
                }else {
                    Intent intent = new Intent(context, AllFregmentsActivity.class);
                    intent.putExtra("load_fragment", "RescuerRequestFragment");
                    intent.putExtra("image", imageUrl);
                    intent.putExtra("name", sname);
                    intent.putExtra("poster", poster);
                    intent.putExtra("detail", detail);
                    intent.putExtra("regUrl", regUrl);
                    intent.putExtra("fbpg", fbpg);
                    intent.putExtra("fbgrp", fbgrp);

                    context.startActivity(intent);
                    requireActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }

            });

            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return dataList.size();
        }
    }
}