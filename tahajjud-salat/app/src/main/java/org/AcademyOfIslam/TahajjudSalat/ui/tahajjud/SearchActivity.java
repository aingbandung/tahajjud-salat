package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.DetailStepByStepAdapter;


public class SearchActivity extends BaseActivity {
    private Button btnBack;
    private DetailStepByStepAdapter categoryAdapter;
    private List<Details> detailsList;
    private EditText edt;
    private ListView listView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.search);
        initLayout();
        this.edt = (EditText) findViewById(R.id.edt);
        this.edt.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SearchActivity.this.detailsList.clear();
                SearchActivity.this.detailsList.addAll(SearchActivity.this.databaseUtils.searchCategory(s.toString()));
                SearchActivity.this.categoryAdapter.notifyDataSetChanged();
            }
        });
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.detailsList = this.databaseUtils.getAllDetailStepByStep();
        this.detailsList.clear();
        this.categoryAdapter = new DetailStepByStepAdapter(this, this.detailsList, true);
        this.listView.setAdapter((ListAdapter) this.categoryAdapter);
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
