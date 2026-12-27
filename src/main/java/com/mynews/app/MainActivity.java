package com.mynews.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.*;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    static final String SITE = "https://newsdemo.unaux.com/";
    WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout root = new LinearLayout(this);
        root.setFitsSystemWindows(true);
        web = new WebView(this);
        root.addView(web, new LinearLayout.LayoutParams(-1, -1));
        setContentView(root);
        if (Build.VERSION.SDK_INT >= 35) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v,
                                                    WebResourceRequest r) {
                Uri uri = r.getUrl();
                if (Uri.parse(SITE).getHost().equals(uri.getHost())) {
                    return false;
                }
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                } catch (Exception ignored) { }
                return true;
            }

            @Override
            public void onReceivedError(WebView v, WebResourceRequest r,
                                        WebResourceError e) {
                if (!r.isForMainFrame()) return;
                String html = "<meta name='viewport' content='width=device-width'>"
                        + "<h3>ইন্টারনেট সংযোগ দেখুন</h3>"
                        + "<a href='" + SITE + "'>আবার চেষ্টা করুন</a>";
                v.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
            }
        });

        web.loadUrl(SITE);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
