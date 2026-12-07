package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Components;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.ui.MenuActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.Constants;


public class ShowContentActivity extends BaseActivity {
    private static boolean isPlay;
    private Button btnAdd;
    private Button btnAudio;
    private Button btnBack;
    private Button btnBookMark;
    private Button btnBookMarkList;
    private Button btnContinue;
    private Button btnCounter;
    private Button btnDone;
    private Button btnExit;
    private Button btnList;
    private Button btnNext;
    private Button btnReset;
    private Button btnSearch;
    Context c;
    private int categoryId;
    private LinearLayout content;
    private Button count;
    private int detailId;
    private List<Details> detailList;
    private Details details;
    private int index;
    private LinearLayout layoutCounter;
    private LinearLayout layoutNoCountter;
    private MediaPlayer mp;
    private File rootDir = Environment.getExternalStorageDirectory();
    private TextView tvTitle;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == 1) {
            setContentView(R.layout.less_than_5_minutes);
        } else {
            setContentView(R.layout.less_than_5_minutes_landscape);
        }
        try {
            this.categoryId = getIntent().getIntExtra("DETAIL_ID", 0);
            this.index = getIntent().getIntExtra("INDEX", 0);
            this.detailList = this.databaseUtils.getDetailListByCategoryId(this.categoryId);
            this.detailId = this.detailList.get(this.index).getId();
            initLayout();
            this.count.setText(new StringBuilder(String.valueOf(this.details.getCount())).toString());
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Tutorial Completed! Tap on Exit to Return to Menu", 2).show();
            finish();
        }
    }

    public void initLayout() {
        this.btnAudio = (Button) findViewById(R.id.btn_audio);
        this.btnBookMark = (Button) findViewById(R.id.btn_bookmark);
        this.btnBookMarkList = (Button) findViewById(R.id.btn_bookmark_list);
        this.btnSearch = (Button) findViewById(R.id.btn_search);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnNext = (Button) findViewById(R.id.next);
        this.btnContinue = (Button) findViewById(R.id.btn_continue);
        this.btnExit = (Button) findViewById(R.id.btn_exit);
        this.btnList = (Button) findViewById(R.id.btn_list);
        this.btnList.setOnClickListener(this);
        this.btnCounter = (Button) findViewById(R.id.btn_time);
        this.btnCounter.setOnClickListener(this);
        this.layoutCounter = (LinearLayout) findViewById(R.id.layout_count);
        this.layoutNoCountter = (LinearLayout) findViewById(R.id.layout_no_count);
        this.btnDone = (Button) findViewById(R.id.done);
        this.btnDone.setOnClickListener(this);
        this.btnAdd = (Button) findViewById(R.id.btn_add);
        this.btnAdd.setOnClickListener(this);
        this.btnReset = (Button) findViewById(R.id.btn_reset);
        this.btnReset.setOnClickListener(this);
        this.count = (Button) findViewById(R.id.count);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.btnContinue.setOnClickListener(this);
        this.btnAudio.setOnClickListener(this);
        this.btnBookMark.setOnClickListener(this);
        this.btnBookMarkList.setOnClickListener(this);
        this.btnSearch.setOnClickListener(this);
        this.btnBack.setOnClickListener(this);
        this.btnNext.setOnClickListener(this);
        this.btnExit.setOnClickListener(this);
        this.details = this.databaseUtils.getDetailById(this.detailId);
        this.tvTitle.setText(this.details.getName());
        this.content = (LinearLayout) findViewById(R.id.content);
        if (this.detailId == 32) {
            LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(-1, -2);
            param.setMargins(0, 5, 0, 5);
            new LinearLayout.LayoutParams(-2, -2);
            TextView tv = new TextView(this);
            tv.setText("It is mustahab (recommended) to be humble and tearful in the Qunut of Witr, due to awe of Allah and His punishment (to the disobedient). Raise the left hand for asking forgiveness and use the right for holding a tasbih (rosary).  The recitations should be recited slowly and with a lot of sadness due to one’s sins. Put efforts to shed some tears when pleading for forgiveness and pardon from Allah. It is said that these supplications have moved some servants to lament like the one who is bitten by a snake, or like a mother who has lost a young son. The Holy Prophet \uf039 said in his farewell sermon, “He who sheds tears fearing Allah will get the reward equal to the weight of the mountain of ‘Uhud in his scale.”\n1)\tSay kalimaat al-faraj as follows:");
            tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
            tv.setTextColor(Color.parseColor("#000000"));
            tv.setTextSize(17.0f);
            this.content.addView(tv, param);
            TextView tv2 = new TextView(this);
            tv2.setText("لاَ إلهَ إلاَّ اللهُ الْحَلِيْمُ الْكَرِيْمُ، لاَ إلهَ إلاَّ اللهُ الْعَلِيُّ الْعَظِيْمُ");
            tv2.setTextColor(Color.parseColor("#000000"));
            tv2.setTextSize(30.0f);
            tv2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
            tv2.setGravity(17);
            this.content.addView(tv2, param);
            TextView tv3 = new TextView(this);
            tv3.setText("There is no god but Allah, the Forbearing the Noble. There is no god but Allah, the High, and the Mighty");
            tv3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
            tv3.setTextColor(Color.parseColor("#000000"));
            tv3.setTextSize(17.0f);
            this.content.addView(tv3, param);
            TextView tv4 = new TextView(this);
            tv4.setText("سُبْحَانَ اللهِ  رَبِّ السَّمَاوَاتِ السَّبْعِ، وَرَبِّ الاَرْضِيْنَ السَّبْعِ");
            tv4.setTextColor(Color.parseColor("#000000"));
            tv4.setTextSize(30.0f);
            tv4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
            tv4.setGravity(17);
            this.content.addView(tv4, param);
            TextView tv5 = new TextView(this);
            tv5.setText("Glory be to the Lord of the seven heavens, And the Lord of the seven earths");
            tv5.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
            tv5.setTextColor(Color.parseColor("#000000"));
            tv5.setTextSize(17.0f);
            this.content.addView(tv5, param);
            TextView tv6 = new TextView(this);
            tv6.setText(" وَمَافِيْهِنَّ وَمَا بَيْنَهُنَّ وَمَاتَحْتَهُنَّ");
            tv6.setTextColor(Color.parseColor("#000000"));
            tv6.setTextSize(30.0f);
            tv6.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
            tv6.setGravity(17);
            this.content.addView(tv6, param);
            TextView tv7 = new TextView(this);
            tv7.setText("And (the Lord of) what is in them, and what is between them, and what is below them");
            tv7.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
            tv7.setTextColor(Color.parseColor("#000000"));
            tv7.setTextSize(17.0f);
            this.content.addView(tv7, param);
            TextView tv8 = new TextView(this);
            tv8.setText(" وَرَبِّ الْعَرْشِ الْعَظِيْمِ، وَالْحَمْدُ للهِ رَبِّ الْعَالَمِيْنَ");
            tv8.setTextColor(Color.parseColor("#000000"));
            tv8.setTextSize(30.0f);
            tv8.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
            tv8.setGravity(17);
            this.content.addView(tv8, param);
            TextView tv9 = new TextView(this);
            tv9.setText("And the Lord of the mighty Throne; and all praise belongs to Allah, the Lord of the worlds.");
            tv9.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
            tv9.setTextColor(Color.parseColor("#000000"));
            tv9.setTextSize(17.0f);
            this.content.addView(tv9, param);
            this.btnContinue.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ShowContentActivity.this, (Class<?>) Screen1.class);
                    intent.putExtra("DETAIL_ID", ShowContentActivity.this.categoryId);
                    intent.putExtra("INDEX", 17);
                    ShowContentActivity.this.startActivity(intent);
                }
            });
            return;
        }
        List<Components> componentList = this.databaseUtils.getAllComponentsListByDetailId(this.detailId);
        LinearLayout.LayoutParams param2 = new LinearLayout.LayoutParams(-1, -2);
        param2.setMargins(10, 5, 10, 5);
        for (Components components : componentList) {
            this.content.addView(createTextView(components.getType(), components.getContent(), components.getButtonId(), components.getTitle(), components.getFont(), components.getAfterWord(), components.getAfterFont()), param2);
            if (components.getId() == 171) {
                Button button = new Button(this);
                button.setBackgroundResource(R.drawable.btn_duas);
                button.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(ShowContentActivity.this, (Class<?>) ShowContentActivity.class);
                        intent.putExtra("DETAIL_ID", ShowContentActivity.this.categoryId);
                        intent.putExtra("INDEX", 12);
                        ShowContentActivity.this.startActivity(intent);
                    }
                });
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.addView(button, new LinearLayout.LayoutParams(-2, -2));
                linearLayout.setGravity(17);
                this.content.addView(linearLayout);
            }
        }
        if (this.detailId == 38) {
            this.btnContinue.setVisibility(0);
            this.btnContinue.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ShowContentActivity.this, (Class<?>) EndScreen1.class);
                    intent.putExtra("DETAIL_ID", ShowContentActivity.this.categoryId);
                    intent.putExtra("INDEX", 23);
                    ShowContentActivity.this.startActivity(intent);
                }
            });
        }
        if (this.index + 1 < this.detailList.size()) {
            this.btnNext.setVisibility(0);
            this.btnContinue.setVisibility(0);
        } else {
            this.btnNext.setVisibility(4);
        }
        if (this.detailId == 19) {
            this.btnContinue.setVisibility(8);
            Button button2 = new Button(this);
            button2.setBackgroundResource(R.drawable.btn_duas);
            button2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ShowContentActivity.this, (Class<?>) ShowContentActivity.class);
                    intent.putExtra("DETAIL_ID", ShowContentActivity.this.categoryId);
                    intent.putExtra("INDEX", 5);
                    ShowContentActivity.this.startActivity(intent);
                }
            });
            this.index = 7;
            LinearLayout linearLayout2 = new LinearLayout(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
            linearLayout2.addView(button2, params);
            linearLayout2.setGravity(17);
            this.content.addView(linearLayout2);
            Button button3 = new Button(this);
            button3.setBackgroundResource(R.drawable.prev);
            button3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowContentActivity.this.finish();
                }
            });
            this.index = 7;
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.addView(button3, params);
            linearLayout3.setGravity(17);
            this.content.addView(linearLayout3);
        }
        if (this.detailId == 20) {
            Button button4 = new Button(this);
            button4.setBackgroundResource(R.drawable.prev);
            button4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowContentActivity.this.finish();
                }
            });
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.addView(button4, new LinearLayout.LayoutParams(-2, -2));
            linearLayout4.setGravity(17);
            this.content.addView(linearLayout4);
        }
        if (this.detailId == 21) {
            Button button5 = new Button(this);
            button5.setBackgroundResource(R.drawable.prev);
            button5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowContentActivity.this.finish();
                }
            });
            LinearLayout linearLayout5 = new LinearLayout(this);
            linearLayout5.addView(button5, new LinearLayout.LayoutParams(-2, -2));
            linearLayout5.setGravity(17);
            this.content.addView(linearLayout5);
        }
        if (this.detailId == 22) {
            this.btnContinue.setVisibility(8);
            Button button6 = new Button(this);
            button6.setBackgroundResource(R.drawable.prev);
            button6.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowContentActivity.this.finish();
                }
            });
            LinearLayout linearLayout6 = new LinearLayout(this);
            linearLayout6.addView(button6, new LinearLayout.LayoutParams(-2, -2));
            linearLayout6.setGravity(17);
            this.content.addView(linearLayout6);
        }
        if (this.detailId == 18) {
            this.btnContinue.setVisibility(8);
            Button button7 = new Button(this);
            button7.setBackgroundResource(R.drawable.prev);
            button7.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowContentActivity.this.finish();
                }
            });
            LinearLayout linearLayout7 = new LinearLayout(this);
            linearLayout7.addView(button7, new LinearLayout.LayoutParams(-2, -2));
            linearLayout7.setGravity(17);
            this.content.addView(linearLayout7);
        }
        if (this.detailId == 27) {
            this.btnContinue.setVisibility(8);
        }
        if (this.detailId > 38) {
            this.btnContinue.setVisibility(8);
            this.btnNext.setVisibility(8);
        }
        int orientation = getResources().getConfiguration().orientation;
        if (orientation != 1 && 2 == getScreenType()) {
            LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(-2, -2);
            params2.setMargins(30, 0, 20, 0);
            params2.weight = 1.0f;
            this.btnBookMark.setLayoutParams(params2);
            params2.setMargins(20, 0, 30, 0);
            this.btnSearch.setLayoutParams(params2);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
            case R.id.btn_bookmark /* 2131034171 */:
                int result = this.databaseUtils.updateBookMarkByDetail(this.details);
                if (1 == result) {
                    showDialog("Marked as Bookmark", "This page was marked as Bookmark. You can access it from under\"Bookmark\" menu");
                } else {
                    showDialog("Marked as Bookmark", "This page was already as Bookmark. You can access it from under\"Bookmark\" menu");
                }
                break;
            case R.id.btn_bookmark_list /* 2131034172 */:
                startActivity(new Intent(this, (Class<?>) BookMarkListActivity.class));
                break;
            case R.id.btn_audio /* 2131034173 */:
                if (!isPlay) {
                    this.mp = new MediaPlayer();
                    Download download = this.databaseUtils.getDownloadById(this.details.getDownloadId());
                    try {
                        this.mp.setDataSource(this.rootDir + Constants.FONDEL_DOWNLOAD + download.getFileName());
                        this.mp.setVolume(0.0f, 100.0f);
                        this.mp.prepare();
                        this.mp.start();
                        if (this.mp.isPlaying()) {
                            isPlay = true;
                        }
                        this.mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                            @Override
                            public void onCompletion(MediaPlayer arg0) {
                                ShowContentActivity.isPlay = false;
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.e("LOGGER", "", e);
                        showDialogErrorPlay();
                        return;
                    }
                    break;
                } else if (this.mp != null && this.mp.isPlaying()) {
                    this.mp.stop();
                    this.mp.release();
                    isPlay = false;
                    break;
                }
                break;
            case R.id.btn_search /* 2131034174 */:
                startActivity(new Intent(this, (Class<?>) SearchActivity.class));
                break;
            case R.id.next /* 2131034175 */:
                Intent intetn = new Intent(this, (Class<?>) ShowContentActivity.class);
                if (this.detailId == 17) {
                    this.index = 7;
                }
                if (this.detailId == 26) {
                    this.index = 12;
                }
                intetn.putExtra("INDEX", this.index + 1);
                intetn.putExtra("DETAIL_ID", this.categoryId);
                startActivity(intetn);
                break;
            case R.id.btn_continue /* 2131034177 */:
                if (this.index == 17) {
                    this.index = 21;
                }
                if (this.detailId == 17) {
                    this.index = 7;
                }
                if (this.detailId == 26) {
                    this.index = 12;
                }
                Intent intent = new Intent(this, (Class<?>) ShowContentActivity.class);
                intent.putExtra("INDEX", this.index + 1);
                intent.putExtra("DETAIL_ID", this.categoryId);
                startActivity(intent);
                break;
            case R.id.btn_exit /* 2131034178 */:
                startActivity(new Intent(this, (Class<?>) MenuActivity.class));
                finish();
                break;
            case R.id.btn_list /* 2131034180 */:
                startActivity(new Intent(this, (Class<?>) NameOfBeliverList.class));
                break;
            case R.id.btn_time /* 2131034181 */:
                this.layoutCounter.setVisibility(0);
                this.layoutNoCountter.setVisibility(8);
                break;
            case R.id.btn_add /* 2131034183 */:
                this.details.setCount(this.details.getCount() + 1);
                this.count.setText(new StringBuilder(String.valueOf(this.details.getCount())).toString());
                break;
            case R.id.btn_reset /* 2131034185 */:
                this.details.setCount(0);
                this.count.setText("0");
                break;
            case R.id.done /* 2131034186 */:
                this.databaseUtils.updateBookMarkByDetail(this.details);
                this.layoutNoCountter.setVisibility(0);
                this.layoutCounter.setVisibility(8);
                break;
        }
    }
}
