package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.NameOf;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.NameOfListAdapter;


public class NameOfBeliverList extends BaseActivity {
    private Button btnAdd;
    private Button btnDelete;
    private Button btnDone;
    private LinearLayout btnEdit;
    private ListView listView;
    private List<NameOf> nameOfList;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_name);
        initLayout();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (this.nameOfList == null) {
            this.nameOfList = new ArrayList();
        }
        this.nameOfList.clear();
        this.nameOfList = this.databaseUtils.getAllNameOf();
        NameOfListAdapter nameOfListAdapter = new NameOfListAdapter(this, this.nameOfList, false, this.btnDone, this.btnEdit);
        this.listView.setAdapter((ListAdapter) nameOfListAdapter);
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.btnAdd = (Button) findViewById(R.id.btn_add);
        this.btnDelete = (Button) findViewById(R.id.btn_delete);
        this.btnAdd.setOnClickListener(this);
        this.btnDelete.setOnClickListener(this);
        this.btnEdit = (LinearLayout) findViewById(R.id.edit);
        this.btnDone = (Button) findViewById(R.id.btn_done);
        this.btnDone.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_done /* 2131034158 */:
                this.nameOfList = this.databaseUtils.getAllNameOf();
                NameOfListAdapter nameOfListAdapter = new NameOfListAdapter(this, this.nameOfList, false, this.btnDone, this.btnEdit);
                this.listView.setAdapter((ListAdapter) nameOfListAdapter);
                this.btnDone.setVisibility(8);
                this.btnEdit.setVisibility(0);
                break;
            case R.id.btn_delete /* 2131034164 */:
                this.nameOfList = this.databaseUtils.getAllNameOf();
                NameOfListAdapter nameOfListAdapter2 = new NameOfListAdapter(this, this.nameOfList, true, this.btnDone, this.btnEdit);
                this.listView.setAdapter((ListAdapter) nameOfListAdapter2);
                this.btnDone.setVisibility(0);
                this.btnEdit.setVisibility(8);
                break;
            case R.id.btn_add /* 2131034183 */:
                startActivity(new Intent(this, (Class<?>) AddNameOfBeliver.class));
                break;
        }
    }
}
