package com.binarybardbd.snakesofbangladesh.listfragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.bdtopcoder.smartadmob.AdmobAd;
import com.bdtopcoder.smartadmob.AdmobAdCallBack;
import com.binarybardbd.snakesofbangladesh.MyAdmob;
import com.binarybardbd.snakesofbangladesh.R;
import com.binarybardbd.snakesofbangladesh.allfragments.AllFregmentsActivity;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BeRescuerFragment extends Fragment {
    LinearLayout loadinglottie;
    LottieAnimationView lottieAnimationView;
    RecyclerView recyclerView;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    private long lastAdShownTime = 0; // Initialize to 0 (no ad shown yet)
    private static final long AD_INTERVAL = 300000; // 5 minute in milliseconds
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

        // Initialize RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Initialize the adapter with the populated data
        recyclerView.setAdapter(new MyAdapter(getContext(), arrayList));

        loadinglottie.setVisibility(View.VISIBLE);

        String url = "https://files.binarybardbd.com/Snakesbd/json/berescuer.json";

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        try {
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

                            MyAdapter adapter = new MyAdapter(getContext(), arrayList);
                            recyclerView.setAdapter(adapter);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

                            loadinglottie.setVisibility(View.GONE);

                        } catch (JSONException e) {
                            Log.e("PosterActivity", "JSON Parsing Error", e);
                            loadinglottie.setVisibility(View.GONE);
                            Toast.makeText(getContext(), "Data parsing error. We're working to resolve it.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                        loadinglottie.setVisibility(View.GONE);
                        lottieAnimationView.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                        Toast.makeText(getActivity(), "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();
                    }
                });

        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(arrayRequest);

        return view;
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
        public MyAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.berescueritem, parent, false);
            return new MyAdapter.MyViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull MyAdapter.MyViewHolder holder, int position) {

            String imageUrl = dataList.get(position).get("image");
            String sname = dataList.get(position).get("name");
            String poster = dataList.get(position).get("poster");
            String detail = dataList.get(position).get("detail");
            String regUrl = dataList.get(position).get("regUrl");
            String fbpg = dataList.get(position).get("fbpg");
            String fbgrp = dataList.get(position).get("fbgrp");


            holder.name.setText(sname);

            // Load image with Glide
            Glide.with(context)
                    .load(imageUrl)
                    .fitCenter()
                    .circleCrop()
                    .placeholder(R.drawable.loadingimg)
                    .into(holder.image);

            holder.seemorebtn.setOnClickListener(v -> {
                long currentTime = System.currentTimeMillis();

                // Check if 1 minute has passed since the last ad was shown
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

            // Animation
            holder.itemView.startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
        }

        @Override
        public int getItemCount() {
            return dataList.size();
        }
    }

}