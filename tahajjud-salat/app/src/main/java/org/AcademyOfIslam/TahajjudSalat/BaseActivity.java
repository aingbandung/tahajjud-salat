package org.AcademyOfIslam.TahajjudSalat;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.AcademyOfIslam.TahajjudSalat.bean.ButtonBean;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.ShowContentActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class BaseActivity extends Activity implements View.OnClickListener {
    public DatabaseUtils databaseUtils = new DatabaseUtils(this);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initWindowParameters();
    }

    private void initWindowParameters() {
        requestWindowFeature(1);
        requestWindowFeature(5);
        getWindow().requestFeature(2);
    }

    @Override
    public void onClick(View v) {
    }

    public void showDialogErrorPlay() {
        AlertDialog alertDialog = new AlertDialog.Builder(this).create();
        alertDialog.setTitle("Salat of Tahajjud");
        alertDialog.setMessage("No MP3 file available");
        alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alertDialog.show();
    }

    public void showDialog(String title, String messages) {
        AlertDialog alertDialog = new AlertDialog.Builder(this).create();
        alertDialog.setTitle(title);
        alertDialog.setMessage(messages);
        alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alertDialog.show();
    }

    public View createTextView(String type, String content, int buttonId, String title, String font, String afterWord, String afterFont) {
        if (buttonId == 0) {
            TextView tv = new TextView(this);
            if ("A".equalsIgnoreCase(type)) {
                if (afterWord == null || afterWord.equalsIgnoreCase("")) {
                    try {
                        tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/" + font), 1);
                    } catch (Exception e) {
                        tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
                    }
                    tv.setTextColor(Color.parseColor("#000000"));
                    tv.setTextSize(30.0f);
                    tv.setGravity(17);
                } else {
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(0);
                    TextView firstWord = new TextView(this);
                    try {
                        firstWord.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/" + font), 1);
                    } catch (Exception e2) {
                        firstWord.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
                    }
                    firstWord.setTextColor(Color.parseColor("#000000"));
                    firstWord.setTextSize(30.0f);
                    firstWord.setGravity(17);
                    firstWord.setText(content);
                    TextView afterWordTV = new TextView(this);
                    try {
                        afterWordTV.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/" + afterFont), 1);
                    } catch (Exception e3) {
                        afterWordTV.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/PDMS_SALEEM_QURANFONT-SIGNED.TTF"), 1);
                    }
                    afterWordTV.setTextColor(Color.parseColor("#000000"));
                    if ("three times.".equalsIgnoreCase(afterWord.trim()) || "three times".equalsIgnoreCase(afterWord.trim())) {
                        afterWordTV.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"), 0);
                        afterWordTV.setTextSize(17.0f);
                    } else {
                        afterWordTV.setTextSize(30.0f);
                    }
                    afterWordTV.setGravity(17);
                    afterWordTV.setText(afterWord);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                    params.setMargins(5, 0, 5, 0);
                    linearLayout.addView(firstWord, params);
                    linearLayout.addView(afterWordTV);
                    linearLayout.setGravity(17);
                    return linearLayout;
                }
            } else {
                if ("title".equalsIgnoreCase(title)) {
                    tv.setTextColor(Color.parseColor("#106922"));
                    tv.setTypeface(null, 1);
                } else {
                    tv.setTextSize(17.0f);
                    tv.setTextColor(Color.parseColor("#000000"));
                }
                try {
                    tv.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/Transliteration CALIFR.TTF"));
                } catch (Exception e4) {
                }
            }
            tv.setText(content);
            return tv;
        }
        final ButtonBean buttonBean = this.databaseUtils.getButtonBeanById(buttonId);
        int i = getResources().getConfiguration().orientation;
        LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(-2, -2);
        Button button = new Button(this);
        if (buttonBean.getName().equalsIgnoreCase("time")) {
            button.setBackgroundResource(R.drawable.btn_no_time);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(BaseActivity.this, (Class<?>) ShowContentActivity.class);
                    intent.putExtra("DETAIL_ID", buttonBean.getGoTo());
                    intent.putExtra("INDEX", buttonBean.getGotoIndext());
                    BaseActivity.this.startActivity(intent);
                }
            });
        }
        if (buttonBean.getName().equalsIgnoreCase("nexts")) {
            button.setBackgroundResource(R.drawable.btn_continue);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(BaseActivity.this, (Class<?>) ShowContentActivity.class);
                    intent.putExtra("DETAIL_ID", buttonBean.getGoTo());
                    intent.putExtra("INDEX", buttonBean.getGotoIndext());
                    BaseActivity.this.startActivity(intent);
                }
            });
        }
        if (buttonBean.getName().equalsIgnoreCase("suras")) {
            button.setBackgroundResource(R.drawable.btn_surahs);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(BaseActivity.this, (Class<?>) ShowContentActivity.class);
                    intent.putExtra("DETAIL_ID", buttonBean.getGoTo());
                    intent.putExtra("INDEX", buttonBean.getGotoIndext());
                    BaseActivity.this.startActivity(intent);
                }
            });
        }
        if (buttonBean.getName().equalsIgnoreCase("duas")) {
            button.setBackgroundResource(R.drawable.btn_duas);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(BaseActivity.this, (Class<?>) ShowContentActivity.class);
                    intent.putExtra("DETAIL_ID", buttonBean.getGoTo());
                    intent.putExtra("INDEX", buttonBean.getGotoIndext());
                    BaseActivity.this.startActivity(intent);
                }
            });
        }
        if (buttonBean.getName().equalsIgnoreCase("prev")) {
            button.setBackgroundResource(R.drawable.prev);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    BaseActivity.this.finish();
                }
            });
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        if (!buttonBean.getName().equalsIgnoreCase("next")) {
            linearLayout2.addView(button, params2);
        }
        linearLayout2.setGravity(17);
        return linearLayout2;
    }

    public int getScreenType() {
        Display display = getWindowManager().getDefaultDisplay();
        int width = display.getWidth();
        if (width <= 240) {
            return 1;
        }
        if (width > 240 && width <= 320) {
            return 2;
        }
        if (width > 320 && width <= 480) {
            return 3;
        }
        if (width > 480 && width <= 600) {
            return 4;
        }
        return 5;
    }
}
