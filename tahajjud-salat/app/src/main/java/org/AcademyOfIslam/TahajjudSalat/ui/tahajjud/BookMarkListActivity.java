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
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.BookMarkAdapter;


public class BookMarkListActivity extends BaseActivity {
    private Button btnBack;
    private Button btnDelete;
    private Button btnDone;
    private Button btnEdit;
    private List<Details> categoryList;
    private ListView listView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bookmark);
        this.categoryList = this.databaseUtils.getAllBookMark();
        initLayout();
    }

    public void initLayout() {
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnBack.setOnClickListener(this);
        this.btnDone = (Button) findViewById(R.id.btn_done);
        this.btnEdit = (Button) findViewById(R.id.btn_edit);
        this.btnEdit.setOnClickListener(this);
        this.btnDone.setOnClickListener(this);
        this.listView = (ListView) findViewById(R.id.listview);
        this.listView.setAdapter((ListAdapter) new BookMarkAdapter(this, this.categoryList, false, this.btnDone, this.btnEdit));
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
            case R.id.btn_edit /* 2131034157 */:
                this.categoryList = this.databaseUtils.getAllBookMark();
                this.listView.setAdapter((ListAdapter) new BookMarkAdapter(this, this.categoryList, true, this.btnDone, this.btnEdit));
                this.btnDone.setVisibility(0);
                this.btnEdit.setVisibility(8);
                break;
            case R.id.btn_done /* 2131034158 */:
                this.categoryList = this.databaseUtils.getAllBookMark();
                this.listView.setAdapter((ListAdapter) new BookMarkAdapter(this, this.categoryList, false, this.btnDone, this.btnEdit));
                this.btnDone.setVisibility(8);
                this.btnEdit.setVisibility(0);
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.categoryList.clear();
        this.categoryList.addAll(this.databaseUtils.getAllBookMark());
        if (this.categoryList == null || this.categoryList.size() == 0) {
            this.btnDone.setVisibility(8);
            this.btnEdit.setVisibility(8);
        } else {
            this.btnDone.setVisibility(8);
            this.btnEdit.setVisibility(0);
        }
        this.listView.setAdapter((ListAdapter) new BookMarkAdapter(this, this.categoryList, false, this.btnDone, this.btnEdit));
    }
}
