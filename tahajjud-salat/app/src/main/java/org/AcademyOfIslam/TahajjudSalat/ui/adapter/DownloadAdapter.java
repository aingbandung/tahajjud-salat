package org.AcademyOfIslam.TahajjudSalat.ui.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.utils.CommonUtils;
import org.AcademyOfIslam.TahajjudSalat.utils.Constants;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class DownloadAdapter extends BaseAdapter {
    private Activity activity;
    private Download currentDownload;
    private DatabaseUtils databaseUtils;
    private List<Download> dowloadList;
    private LayoutInflater inflater;
    private ImageView isDownload;
    private ProgressDialog mProgressDialog;
    File rootDir = Environment.getExternalStorageDirectory();

    public DownloadAdapter(Activity activity, List<Download> downloadList) {
        this.inflater = null;
        this.activity = activity;
        this.dowloadList = downloadList;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.databaseUtils = new DatabaseUtils(activity);
    }

    @Override
    public int getCount() {
        try {
            return this.dowloadList.size();
        } catch (NullPointerException e) {
            return 0;
        }
    }

    @Override
    public Object getItem(int position) {
        return Integer.valueOf(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public static class ViewHolder {
        public ImageView isDownload;
        private LinearLayout layout;
        public TextView textName;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        View vi = convertView;
        if (convertView == null) {
            vi = this.inflater.inflate(R.layout.item_download, (ViewGroup) null);
            holder = new ViewHolder();
            holder.textName = (TextView) vi.findViewById(R.id.tv_name);
            holder.isDownload = (ImageView) vi.findViewById(R.id.is_download);
            holder.layout = (LinearLayout) vi.findViewById(R.id.layout);
            vi.setTag(holder);
        } else {
            holder = (ViewHolder) vi.getTag();
        }
        final Download download = this.dowloadList.get(position);
        if (!"true".equalsIgnoreCase(download.getIsDownload())) {
            holder.isDownload.setVisibility(8);
        }
        holder.textName.setText(download.getName());
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!"true".equalsIgnoreCase(download.getIsDownload())) {
                    DownloadAdapter.this.currentDownload = download;
                    DownloadAdapter.this.isDownload = holder.isDownload;
                    DownloadAdapter.this.currentDownload.setFileName(CommonUtils.getFileNameByUrl(download.getUrl().trim()));
                    DownloadAdapter.this.checkAndCreateDirectory(Constants.FONDEL_DOWNLOAD);
                    new DownloadFileAsync(DownloadAdapter.this, null).execute(download.getUrl().trim(), download.getName());
                    return;
                }
                DownloadAdapter.this.showDialogDownloaded("The MP3 already downloaded", "Salat of Tahajjud");
            }
        });
        return vi;
    }

    public void showDialogDownloaded(String message, String title) {
        AlertDialog alertDialog = new AlertDialog.Builder(this.activity).create();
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

    private class DownloadFileAsync extends AsyncTask<String, String, String> {
        private DownloadFileAsync() {
        }

        /* synthetic */ DownloadFileAsync(DownloadAdapter downloadAdapter, DownloadFileAsync downloadFileAsync) {
            this();
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            DownloadAdapter.this.showDialogProgress();
        }

        @Override
        public String doInBackground(String... aurl) {
            try {
                Log.d("LOGGERR", aurl[0]);
                URL u = new URL(aurl[0].trim());
                HttpURLConnection c = (HttpURLConnection) u.openConnection();
                c.setRequestMethod("GET");
                c.setDoOutput(true);
                c.setConnectTimeout(500);
                c.connect();
                int lenghtOfFile = c.getContentLength();
                if (lenghtOfFile < 100) {
                    return "NO";
                }
                FileOutputStream f = new FileOutputStream(new File(DownloadAdapter.this.rootDir + Constants.FONDEL_DOWNLOAD, DownloadAdapter.this.currentDownload.getFileName()));
                InputStream in = c.getInputStream();
                byte[] buffer = new byte[1024];
                long total = 0;
                while (true) {
                    int len1 = in.read(buffer);
                    if (len1 <= 0) {
                        DownloadAdapter.this.currentDownload.setIsDownload("true");
                        DownloadAdapter.this.databaseUtils.updateDownload(DownloadAdapter.this.currentDownload);
                        f.close();
                        return "YES";
                    }
                    total += (long) len1;
                    publishProgress(new StringBuilder().append((int) ((100 * total) / ((long) lenghtOfFile))).toString(), aurl[1]);
                    f.write(buffer, 0, len1);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "NO";
            }
        }

        @Override
        public void onProgressUpdate(String... progress) {
            DownloadAdapter.this.mProgressDialog.setProgress(Integer.parseInt(progress[0]));
            DownloadAdapter.this.mProgressDialog.setMessage(new StringBuilder(String.valueOf(progress[1])).toString());
        }

        @Override
        public void onPostExecute(String unused) {
            if (unused.equalsIgnoreCase("YES")) {
                DownloadAdapter.this.mProgressDialog.dismiss();
                DownloadAdapter.this.isDownload.setVisibility(0);
            } else {
                DownloadAdapter.this.mProgressDialog.dismiss();
                DownloadAdapter.this.showDialogDownloaded("Please check your connection", "Connection Error");
            }
        }
    }

    public void checkAndCreateDirectory(String dirName) {
        File new_dir = new File(this.rootDir + dirName);
        if (!new_dir.exists()) {
            new_dir.mkdirs();
        }
    }

    public void showDialogProgress() {
        this.mProgressDialog = new ProgressDialog(this.activity);
        this.mProgressDialog.setMessage("Downloading file...");
        this.mProgressDialog.setIndeterminate(false);
        this.mProgressDialog.setMax(100);
        this.mProgressDialog.setProgressStyle(1);
        this.mProgressDialog.setCancelable(false);
        this.mProgressDialog.show();
    }
}
