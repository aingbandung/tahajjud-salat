package org.AcademyOfIslam.TahajjudSalat.ui;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.BaseActivity;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.ui.adapter.DownloadAdapter;
import org.AcademyOfIslam.TahajjudSalat.utils.CommonUtils;
import org.AcademyOfIslam.TahajjudSalat.utils.Constants;


public class DownloadActivity extends BaseActivity {
    private Button btnDownloadAll;
    private List<Download> downloadList;
    private ListView listView;
    private ProgressDialog mProgressDialog;
    private File rootDir = Environment.getExternalStorageDirectory();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.download);
        initLayout();
    }

    public void initLayout() {
        this.listView = (ListView) findViewById(R.id.listview);
        this.btnDownloadAll = (Button) findViewById(R.id.all);
        this.btnDownloadAll.setOnClickListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.downloadList = this.databaseUtils.getAllDownloadList();
        this.listView.setAdapter((ListAdapter) new DownloadAdapter(this, this.downloadList));
        int orientation = getResources().getConfiguration().orientation;
        Log.d("LOGGER", "DownloadActivity-onResume()=== orientation :: " + orientation);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.all /* 2131034160 */:
                this.downloadList = this.databaseUtils.getAllDownloadList();
                checkAndCreateDirectory(Constants.FONDEL_DOWNLOAD);
                new DownloadFileAsync(this, null).execute(new String[0]);
                break;
        }
    }

    private class DownloadFileAsync extends AsyncTask<String, String, String> {
        private DownloadFileAsync() {
        }

        /* synthetic */ DownloadFileAsync(DownloadActivity downloadActivity, DownloadFileAsync downloadFileAsync) {
            this();
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            DownloadActivity.this.showDialogProgress();
        }

        @Override
        public String doInBackground(String... aurl) {
            try {
                for (Download download : DownloadActivity.this.downloadList) {
                    if (!"true".equalsIgnoreCase(download.getIsDownload())) {
                        publishProgress("0", download.getName());
                        download.setFileName(CommonUtils.getFileNameByUrl(download.getUrl().trim()));
                        URL u = new URL(download.getUrl().trim());
                        HttpURLConnection c = (HttpURLConnection) u.openConnection();
                        c.setRequestMethod("GET");
                        c.setDoOutput(true);
                        c.setConnectTimeout(500);
                        c.connect();
                        int lenghtOfFile = c.getContentLength();
                        if (lenghtOfFile > 100) {
                            FileOutputStream f = new FileOutputStream(new File(DownloadActivity.this.rootDir + Constants.FONDEL_DOWNLOAD, download.getFileName()));
                            InputStream in = c.getInputStream();
                            byte[] buffer = new byte[1024];
                            long total = 0;
                            while (true) {
                                int len1 = in.read(buffer);
                                if (len1 <= 0) {
                                    break;
                                }
                                total += (long) len1;
                                publishProgress(new StringBuilder().append((int) ((100 * total) / ((long) lenghtOfFile))).toString(), download.getName());
                                f.write(buffer, 0, len1);
                            }
                            download.setIsDownload("true");
                            DownloadActivity.this.databaseUtils.updateDownload(download);
                            f.close();
                        }
                    }
                }
                return "YES";
            } catch (Exception e) {
                e.printStackTrace();
                return "NO";
            }
        }

        @Override
        public void onProgressUpdate(String... progress) {
            DownloadActivity.this.mProgressDialog.setProgress(Integer.parseInt(progress[0]));
            DownloadActivity.this.mProgressDialog.setMessage(new StringBuilder(String.valueOf(progress[1])).toString());
        }

        @Override
        public void onPostExecute(String unused) {
            if (unused.equalsIgnoreCase("YES")) {
                DownloadActivity.this.mProgressDialog.dismiss();
                DownloadActivity.this.downloadList.clear();
                DownloadActivity.this.downloadList.addAll(DownloadActivity.this.databaseUtils.getAllDownloadList());
                DownloadActivity.this.listView.setAdapter((ListAdapter) new DownloadAdapter(DownloadActivity.this, DownloadActivity.this.downloadList));
                return;
            }
            DownloadActivity.this.mProgressDialog.dismiss();
            DownloadActivity.this.showDialogDownloaded("Please check your connection", "Connection Error");
        }
    }

    public void checkAndCreateDirectory(String dirName) {
        File new_dir = new File(this.rootDir + dirName);
        if (!new_dir.exists()) {
            new_dir.mkdirs();
        }
    }

    public void showDialogProgress() {
        this.mProgressDialog = new ProgressDialog(this);
        this.mProgressDialog.setMessage("Downloading file...");
        this.mProgressDialog.setIndeterminate(false);
        this.mProgressDialog.setMax(100);
        this.mProgressDialog.setProgressStyle(1);
        this.mProgressDialog.setCancelable(false);
        this.mProgressDialog.show();
    }

    public void showDialogDownloaded(String message, String title) {
        AlertDialog alertDialog = new AlertDialog.Builder(this).create();
        alertDialog.setTitle(title);
        alertDialog.setMessage(message);
        alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alertDialog.show();
    }
}
