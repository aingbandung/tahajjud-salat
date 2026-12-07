package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Category;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.CategoryAdapter;


public class ListCategoryActivity extends BaseActivity {
    private Button btnBack;
    private CategoryAdapter categoryAdapter;
    private List<Category> categoryList;
    private ListView listView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.category_list);
        initLayout();
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.categoryList = this.databaseUtils.getAllRootCategory();
        this.categoryAdapter = new CategoryAdapter(this, this.categoryList);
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
