package com.binarybardbd.snakesofbangladesh.homefragments;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.binarybardbd.snakesofbangladesh.R;

public class WebFragment extends Fragment {

    WebView webview;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_web, container, false);

        webview = view.findViewById(R.id.webview);


        webview.getSettings().setJavaScriptEnabled(true);
        webview.getSettings().setDomStorageEnabled(true);
        webview.getSettings().setLoadWithOverviewMode(true);
        webview.getSettings().setUseWideViewPort(true);
        webview.getSettings().setBuiltInZoomControls(false);
        webview.getSettings().setDisplayZoomControls(false);

        // Disable long-press, copy-paste
        webview.setOnLongClickListener(v -> true);
        webview.setLongClickable(false);


        webview.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (url.contains("https://snakesofbd.binarybardbd.com/privacy/")) {
                    return false;
                } else {
                    Toast.makeText(view.getContext(), "External links are disabled in this app.", Toast.LENGTH_SHORT).show();
                    return true;
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url.contains("https://snakesofbd.binarybardbd.com/privacy/")) {
                    return false;
                } else {
                    Toast.makeText(view.getContext(), "External links are disabled in this app.", Toast.LENGTH_SHORT).show();
                    return true;
                }
            }
        });


// Load your privacy policy
        webview.loadUrl("https://snakesofbd.binarybardbd.com/privacy/");


        return view;
    }

}