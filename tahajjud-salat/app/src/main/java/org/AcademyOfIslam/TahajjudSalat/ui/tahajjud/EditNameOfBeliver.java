package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.SubNameOf;


public class EditNameOfBeliver extends BaseActivity {
    private Button btnSave;
    private SubNameOf subNameOf;
    private int subNameOfId;
    private EditText title;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_name);
        this.subNameOfId = getIntent().getIntExtra("SubID", 0);
        this.subNameOf = this.databaseUtils.getSubNameOfById(this.subNameOfId);
        initLayout();
    }

    public void initLayout() {
        this.btnSave = (Button) findViewById(R.id.btn_save);
        this.btnSave.setOnClickListener(this);
        this.title = (EditText) findViewById(R.id.title);
        this.title.setText(this.subNameOf.getTitle());
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_save /* 2131034115 */:
                if (!this.title.getText().toString().equalsIgnoreCase("")) {
                    this.subNameOf.setTitle(this.title.getText().toString());
                    this.databaseUtils.updateSubNameOf(this.subNameOf);
                    finish();
                }
                break;
        }
    }
}
