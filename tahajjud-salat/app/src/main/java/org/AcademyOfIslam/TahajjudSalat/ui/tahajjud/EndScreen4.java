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


public class EndScreen4 extends BaseActivity {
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
        this.tvTitle.setText("Du‘a al-Hazin - after Salat of Witr");
        this.content = (LinearLayout) findViewById(R.id.content);
        this.btnContinue.setVisibility(8);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 5, 0, 5);
        TextView tv = new TextView(this);
        tv.setText("vii) Recite the following passages taken from Al-Sahifa al-Sajjadiyyah of Imam Ali Zaynul ~Abidin \uf041, which he used recite after the Late Night Prayers. If you have time, then it is better to recite the entire supplication from Al-Sahifa.");
        tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv.setTextColor(Color.parseColor("#000000"));
        tv.setTextSize(17.0f);
        this.content.addView(tv, params);
        TextView tv2 = new TextView(this);
        tv2.setText("وَهٰذَا مَقَامُ مَنِ اسْتَحْيَا لِنَفْسِهِ مِنْكَ، وَسَخِطَ عَلَيْهَا");
        tv2.setTextColor(Color.parseColor("#000000"));
        tv2.setTextSize(30.0f);
        tv2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv2.setGravity(17);
        this.content.addView(tv2, params);
        TextView tv3 = new TextView(this);
        tv3.setText("This is the station of him who is ashamed of himself before You, angry with himself,");
        tv3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv3.setTextColor(Color.parseColor("#000000"));
        tv3.setTextSize(17.0f);
        this.content.addView(tv3, params);
        TextView tv4 = new TextView(this);
        tv4.setText("وَرَضِيَ عَنْكَ، فَتَلَقَّاكَ بِنَفْسٍ خَاشِعَةٍ");
        tv4.setTextColor(Color.parseColor("#000000"));
        tv4.setTextSize(30.0f);
        tv4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv4.setGravity(17);
        this.content.addView(tv4, params);
        TextView tv5 = new TextView(this);
        tv5.setText("and satisfied with You. He meets You with a humble soul,");
        tv5.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv5.setTextColor(Color.parseColor("#000000"));
        tv5.setTextSize(17.0f);
        this.content.addView(tv5, params);
        TextView tv6 = new TextView(this);
        tv6.setText("وَرَقَبَةٍ خَاضِعَةٍ، وَظَهْرٍ مُثْقَلٍ مِنَ الْخَطَايَا");
        tv6.setTextColor(Color.parseColor("#000000"));
        tv6.setTextSize(30.0f);
        tv6.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv6.setGravity(17);
        this.content.addView(tv6, params);
        TextView tv7 = new TextView(this);
        tv7.setText("a neck bent down, a back heavy with offences");
        tv7.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv7.setTextColor(Color.parseColor("#000000"));
        tv7.setTextSize(17.0f);
        this.content.addView(tv7, params);
        TextView tv8 = new TextView(this);
        tv8.setText("وَاقِفاً بَيْنَ الرَّغْبَةِ إِلَيْكَ وَالرَّهْبَةِ مِنْكَ.");
        tv8.setTextColor(Color.parseColor("#000000"));
        tv8.setTextSize(30.0f);
        tv8.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv8.setGravity(17);
        this.content.addView(tv8, params);
        TextView tv9 = new TextView(this);
        tv9.setText("Hesitating between longing for You and fear of You.");
        tv9.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv9.setTextColor(Color.parseColor("#000000"));
        tv9.setTextSize(17.0f);
        this.content.addView(tv9, params);
        TextView tv10 = new TextView(this);
        tv10.setText("وَأَنْتَ أَوْلَى مَنْ رَجَاهُ، وَأَحَقُّ مَنْ خَشِيَهُ وَاتَّقَاهُ");
        tv10.setTextColor(Color.parseColor("#000000"));
        tv10.setTextSize(30.0f);
        tv10.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv10.setGravity(17);
        this.content.addView(tv10, params);
        TextView tv11 = new TextView(this);
        tv11.setText("You are the most worthy of those in whom he might hope, the most deserving for him to dread and fear.");
        tv11.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv11.setTextColor(Color.parseColor("#000000"));
        tv11.setTextSize(17.0f);
        this.content.addView(tv11, params);
        TextView tv12 = new TextView(this);
        tv12.setText(" فَأَعْطِنِي يَا رَبِّ مَا رَجَوْتُ، وَآمِنِّي مَاحَذِرْتُ");
        tv12.setTextColor(Color.parseColor("#000000"));
        tv12.setTextSize(30.0f);
        tv12.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv12.setGravity(17);
        this.content.addView(tv12, params);
        TextView tv13 = new TextView(this);
        tv13.setText("So give me my Lord, what I hope for, make me secure against what frightens me,");
        tv13.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv13.setTextColor(Color.parseColor("#000000"));
        tv13.setTextSize(17.0f);
        this.content.addView(tv13, params);
        TextView tv14 = new TextView(this);
        tv14.setText(" وَعُدْ عَلَيَّ بِعَائِدَةِ رَحْمَتِكَ، إِنَّكَ أَكْرَمُ الْمَسْئُولِينَ.");
        tv14.setTextColor(Color.parseColor("#000000"));
        tv14.setTextSize(30.0f);
        tv14.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv14.setGravity(17);
        this.content.addView(tv14, params);
        TextView tv15 = new TextView(this);
        tv15.setText("And act kindly toward me with the kindly act of mercy! Surely, You are most generous of those from whom are asked!");
        tv15.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv15.setTextColor(Color.parseColor("#000000"));
        tv15.setTextSize(17.0f);
        this.content.addView(tv15, params);
        TextView tv16 = new TextView(this);
        tv16.setText("اَللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ نَارٍ تَغَلَّظْتَ بِهَا عَلَى مَنْ عَصَاكَ");
        tv16.setTextColor(Color.parseColor("#000000"));
        tv16.setTextSize(30.0f);
        tv16.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv16.setGravity(17);
        this.content.addView(tv16, params);
        TextView tv17 = new TextView(this);
        tv17.setText("O Allah, I seek refuge in You from the Fire through which You are harsh toward him who disobeys You");
        tv17.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv17.setTextColor(Color.parseColor("#000000"));
        tv17.setTextSize(17.0f);
        this.content.addView(tv17, params);
        TextView tv18 = new TextView(this);
        tv18.setText("وَتَوَعَّدْتَ بِهَا مَنْ صَدَفَ عَنْ رِضَاكَ");
        tv18.setTextColor(Color.parseColor("#000000"));
        tv18.setTextSize(30.0f);
        tv18.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv18.setGravity(17);
        this.content.addView(tv18, params);
        TextView tv19 = new TextView(this);
        tv19.setText("And by which You have threatened him who turns away from Your good pleasure;");
        tv19.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv19.setTextColor(Color.parseColor("#000000"));
        tv19.setTextSize(17.0f);
        this.content.addView(tv19, params);
        TextView tv20 = new TextView(this);
        tv20.setText("وَمِنْ نَارٍ نُورُهَا ظُلْمَةٌ، وَهَيِّنُهَا أَلِيمٌ، وَبَعِيدُهَا قَرِيبٌ");
        tv20.setTextColor(Color.parseColor("#000000"));
        tv20.setTextSize(30.0f);
        tv20.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv20.setGravity(17);
        this.content.addView(tv20, params);
        TextView tv21 = new TextView(this);
        tv21.setText("From the Fire whose light is darkness, whose ease is pain, and whose far is near;");
        tv21.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv21.setTextColor(Color.parseColor("#000000"));
        tv21.setTextSize(17.0f);
        this.content.addView(tv21, params);
        TextView tv22 = new TextView(this);
        tv22.setText("وَمِنْ نَارٍ يَأْكُلُ بَعْضَهَا بَعْضٌ، وَيَصُولُ بَعْضُهَا عَلَى بَعْضٍ");
        tv22.setTextColor(Color.parseColor("#000000"));
        tv22.setTextSize(30.0f);
        tv22.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv22.setGravity(17);
        this.content.addView(tv22, params);
        TextView tv23 = new TextView(this);
        tv23.setText("From the Fire parts of which devour parts and parts of which leap upon parts.");
        tv23.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv23.setTextColor(Color.parseColor("#000000"));
        tv23.setTextSize(17.0f);
        this.content.addView(tv23, params);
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
                                EndScreen4.isPlay = false;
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
