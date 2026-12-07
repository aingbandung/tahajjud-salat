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
import org.AcademyOfIslam.TahajjudSalat.bean.Category;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.ShowContentActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class CategoryAdapter extends BaseAdapter {
    private Activity activity;
    private List<Category> categoryList;
    private DatabaseUtils databaseUtils;
    private LayoutInflater inflater;

    public CategoryAdapter(Activity activity, List<Category> categoryList) {
        this.inflater = null;
        this.activity = activity;
        this.categoryList = categoryList;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.databaseUtils = new DatabaseUtils(activity);
    }

    @Override
    public int getCount() {
        try {
            return this.categoryList.size();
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
    public View getView(int position, View convertView, ViewGroup parent) {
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
        final Category category = this.categoryList.get(position);
        holder.textName.setText(category.getName());
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CategoryAdapter.this.activity, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", category.getId());
                intent.putExtra("INDEX", 0);
                CategoryAdapter.this.activity.startActivity(intent);
            }
        });
        return vi;
    }
}
