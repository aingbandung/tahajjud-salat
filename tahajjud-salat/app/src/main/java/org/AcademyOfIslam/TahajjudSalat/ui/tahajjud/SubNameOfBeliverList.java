package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.NameOf;
import org.AcademyOfIslam.TahajjudSalat.bean.SubNameOf;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.SubNameOfListAdapter;


public class SubNameOfBeliverList extends BaseActivity {
    private Button btnAdd;
    private Button btnDelete;
    private Button btnDone;
    private LinearLayout btnEdit;
    private int id;
    private ListView listView;
    private List<SubNameOf> subNameOfList;
    private TextView tvHeader;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_name);
        this.id = getIntent().getIntExtra("IDD", 0);
        initLayout();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (this.subNameOfList == null) {
            this.subNameOfList = new ArrayList();
        }
        this.subNameOfList.clear();
        this.subNameOfList = this.databaseUtils.getAllSubNameOfByNameOfId(this.id);
        SubNameOfListAdapter nameOfListAdapter = new SubNameOfListAdapter(this, this.subNameOfList, false, this.btnDone, this.btnEdit);
        this.listView.setAdapter((ListAdapter) nameOfListAdapter);
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.btnAdd = (Button) findViewById(R.id.btn_add);
        this.btnDelete = (Button) findViewById(R.id.btn_delete);
        this.btnAdd.setOnClickListener(this);
        this.btnDelete.setOnClickListener(this);
        this.tvHeader = (TextView) findViewById(R.id.tv_hearder);
        NameOf nameOf = this.databaseUtils.getNameOfById(this.id);
        this.tvHeader.setText(nameOf.getTitle());
        this.btnEdit = (LinearLayout) findViewById(R.id.edit);
        this.btnDone = (Button) findViewById(R.id.btn_done);
        this.btnDone.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_done /* 2131034158 */:
                this.subNameOfList = this.databaseUtils.getAllSubNameOfByNameOfId(this.id);
                SubNameOfListAdapter nameOfListAdapter = new SubNameOfListAdapter(this, this.subNameOfList, false, this.btnDone, this.btnEdit);
                this.listView.setAdapter((ListAdapter) nameOfListAdapter);
                this.btnDone.setVisibility(8);
                this.btnEdit.setVisibility(0);
                break;
            case R.id.btn_delete /* 2131034164 */:
                this.subNameOfList = this.databaseUtils.getAllSubNameOfByNameOfId(this.id);
                SubNameOfListAdapter nameOfListAdapter2 = new SubNameOfListAdapter(this, this.subNameOfList, true, this.btnDone, this.btnEdit);
                this.listView.setAdapter((ListAdapter) nameOfListAdapter2);
                this.btnDone.setVisibility(0);
                this.btnEdit.setVisibility(8);
                break;
            case R.id.btn_add /* 2131034183 */:
                Intent intent = new Intent(this, (Class<?>) AddNameOfBeliver.class);
                intent.putExtra("IDD", this.id);
                startActivity(intent);
                break;
        }
    }
}
