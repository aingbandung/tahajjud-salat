package org.AcademyOfIslam.TahajjudSalat.ui;

import android.os.Bundle;
import android.webkit.WebView;
import android.widget.TextView;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;


public class HowToUserThisAppActivity extends BaseActivity {
    private WebView mWebView;
    private TextView tvHearder;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.about_this_app);
        this.tvHearder = (TextView) findViewById(R.id.tv_hearder);
        this.tvHearder.setText("How To Use This App");
        this.mWebView = (WebView) findViewById(R.id.webview);
        this.mWebView.getSettings().setJavaScriptEnabled(true);
        this.mWebView.loadUrl("file:///android_asset/how_to_use_this_app.html");
        this.mWebView.setBackgroundColor(0);
    }
}
