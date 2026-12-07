package org.AcademyOfIslam.TahajjudSalat.ui.tahajjud;

import android.content.Intent;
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
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.utils.Constants;


public class LestThan5MinutesActivity extends BaseActivity {
    private static boolean isPlay;
    private Button btnAudio;
    private Button btnBack;
    private Button btnBookMark;
    private Button btnBookMarkList;
    private Button btnSearch;
    private LinearLayout content;
    private Details details;
    private MediaPlayer mp;
    private File rootDir = Environment.getExternalStorageDirectory();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.less_than_5);
        this.content = (LinearLayout) findViewById(R.id.content);
        TextView tv = (TextView) findViewById(R.id.aaa);
        tv.setTypeface(Typeface.createFromAsset(getAssets(), "PDMS_SALEEM_QURANFONT-SIGNED.TTF"));
        initLayout();
    }

    public void initLayout() {
        this.btnAudio = (Button) findViewById(R.id.btn_audio);
        this.btnBookMark = (Button) findViewById(R.id.btn_bookmark);
        this.btnBookMarkList = (Button) findViewById(R.id.btn_bookmark_list);
        this.btnSearch = (Button) findViewById(R.id.btn_search);
        this.btnBack = (Button) findViewById(R.id.btn_back);
        this.btnAudio.setOnClickListener(this);
        this.btnBookMark.setOnClickListener(this);
        this.btnBookMarkList.setOnClickListener(this);
        this.btnSearch.setOnClickListener(this);
        this.btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_back /* 2131034114 */:
                finish();
                break;
            case R.id.btn_bookmark /* 2131034171 */:
                this.databaseUtils.getCategoryById(this.details.getCategoryId());
                showDialog("Marked as Bookmark", "This page was already as Bookmark. You can access it from under\"Bookmark\" menu");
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
                                LestThan5MinutesActivity.isPlay = false;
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
        }
    }
}
