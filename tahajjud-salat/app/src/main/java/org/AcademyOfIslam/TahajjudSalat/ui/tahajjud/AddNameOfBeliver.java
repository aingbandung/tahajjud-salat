package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.NameOf;
import org.AcademyOfIslam.TahajjudSalat.bean.SubNameOf;


public class AddNameOfBeliver extends BaseActivity {
    private Button btnSave;
    private EditText name1;
    private EditText name10;
    private EditText name11;
    private EditText name12;
    private EditText name13;
    private EditText name14;
    private EditText name15;
    private EditText name16;
    private EditText name17;
    private EditText name18;
    private EditText name19;
    private EditText name2;
    private EditText name20;
    private EditText name21;
    private EditText name22;
    private EditText name23;
    private EditText name24;
    private EditText name25;
    private EditText name26;
    private EditText name27;
    private EditText name28;
    private EditText name29;
    private EditText name3;
    private EditText name30;
    private EditText name31;
    private EditText name32;
    private EditText name33;
    private EditText name34;
    private EditText name35;
    private EditText name36;
    private EditText name37;
    private EditText name38;
    private EditText name39;
    private EditText name4;
    private EditText name40;
    private EditText name5;
    private EditText name6;
    private EditText name7;
    private EditText name8;
    private EditText name9;
    private int nameofId;
    private EditText title;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_name);
        this.nameofId = getIntent().getIntExtra("IDD", 0);
        initLayout();
    }

    public void initLayout() {
        this.btnSave = (Button) findViewById(R.id.btn_save);
        this.btnSave.setOnClickListener(this);
        this.title = (EditText) findViewById(R.id.title);
        this.name1 = (EditText) findViewById(R.id.name1);
        this.name2 = (EditText) findViewById(R.id.name2);
        this.name3 = (EditText) findViewById(R.id.name3);
        this.name4 = (EditText) findViewById(R.id.name4);
        this.name5 = (EditText) findViewById(R.id.name5);
        this.name6 = (EditText) findViewById(R.id.name6);
        this.name7 = (EditText) findViewById(R.id.name7);
        this.name8 = (EditText) findViewById(R.id.name8);
        this.name9 = (EditText) findViewById(R.id.name9);
        this.name10 = (EditText) findViewById(R.id.name10);
        this.name11 = (EditText) findViewById(R.id.name11);
        this.name12 = (EditText) findViewById(R.id.name12);
        this.name13 = (EditText) findViewById(R.id.name13);
        this.name14 = (EditText) findViewById(R.id.name14);
        this.name15 = (EditText) findViewById(R.id.name15);
        this.name16 = (EditText) findViewById(R.id.name16);
        this.name17 = (EditText) findViewById(R.id.name17);
        this.name18 = (EditText) findViewById(R.id.name18);
        this.name19 = (EditText) findViewById(R.id.name19);
        this.name20 = (EditText) findViewById(R.id.name20);
        this.name21 = (EditText) findViewById(R.id.name21);
        this.name22 = (EditText) findViewById(R.id.name22);
        this.name23 = (EditText) findViewById(R.id.name23);
        this.name24 = (EditText) findViewById(R.id.name24);
        this.name25 = (EditText) findViewById(R.id.name25);
        this.name26 = (EditText) findViewById(R.id.name26);
        this.name27 = (EditText) findViewById(R.id.name27);
        this.name28 = (EditText) findViewById(R.id.name28);
        this.name29 = (EditText) findViewById(R.id.name29);
        this.name30 = (EditText) findViewById(R.id.name30);
        this.name31 = (EditText) findViewById(R.id.name31);
        this.name32 = (EditText) findViewById(R.id.name32);
        this.name33 = (EditText) findViewById(R.id.name33);
        this.name34 = (EditText) findViewById(R.id.name34);
        this.name35 = (EditText) findViewById(R.id.name35);
        this.name36 = (EditText) findViewById(R.id.name36);
        this.name37 = (EditText) findViewById(R.id.name37);
        this.name38 = (EditText) findViewById(R.id.name38);
        this.name39 = (EditText) findViewById(R.id.name39);
        this.name40 = (EditText) findViewById(R.id.name40);
        if (this.nameofId > 0) {
            NameOf nameof = this.databaseUtils.getNameOfById(this.nameofId);
            this.title.setText(nameof.getTitle());
            this.title.setEnabled(false);
        }
    }

    @Override
    public void onClick(View v) {
        int id;
        switch (v.getId()) {
            case R.id.btn_save /* 2131034115 */:
                if (!this.title.getText().toString().equalsIgnoreCase("")) {
                    NameOf nameOf = new NameOf();
                    nameOf.setTitle(this.title.getText().toString());
                    if (this.nameofId > 0) {
                        id = this.nameofId;
                    } else {
                        id = this.databaseUtils.addNameOf(nameOf);
                    }
                    if (!this.name1.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf = new SubNameOf();
                        subNameOf.setNameOfId(id);
                        subNameOf.setTitle(this.name1.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf);
                    }
                    if (!this.name2.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf2 = new SubNameOf();
                        subNameOf2.setNameOfId(id);
                        subNameOf2.setTitle(this.name2.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf2);
                    }
                    if (!this.name3.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf3 = new SubNameOf();
                        subNameOf3.setNameOfId(id);
                        subNameOf3.setTitle(this.name3.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf3);
                    }
                    if (!this.name4.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf4 = new SubNameOf();
                        subNameOf4.setNameOfId(id);
                        subNameOf4.setTitle(this.name4.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf4);
                    }
                    if (!this.name5.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf5 = new SubNameOf();
                        subNameOf5.setNameOfId(id);
                        subNameOf5.setTitle(this.name5.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf5);
                    }
                    if (!this.name6.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf6 = new SubNameOf();
                        subNameOf6.setNameOfId(id);
                        subNameOf6.setTitle(this.name6.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf6);
                    }
                    if (!this.name7.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf7 = new SubNameOf();
                        subNameOf7.setNameOfId(id);
                        subNameOf7.setTitle(this.name7.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf7);
                    }
                    if (!this.name8.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf8 = new SubNameOf();
                        subNameOf8.setNameOfId(id);
                        subNameOf8.setTitle(this.name8.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf8);
                    }
                    if (!this.name9.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf9 = new SubNameOf();
                        subNameOf9.setNameOfId(id);
                        subNameOf9.setTitle(this.name9.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf9);
                    }
                    if (!this.name10.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf10 = new SubNameOf();
                        subNameOf10.setNameOfId(id);
                        subNameOf10.setTitle(this.name10.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf10);
                    }
                    if (!this.name11.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf11 = new SubNameOf();
                        subNameOf11.setNameOfId(id);
                        subNameOf11.setTitle(this.name11.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf11);
                    }
                    if (!this.name12.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf12 = new SubNameOf();
                        subNameOf12.setNameOfId(id);
                        subNameOf12.setTitle(this.name12.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf12);
                    }
                    if (!this.name13.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf13 = new SubNameOf();
                        subNameOf13.setNameOfId(id);
                        subNameOf13.setTitle(this.name13.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf13);
                    }
                    if (!this.name14.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf14 = new SubNameOf();
                        subNameOf14.setNameOfId(id);
                        subNameOf14.setTitle(this.name14.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf14);
                    }
                    if (!this.name15.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf15 = new SubNameOf();
                        subNameOf15.setNameOfId(id);
                        subNameOf15.setTitle(this.name15.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf15);
                    }
                    if (!this.name16.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf16 = new SubNameOf();
                        subNameOf16.setNameOfId(id);
                        subNameOf16.setTitle(this.name16.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf16);
                    }
                    if (!this.name17.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf17 = new SubNameOf();
                        subNameOf17.setNameOfId(id);
                        subNameOf17.setTitle(this.name17.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf17);
                    }
                    if (!this.name18.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf18 = new SubNameOf();
                        subNameOf18.setNameOfId(id);
                        subNameOf18.setTitle(this.name18.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf18);
                    }
                    if (!this.name19.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf19 = new SubNameOf();
                        subNameOf19.setNameOfId(id);
                        subNameOf19.setTitle(this.name19.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf19);
                    }
                    if (!this.name20.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf20 = new SubNameOf();
                        subNameOf20.setNameOfId(id);
                        subNameOf20.setTitle(this.name20.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf20);
                    }
                    if (!this.name21.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf21 = new SubNameOf();
                        subNameOf21.setNameOfId(id);
                        subNameOf21.setTitle(this.name21.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf21);
                    }
                    if (!this.name22.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf22 = new SubNameOf();
                        subNameOf22.setNameOfId(id);
                        subNameOf22.setTitle(this.name22.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf22);
                    }
                    if (!this.name23.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf23 = new SubNameOf();
                        subNameOf23.setNameOfId(id);
                        subNameOf23.setTitle(this.name23.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf23);
                    }
                    if (!this.name24.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf24 = new SubNameOf();
                        subNameOf24.setNameOfId(id);
                        subNameOf24.setTitle(this.name24.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf24);
                    }
                    if (!this.name25.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf25 = new SubNameOf();
                        subNameOf25.setNameOfId(id);
                        subNameOf25.setTitle(this.name25.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf25);
                    }
                    if (!this.name26.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf26 = new SubNameOf();
                        subNameOf26.setNameOfId(id);
                        subNameOf26.setTitle(this.name26.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf26);
                    }
                    if (!this.name27.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf27 = new SubNameOf();
                        subNameOf27.setNameOfId(id);
                        subNameOf27.setTitle(this.name27.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf27);
                    }
                    if (!this.name28.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf28 = new SubNameOf();
                        subNameOf28.setNameOfId(id);
                        subNameOf28.setTitle(this.name28.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf28);
                    }
                    if (!this.name29.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf29 = new SubNameOf();
                        subNameOf29.setNameOfId(id);
                        subNameOf29.setTitle(this.name29.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf29);
                    }
                    if (!this.name30.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf30 = new SubNameOf();
                        subNameOf30.setNameOfId(id);
                        subNameOf30.setTitle(this.name30.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf30);
                    }
                    if (!this.name31.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf31 = new SubNameOf();
                        subNameOf31.setNameOfId(id);
                        subNameOf31.setTitle(this.name31.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf31);
                    }
                    if (!this.name32.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf32 = new SubNameOf();
                        subNameOf32.setNameOfId(id);
                        subNameOf32.setTitle(this.name32.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf32);
                    }
                    if (!this.name33.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf33 = new SubNameOf();
                        subNameOf33.setNameOfId(id);
                        subNameOf33.setTitle(this.name33.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf33);
                    }
                    if (!this.name34.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf34 = new SubNameOf();
                        subNameOf34.setNameOfId(id);
                        subNameOf34.setTitle(this.name34.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf34);
                    }
                    if (!this.name35.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf35 = new SubNameOf();
                        subNameOf35.setNameOfId(id);
                        subNameOf35.setTitle(this.name35.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf35);
                    }
                    if (!this.name36.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf36 = new SubNameOf();
                        subNameOf36.setNameOfId(id);
                        subNameOf36.setTitle(this.name36.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf36);
                    }
                    if (!this.name37.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf37 = new SubNameOf();
                        subNameOf37.setNameOfId(id);
                        subNameOf37.setTitle(this.name37.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf37);
                    }
                    if (!this.name38.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf38 = new SubNameOf();
                        subNameOf38.setNameOfId(id);
                        subNameOf38.setTitle(this.name38.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf38);
                    }
                    if (!this.name39.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf39 = new SubNameOf();
                        subNameOf39.setNameOfId(id);
                        subNameOf39.setTitle(this.name39.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf39);
                    }
                    if (!this.name40.getText().toString().equalsIgnoreCase("")) {
                        SubNameOf subNameOf40 = new SubNameOf();
                        subNameOf40.setNameOfId(id);
                        subNameOf40.setTitle(this.name40.getText().toString());
                        this.databaseUtils.addSubNameOf(subNameOf40);
                    }
                    finish();
                }
                break;
        }
    }
}
