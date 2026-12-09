package com.macrotracker.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String TARGET_URL = "https://1642293266.github.io/my-macro-tracker/";
    private static final String ALLOWED_HOST = "1642293266.github.io";

    private WebView webView;
    private ProgressBar progressBar;
    private long lastBackPressTime = 0L;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.setStatusBarColor(Color.parseColor("#0F172A"));
        window.setNavigationBarColor(Color.parseColor("#0F172A"));

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.parseColor("#0F172A"));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.parseColor("#0F172A"));
        FrameLayout.LayoutParams webParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        );
        root.addView(webView, webParams);

        progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        FrameLayout.LayoutParams barParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                8,
                Gravity.TOP
        );
        root.addView(progressBar, barParams);

        setContentView(root);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress < 100) {
                    progressBar.setVisibility(View.VISIBLE);
                    progressBar.setProgress(newProgress);
                } else {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if (uri != null && ALLOWED_HOST.equalsIgnoreCase(uri.getHost())) {
                    return false;
                }
                if (uri != null) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                        startActivity(intent);
                        return true;
                    } catch (Exception ignored) {
                    }
                }
                return false;
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request != null && request.isForMainFrame()) {
                    String retryHtml = "<!doctype html><html lang='zh-CN'><head><meta charset='utf-8'/>"
                            + "<meta name='viewport' content='width=device-width,initial-scale=1'/>"
                            + "<style>body{margin:0;background:#0f172a;color:#e2e8f0;font-family:sans-serif;"
                            + "display:flex;align-items:center;justify-content:center;height:100vh;text-align:center;padding:24px;}"
                            + ".card{background:#1e293b;border-radius:16px;padding:28px 22px;max-width:320px;box-shadow:0 10px 30px rgba(0,0,0,.35);}"
                            + "h2{margin:0 0 10px;font-size:18px;color:#f8fafc;}p{margin:0 0 20px;font-size:13px;color:#94a3b8;line-height:1.6;}"
                            + "button{background:#10b981;color:#fff;border:none;border-radius:10px;padding:12px 26px;font-size:15px;font-weight:700;}</style></head>"
                            + "<body><div class='card'><h2>页面加载超时</h2>"
                            + "<p>当前网络访问 GitHub Pages 较慢，请检查网络后重试。</p>"
+ "<a href='" + TARGET_URL + "' style='display:inline-block;background:#10b981;color:#fff;text-decoration:none;border-radius:10px;padding:12px 26px;font-size:15px;font-weight:700;'>点击重试</a>"
                            + "</div></body></html>";
                    view.loadDataWithBaseURL(null, retryHtml, "text/html", "UTF-8", null);
                }
            }
        });

        webView.loadUrl(TARGET_URL);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastBackPressTime < 2000) {
            super.onBackPressed();
        } else {
            lastBackPressTime = now;
            Toast.makeText(this, "再按一次退出宏观看板", Toast.LENGTH_SHORT).show();
        }
    }
}
