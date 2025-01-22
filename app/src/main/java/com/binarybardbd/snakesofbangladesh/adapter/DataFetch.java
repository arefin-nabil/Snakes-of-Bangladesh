package com.binarybardbd.snakesofbangladesh.adapter;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class DataFetch {
    public static void fetchData(Context context, String url, RecyclerView recyclerView,
                                 LottieAnimationView lottieAnimationView, LinearLayout loadinglottie,
                                 ArrayList<HashMap<String, String>> arrayList, RecyclerView.Adapter<?> adapter) {

        loadinglottie.setVisibility(View.VISIBLE);

        JsonArrayRequest arrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        try {
                            for (int x = 0; x < jsonArray.length(); x++) {
                                loadinglottie.setVisibility(View.GONE);
                                JSONObject jsnarray = jsonArray.getJSONObject(x);

                                Log.d("Sresponse", jsnarray.toString());

                                HashMap<String, String> hashMap = new HashMap<>();
                                hashMap.put("snakebangname", jsnarray.getString("snakebangname"));
                                hashMap.put("snakeengname", jsnarray.getString("snakeengname"));
                                hashMap.put("snakesciname", jsnarray.getString("snakesciname"));
                                hashMap.put("identity", jsnarray.getString("identity"));
                                hashMap.put("detail", jsnarray.getString("detail"));
                                hashMap.put("ending", jsnarray.getString("ending"));
                                hashMap.put("image1", jsnarray.getString("image1"));
                                hashMap.put("image2", jsnarray.getString("image2"));
                                hashMap.put("image3", jsnarray.getString("image3"));

                                arrayList.add(hashMap);
                            }
                            adapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error", error.toString());
                loadinglottie.setVisibility(View.GONE);
                lottieAnimationView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Toast.makeText(context, "Please check your internet connection and try again.", Toast.LENGTH_SHORT).show();
            }
        });
// ,
        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(arrayRequest);
    }
}
