package org.AcademyOfIslam.TahajjudSalat.ui.adapter;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.ShowContentActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class DetailStepByStepAdapter extends BaseAdapter {
    private Activity activity;
    private DatabaseUtils databaseUtils;
    private List<Details> detailList;
    private LayoutInflater inflater;
    private boolean isSearch;

    public DetailStepByStepAdapter(Activity activity, List<Details> detailList, boolean isSearch) {
        this.inflater = null;
        this.activity = activity;
        this.detailList = detailList;
        this.isSearch = isSearch;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.databaseUtils = new DatabaseUtils(activity);
    }

    @Override
    public int getCount() {
        try {
            return this.detailList.size();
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
        public ImageView imageRight;
        private LinearLayout layout;
        public TextView textName;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        View vi = convertView;
        if (convertView == null) {
            vi = this.inflater.inflate(R.layout.item_bookmark, (ViewGroup) null);
            holder = new ViewHolder();
            holder.textName = (TextView) vi.findViewById(R.id.tv_name);
            holder.layout = (LinearLayout) vi.findViewById(R.id.layout);
            holder.imageRight = (ImageView) vi.findViewById(R.id.image_right);
            vi.setTag(holder);
        } else {
            holder = (ViewHolder) vi.getTag();
        }
        final Details details = this.detailList.get(position);
        holder.textName.setText(details.getName());
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailStepByStepAdapter.this.activity, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", details.getCategoryId());
                if (DetailStepByStepAdapter.this.isSearch) {
                    List<Details> detailsList = DetailStepByStepAdapter.this.databaseUtils.getDetailListByCategoryId(details.getCategoryId());
                    for (int i = 0; i < detailsList.size(); i++) {
                        Details detail = detailsList.get(i);
                        int detailId = detail.getId();
                        int detailsId = details.getId();
                        if (detailId == detailsId) {
                            intent.putExtra("INDEX", i);
                        }
                    }
                } else {
                    intent.putExtra("INDEX", position);
                }
                DetailStepByStepAdapter.this.activity.startActivity(intent);
            }
        });
        return vi;
    }
}
