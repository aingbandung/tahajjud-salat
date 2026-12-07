package org.AcademyOfIslam.TahajjudSalat.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.AboutTahajjudActivity;


public class MenuActivity extends BaseActivity {
    private Button btnAboutAli;
    private Button btnAboutTahajjud;
    private Button btnAboutThisApp;
    private Button btnContactUs;
    private Button btnDownload;
    private Button btnHowToUseApp;
    private Button btnTahajjudSalat;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == 1) {
            setContentView(R.layout.menu_portrait);
        } else {
            setContentView(R.layout.menu_landscape);
        }
        initLayout();
    }

    public void initLayout() {
        this.btnTahajjudSalat = (Button) findViewById(R.id.btn_tahajjud_salat);
        this.btnAboutThisApp = (Button) findViewById(R.id.btn_about_this_app);
        this.btnHowToUseApp = (Button) findViewById(R.id.btn_how_to_use_app);
        this.btnAboutAli = (Button) findViewById(R.id.btn_about_ali);
        this.btnContactUs = (Button) findViewById(R.id.btn_contact_us);
        this.btnDownload = (Button) findViewById(R.id.btn_download);
        this.btnAboutTahajjud = (Button) findViewById(R.id.btn_about_tahajjud);
        this.btnTahajjudSalat.setOnClickListener(this);
        this.btnAboutThisApp.setOnClickListener(this);
        this.btnHowToUseApp.setOnClickListener(this);
        this.btnAboutAli.setOnClickListener(this);
        this.btnContactUs.setOnClickListener(this);
        this.btnDownload.setOnClickListener(this);
        this.btnAboutTahajjud.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_tahajjud_salat /* 2131034189 */:
                startActivity(new Intent(this, (Class<?>) QuestionTimeActivity.class));
                break;
            case R.id.btn_about_this_app /* 2131034190 */:
                startActivity(new Intent(this, (Class<?>) AboutThisAppActivity.class));
                break;
            case R.id.btn_about_tahajjud /* 2131034191 */:
                startActivity(new Intent(this, (Class<?>) AboutTahajjudActivity.class));
                break;
            case R.id.btn_how_to_use_app /* 2131034192 */:
                startActivity(new Intent(this, (Class<?>) HowToUserThisAppActivity.class));
                break;
            case R.id.btn_about_ali /* 2131034193 */:
                startActivity(new Intent(this, (Class<?>) AboutALIActivity.class));
                break;
            case R.id.btn_contact_us /* 2131034194 */:
                startActivity(new Intent(this, (Class<?>) ContactUsActivity.class));
                break;
            case R.id.btn_download /* 2131034195 */:
                startActivity(new Intent(this, (Class<?>) DownloadActivity.class));
                break;
        }
    }
}
