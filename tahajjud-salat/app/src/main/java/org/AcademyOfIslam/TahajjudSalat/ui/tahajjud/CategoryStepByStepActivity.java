package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.DetailStepByStepAdapter;


public class CategoryStepByStepActivity extends BaseActivity {
    private Button btnBack;
    private List<Details> detailList;
    private DetailStepByStepAdapter detailStepByStepAdapter;
    private ListView listView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.category_list);
        initLayout();
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.detailList = this.databaseUtils.getAllDetailStepByStep();
        this.detailStepByStepAdapter = new DetailStepByStepAdapter(this, this.detailList, true);
        this.listView.setAdapter((ListAdapter) this.detailStepByStepAdapter);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
        }
    }
}
