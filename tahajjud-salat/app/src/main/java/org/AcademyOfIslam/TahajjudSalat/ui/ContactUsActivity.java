package org.AcademyOfIslam.TahajjudSalat.ui;

import android.os.Bundle;
import android.webkit.WebView;
import android.widget.TextView;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;


public class ContactUsActivity extends BaseActivity {
    private WebView mWebView;
    private TextView tvHearder;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.about_this_app);
        this.tvHearder = (TextView) findViewById(R.id.tv_hearder);
        this.tvHearder.setText("Contact Us");
        this.mWebView = (WebView) findViewById(R.id.webview);
        this.mWebView.getSettings().setJavaScriptEnabled(true);
        this.mWebView.loadUrl("file:///android_asset/contact_us.html");
        this.mWebView.setBackgroundColor(0);
    }
}
