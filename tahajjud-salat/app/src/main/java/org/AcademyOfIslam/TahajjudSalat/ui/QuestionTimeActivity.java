package org.AcademyOfIslam.TahajjudSalat.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.ShowContentActivity;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.StepByStepActivity;


public class QuestionTimeActivity extends BaseActivity {
    private Button btn15Munites;
    private Button btnBack;
    private Button btnLess;
    private Button btnMore;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == 1) {
            setContentView(R.layout.question_time_portrait);
        } else {
            setContentView(R.layout.question_time_landscape);
        }
        initLayout();
    }

    public void initLayout() {
        this.btnLess = (Button) findViewById(R.id.btn_less_than);
        this.btnLess.setOnClickListener(this);
        this.btnMore = (Button) findViewById(R.id.btn_more_than);
        this.btnMore.setOnClickListener(this);
        this.btn15Munites = (Button) findViewById(R.id.btn_15_minutes);
        this.btn15Munites.setOnClickListener(this);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Intent intent = new Intent(this, (Class<?>) ShowContentActivity.class);
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
            case R.id.btn_less_than /* 2131034196 */:
                intent.putExtra("DETAIL_ID", 1);
                intent.putExtra("INDEX", 0);
                startActivity(intent);
                break;
            case R.id.btn_15_minutes /* 2131034197 */:
                intent.putExtra("DETAIL_ID", 2);
                intent.putExtra("INDEX", 0);
                startActivity(intent);
                break;
            case R.id.btn_more_than /* 2131034198 */:
                startActivity(new Intent(this, (Class<?>) StepByStepActivity.class));
                break;
        }
    }
}
