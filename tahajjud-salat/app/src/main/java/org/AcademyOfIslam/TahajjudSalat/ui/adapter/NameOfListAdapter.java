package org.AcademyOfIslam.TahajjudSalat.ui.adapter;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.R;
import org.AcademyOfIslam.TahajjudSalat.bean.NameOf;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.SubNameOfBeliverList;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class NameOfListAdapter extends BaseAdapter {
    private Activity activity;
    private Button btnDone;
    private LinearLayout btnEdit;
    private DatabaseUtils databaseUtils;
    private LayoutInflater inflater;
    private boolean isDelete;
    private List<NameOf> nameOfist;

    public NameOfListAdapter(Activity activity, List<NameOf> nameOfist, boolean isDelete, Button btnDone, LinearLayout btnEdit) {
        this.inflater = null;
        this.activity = activity;
        this.nameOfist = nameOfist;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.databaseUtils = new DatabaseUtils(activity);
        this.isDelete = isDelete;
        this.btnDone = btnDone;
        this.btnEdit = btnEdit;
    }

    @Override
    public int getCount() {
        try {
            return this.nameOfist.size();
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
        public Button deleteButton;
        public ImageView imageRight;
        private LinearLayout layout;
        public TextView textName;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        View vi = convertView;
        if (convertView == null) {
            vi = this.inflater.inflate(R.layout.item_bookmark, (ViewGroup) null);
            holder = new ViewHolder();
            holder.textName = (TextView) vi.findViewById(R.id.tv_name);
            holder.layout = (LinearLayout) vi.findViewById(R.id.layout);
            holder.deleteButton = (Button) vi.findViewById(R.id.btn_delete);
            holder.imageRight = (ImageView) vi.findViewById(R.id.image_right);
            vi.setTag(holder);
        } else {
            holder = (ViewHolder) vi.getTag();
        }
        final NameOf nameOf = this.nameOfist.get(position);
        holder.textName.setText(nameOf.getTitle());
        if (this.isDelete) {
            holder.deleteButton.setVisibility(0);
            holder.imageRight.setVisibility(8);
        } else {
            holder.deleteButton.setVisibility(8);
            holder.imageRight.setVisibility(0);
        }
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.deleteButton.getVisibility() != 8) {
                    NameOfListAdapter.this.databaseUtils.deleteNameOfById(nameOf.getId());
                    NameOfListAdapter.this.nameOfist.remove(position);
                    if (NameOfListAdapter.this.nameOfist == null || NameOfListAdapter.this.nameOfist.size() == 0) {
                        NameOfListAdapter.this.btnEdit.setVisibility(0);
                    }
                    NameOfListAdapter.this.notifyDataSetChanged();
                    return;
                }
                Intent intent = new Intent(NameOfListAdapter.this.activity, (Class<?>) SubNameOfBeliverList.class);
                intent.putExtra("IDD", nameOf.getId());
                NameOfListAdapter.this.activity.startActivity(intent);
            }
        });
        holder.deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.deleteButton.getVisibility() != 8) {
                    NameOfListAdapter.this.databaseUtils.deleteNameOfById(nameOf.getId());
                    NameOfListAdapter.this.nameOfist.remove(position);
                    if (NameOfListAdapter.this.nameOfist == null || NameOfListAdapter.this.nameOfist.size() == 0) {
                        NameOfListAdapter.this.btnEdit.setVisibility(0);
                        NameOfListAdapter.this.btnDone.setVisibility(8);
                    }
                    NameOfListAdapter.this.notifyDataSetChanged();
                    return;
                }
                Intent intent = new Intent(NameOfListAdapter.this.activity, (Class<?>) SubNameOfBeliverList.class);
                intent.putExtra("IDD", nameOf.getId());
                NameOfListAdapter.this.activity.startActivity(intent);
            }
        });
        return vi;
    }
}
