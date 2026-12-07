package org.AcademyOfIslam.TahajjudSalat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import org.AcademyOfIslam.TahajjudSalat.ui.MenuActivity;


public class HomeActivity extends BaseActivity {
    private Button btnEnter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == 1) {
            setContentView(R.layout.main_portrait);
        } else {
            setContentView(R.layout.main_landscape);
        }
        initLayout();
        requestStoragePermission();
    }

    // Added when converting to a Gradle project: Android 6+ needs a runtime request
    // before MP3s can be downloaded to /sdcard/my_downloads/.
    private void requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= 23
                && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        }
    }

    public void initLayout() {
        this.btnEnter = (Button) findViewById(R.id.btn_enter);
        this.btnEnter.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_enter /* 2131034188 */:
                startActivity(new Intent(this, (Class<?>) MenuActivity.class));
                finish();
                break;
        }
    }
}
