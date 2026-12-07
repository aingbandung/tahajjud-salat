package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;


public class StepByStepActivity extends BaseActivity {
    private Button btnAudio;
    private Button btnBack;
    private Button btnBookMark;
    private Button btnBookMarkList;
    private Button btnNext;
    private Button btnSearch;
    private Button btnStart;
    private Button btnView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == 1) {
            setContentView(R.layout.step_by_step);
        } else {
            setContentView(R.layout.step_by_step_landscape);
        }
        initLayout();
    }

    public void initLayout() {
        this.btnAudio = (Button) findViewById(R.id.btn_audio);
        this.btnBookMark = (Button) findViewById(R.id.btn_bookmark);
        this.btnBookMarkList = (Button) findViewById(R.id.btn_bookmark_list);
        this.btnSearch = (Button) findViewById(R.id.btn_search);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnNext = (Button) findViewById(R.id.next);
        this.btnStart = (Button) findViewById(R.id.btn_start_now);
        this.btnView = (Button) findViewById(R.id.btn_view_menu);
        this.btnAudio.setOnClickListener(this);
        this.btnBookMark.setOnClickListener(this);
        this.btnBookMarkList.setOnClickListener(this);
        this.btnSearch.setOnClickListener(this);
        this.btnBack.setOnClickListener(this);
        this.btnNext.setOnClickListener(this);
        this.btnStart.setOnClickListener(this);
        this.btnView.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
            case R.id.btn_bookmark_list /* 2131034172 */:
                startActivity(new Intent(this, (Class<?>) BookMarkListActivity.class));
                break;
            case R.id.btn_search /* 2131034174 */:
                startActivity(new Intent(this, (Class<?>) SearchActivity.class));
                break;
            case R.id.btn_start_now /* 2131034200 */:
                Intent intent = new Intent(this, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", 3);
                intent.putExtra("INDEX", 0);
                startActivity(intent);
                break;
            case R.id.btn_view_menu /* 2131034201 */:
                startActivity(new Intent(this, (Class<?>) CategoryStepByStepActivity.class));
                break;
        }
    }
}
