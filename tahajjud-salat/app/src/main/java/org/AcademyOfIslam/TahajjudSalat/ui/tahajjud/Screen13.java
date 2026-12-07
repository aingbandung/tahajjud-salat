package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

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
import java.io.File;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.ui.MenuActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.Constants;


public class Screen13 extends BaseActivity {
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
        this.categoryId = getIntent().getIntExtra("DETAIL_ID", 0);
        this.index = getIntent().getIntExtra("INDEX", 0);
        this.detailList = this.databaseUtils.getDetailListByCategoryId(this.categoryId);
        this.detailId = this.detailList.get(this.index).getId();
        initLayout();
        this.count.setText(new StringBuilder(String.valueOf(this.details.getCount())).toString());
    }

    public void initLayout() {
        this.btnList = (Button) findViewById(R.id.btn_list);
        this.btnList.setOnClickListener(this);
        this.btnAudio = (Button) findViewById(R.id.btn_audio);
        this.btnBookMark = (Button) findViewById(R.id.btn_bookmark);
        this.btnBookMarkList = (Button) findViewById(R.id.btn_bookmark_list);
        this.btnSearch = (Button) findViewById(R.id.btn_search);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnNext = (Button) findViewById(R.id.next);
        this.btnContinue = (Button) findViewById(R.id.btn_continue);
        this.btnExit = (Button) findViewById(R.id.btn_exit);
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
        LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(-1, -2);
        param.setMargins(0, 5, 0, 5);
        TextView tv = new TextView(this);
        tv.setText("14)\tNow rise from ruku‘ and recite the following Du‘a attributed to Imam Musa al-Kazim");
        tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv.setTextColor(Color.parseColor("#000000"));
        tv.setTextSize(17.0f);
        this.content.addView(tv, param);
        TextView tv2 = new TextView(this);
        tv2.setText("بِسْمِ اللّٰهِ الرَّحْمٰنِ الرَّحِيْمِ");
        tv2.setTextColor(Color.parseColor("#000000"));
        tv2.setTextSize(30.0f);
        tv2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv2.setGravity(17);
        this.content.addView(tv2, param);
        TextView tv3 = new TextView(this);
        tv3.setText("[I begin] in the name of Allah the Beneficent, the Merciful.");
        tv3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv3.setTextColor(Color.parseColor("#000000"));
        tv3.setTextSize(17.0f);
        this.content.addView(tv3, param);
        TextView tv4 = new TextView(this);
        tv4.setText("  اََللّٰهُمَّ صَلِّ عَلىٰ مُحَمَّدٍ وَآلِ مُحَمَّدٍ");
        tv4.setTextColor(Color.parseColor("#000000"));
        tv4.setTextSize(30.0f);
        tv4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv4.setGravity(17);
        this.content.addView(tv4, param);
        TextView tv5 = new TextView(this);
        tv5.setText("O Allah, bless Muhammad and his family.");
        tv5.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv5.setTextColor(Color.parseColor("#000000"));
        tv5.setTextSize(17.0f);
        this.content.addView(tv5, param);
        TextView tv6 = new TextView(this);
        tv6.setText("هٰذَا مَقَامُ مَنْ حَسَنَاتُهُ نِعْمَةٌ مِنْكَ");
        tv6.setTextColor(Color.parseColor("#000000"));
        tv6.setTextSize(30.0f);
        tv6.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv6.setGravity(17);
        this.content.addView(tv6, param);
        TextView tv7 = new TextView(this);
        tv7.setText("This is the position of one whose good deeds are (on account) of Your favors,");
        tv7.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv7.setTextColor(Color.parseColor("#000000"));
        tv7.setTextSize(17.0f);
        this.content.addView(tv7, param);
        TextView tv8 = new TextView(this);
        tv8.setText(" وَ شُكْرُهُ ضَعِيْفٌ وَذَنْبُهُ عَظِيْمٌ");
        tv8.setTextColor(Color.parseColor("#000000"));
        tv8.setTextSize(30.0f);
        tv8.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv8.setGravity(17);
        this.content.addView(tv8, param);
        TextView tv9 = new TextView(this);
        tv9.setText("whose gratitude is deficient and whose sins are Mighty");
        tv9.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv9.setTextColor(Color.parseColor("#000000"));
        tv9.setTextSize(17.0f);
        this.content.addView(tv9, param);
        TextView tv10 = new TextView(this);
        tv10.setText(" وَلَيْسَ لِذٰلِكَ اِلاَّ رِفْقُكَ وَرَحمَتُكَ");
        tv10.setTextColor(Color.parseColor("#000000"));
        tv10.setTextSize(30.0f);
        tv10.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv10.setGravity(17);
        this.content.addView(tv10, param);
        TextView tv11 = new TextView(this);
        tv11.setText("and there is nothing for that except due to Your kindness and mercy.");
        tv11.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv11.setTextColor(Color.parseColor("#000000"));
        tv11.setTextSize(17.0f);
        this.content.addView(tv11, param);
        TextView tv12 = new TextView(this);
        tv12.setText("فَإِنَّكَ قُلْتَ فِي كِتَابِكَ الْـمُنْزَلِ");
        tv12.setTextColor(Color.parseColor("#000000"));
        tv12.setTextSize(30.0f);
        tv12.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv12.setGravity(17);
        this.content.addView(tv12, param);
        TextView tv13 = new TextView(this);
        tv13.setText("For, surely You have said in Your revealed Book,");
        tv13.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv13.setTextColor(Color.parseColor("#000000"));
        tv13.setTextSize(17.0f);
        this.content.addView(tv13, param);
        TextView tv14 = new TextView(this);
        tv14.setText(" عَلى نَبِيِّكَ الْـمُرْسَلِ- صَلَّى اللّٰهُ عَلَيْهِ وَآلِهِ");
        tv14.setTextColor(Color.parseColor("#000000"));
        tv14.setTextSize(30.0f);
        tv14.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv14.setGravity(17);
        this.content.addView(tv14, param);
        TextView tv15 = new TextView(this);
        tv15.setText("Sent on Your  commissioned prophet – blessings of Allah be on him and his family");
        tv15.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv15.setTextColor(Color.parseColor("#000000"));
        tv15.setTextSize(17.0f);
        this.content.addView(tv15, param);
        TextView tv16 = new TextView(this);
        tv16.setText(" كَانُوا قَلِيْلاً مِنَ الَّيْلِ مَا  يَهْجَعُوْنَ، وَبِالاَسْحَارِ هُمْ يَسْتَغْفِرُوْنَ");
        tv16.setTextColor(Color.parseColor("#000000"));
        tv16.setTextSize(30.0f);
        tv16.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv16.setGravity(17);
        this.content.addView(tv16, param);
        TextView tv17 = new TextView(this);
        tv17.setText("They slept little of the night and sought forgiveness at dawn (Q 51:17-18).");
        tv17.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv17.setTextColor(Color.parseColor("#000000"));
        tv17.setTextSize(17.0f);
        this.content.addView(tv17, param);
        TextView tv18 = new TextView(this);
        tv18.setText("طَالَ هُجُوْعِي وَقَلَّ قِيَامِي");
        tv18.setTextColor(Color.parseColor("#000000"));
        tv18.setTextSize(30.0f);
        tv18.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv18.setGravity(17);
        this.content.addView(tv18, param);
        TextView tv19 = new TextView(this);
        tv19.setText("My sleep has lengthened and my rising is less");
        tv19.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv19.setTextColor(Color.parseColor("#000000"));
        tv19.setTextSize(17.0f);
        this.content.addView(tv19, param);
        TextView tv20 = new TextView(this);
        tv20.setText("وَهٰذَالسَّحْرُوَأَنَا أَسْتَغْفِرُكَ لِذُنُوْبِي");
        tv20.setTextColor(Color.parseColor("#000000"));
        tv20.setTextSize(30.0f);
        tv20.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv20.setGravity(17);
        this.content.addView(tv20, param);
        TextView tv21 = new TextView(this);
        tv21.setText("And this is dawn (wherein) I seek Your forgiveness for my sins");
        tv21.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv21.setTextColor(Color.parseColor("#000000"));
        tv21.setTextSize(17.0f);
        this.content.addView(tv21, param);
        TextView tv22 = new TextView(this);
        tv22.setText("إِسْتِغْفَارَ مَنْ لاَ يَجِدُ لِنَفْسِهِ ضَرًّا وَلاَ نَفْعًا");
        tv22.setTextColor(Color.parseColor("#000000"));
        tv22.setTextSize(30.0f);
        tv22.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv22.setGravity(17);
        this.content.addView(tv22, param);
        TextView tv23 = new TextView(this);
        tv23.setText("A plead of forgiveness of the one who cannot control for himself any harm, nor benefit");
        tv23.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv23.setTextColor(Color.parseColor("#000000"));
        tv23.setTextSize(17.0f);
        this.content.addView(tv23, param);
        TextView tv24 = new TextView(this);
        tv24.setText("وَلاَ مَوْتًا وَلاَ حَياةً وَلاَ نُشُوْرًا");
        tv24.setTextColor(Color.parseColor("#000000"));
        tv24.setTextSize(30.0f);
        tv24.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv24.setGravity(17);
        this.content.addView(tv24, param);
        TextView tv25 = new TextView(this);
        tv25.setText("Nor death, nor life, nor resurrection\n\n Now rise from Ruku‘ and  complete the prayers normally.");
        tv25.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv25.setTextColor(Color.parseColor("#000000"));
        tv25.setTextSize(17.0f);
        this.content.addView(tv25, param);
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
                                Screen13.isPlay = false;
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
            case R.id.btn_continue /* 2131034177 */:
                Intent intent = new Intent(this, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", this.categoryId);
                intent.putExtra("INDEX", 22);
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

    @Override
    protected void onPause() {
        super.onPause();
        if (this.mp != null) {
            this.mp.stop();
            this.mp.release();
            isPlay = false;
        }
    }
}
