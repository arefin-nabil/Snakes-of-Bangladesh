package com.binarybardbd.snakesofbangladesh;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bdtopcoder.smartadmob.AdmobAdUnit;

import org.json.JSONException;
import org.json.JSONObject;

public class MyAdmob {
    public static void checkAdStatus(Context context) {
        // URL of the JSON file
        String url = "https://files.binarybardbd.com/Snakesbd/json/adcontrol.json";

        // Create a request queue
        RequestQueue queue = Volley.newRequestQueue(context);

        // Create a JSON Object request
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Parse JSON data
                            String bannerAd = response.getString("banner_ad");
                            String interstitialAd = response.getString("interstitial_ad");
                            boolean adStatus = response.getBoolean("ad_is_on");

                            // Update Admob ad unit values based on the response
                            AdmobAdUnit.ADMOB_AD_IS_ON = adStatus;
                            AdmobAdUnit.ADMOB_BANNER_AD = bannerAd;
                            AdmobAdUnit.ADMOB_INTERSTITIAL_AD = interstitialAd;
                        } catch (JSONException e) {
                            e.printStackTrace();
                            // Handle JSON parsing error
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle network or server error
                        error.printStackTrace();
                    }
                });

        // Add the request to the queue
        queue.add(jsonObjectRequest);
    }
}
