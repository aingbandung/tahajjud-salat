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


public class Screen2 extends BaseActivity {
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
        tv.setText("3)\tAccording to Shaykh al-Saduq, the Holy Prophet \uf039 used to recite the following Du‘a in the Qunut of his Witr. Imam al-Hasan al-Mujtaba \uf041 said that the Prophet taught us this supplication.");
        tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv.setTextColor(Color.parseColor("#000000"));
        tv.setTextSize(17.0f);
        this.content.addView(tv, param);
        TextView tv2 = new TextView(this);
        tv2.setText("اَللّٰهُمَّ اهْدِنِي فِيمَنْ هَدَيْتَ، وَعَافِنِي فِيمَنْ عَافَيْتَ");
        tv2.setTextColor(Color.parseColor("#000000"));
        tv2.setTextSize(30.0f);
        tv2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv2.setGravity(17);
        this.content.addView(tv2, param);
        TextView tv3 = new TextView(this);
        tv3.setText("Oh Allah, Guide me among those whom You have guided, and make me well among those whom You have given well-being;");
        tv3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv3.setTextColor(Color.parseColor("#000000"));
        tv3.setTextSize(17.0f);
        this.content.addView(tv3, param);
        TextView tv4 = new TextView(this);
        tv4.setText(" وَتَوَلَّني فِيمَنْ تَوَلَّيْتَ، وَبَارِكْ لِي فِيمَا أَعْطَيْتَ");
        tv4.setTextColor(Color.parseColor("#000000"));
        tv4.setTextSize(30.0f);
        tv4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv4.setGravity(17);
        this.content.addView(tv4, param);
        TextView tv5 = new TextView(this);
        tv5.setText("Take me to Your care among those whom You have taken to Your care; Bless me in what You have given me,");
        tv5.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv5.setTextColor(Color.parseColor("#000000"));
        tv5.setTextSize(17.0f);
        this.content.addView(tv5, param);
        TextView tv6 = new TextView(this);
        tv6.setText("وَقِنِي شَرَّ مَا قَضَيْتَ");
        tv6.setTextColor(Color.parseColor("#000000"));
        tv6.setTextSize(30.0f);
        tv6.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv6.setGravity(17);
        this.content.addView(tv6, param);
        TextView tv7 = new TextView(this);
        tv7.setText("and Protect me from the evil of what You have decreed.");
        tv7.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv7.setTextColor(Color.parseColor("#000000"));
        tv7.setTextSize(17.0f);
        this.content.addView(tv7, param);
        TextView tv8 = new TextView(this);
        tv8.setText("فَإِنَّكَ تَقْضِي وَلاَيُقْضىٰ عَلَيْكَ، سُبْحَانَكَ رَبَّ البَيْتِ");
        tv8.setTextColor(Color.parseColor("#000000"));
        tv8.setTextSize(30.0f);
        tv8.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv8.setGravity(17);
        this.content.addView(tv8, param);
        TextView tv9 = new TextView(this);
        tv9.setText("For surely, You decree and are not decreed upon. Glory be to You, Lord of the House.");
        tv9.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv9.setTextColor(Color.parseColor("#000000"));
        tv9.setTextSize(17.0f);
        this.content.addView(tv9, param);
        TextView tv10 = new TextView(this);
        tv10.setText(" أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ، وَأُؤْمِنُ بِكَ وَأَتَوَكَّلُ عَلَيْكَ");
        tv10.setTextColor(Color.parseColor("#000000"));
        tv10.setTextSize(30.0f);
        tv10.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv10.setGravity(17);
        this.content.addView(tv10, param);
        TextView tv11 = new TextView(this);
        tv11.setText("I seek Your forgiveness and turn to You in repentance. I believe in You and rely upon You,");
        tv11.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv11.setTextColor(Color.parseColor("#000000"));
        tv11.setTextSize(17.0f);
        this.content.addView(tv11, param);
        TextView tv12 = new TextView(this);
        tv12.setText(" وَلاَحَوْلَ وَلاَقُوَّةَ إِلاَّ بِكَ يَارَحِيمُ");
        tv12.setTextColor(Color.parseColor("#000000"));
        tv12.setTextSize(30.0f);
        tv12.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
        tv12.setGravity(17);
        this.content.addView(tv12, param);
        TextView tv13 = new TextView(this);
        tv13.setText("And there is no power and no strength except with You, O Merciful");
        tv13.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
        tv13.setTextColor(Color.parseColor("#000000"));
        tv13.setTextSize(17.0f);
        this.content.addView(tv13, param);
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
                                Screen2.isPlay = false;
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
                Intent intent = new Intent(this, (Class<?>) Screen3.class);
                intent.putExtra("DETAIL_ID", this.categoryId);
                intent.putExtra("INDEX", 17);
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
