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
import org.AcademyOfIslam.TahajjudSalat.bean.SubNameOf;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.EditNameOfBeliver;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class SubNameOfListAdapter extends BaseAdapter {
    private Activity activity;
    private Button btnDone;
    private LinearLayout btnEdit;
    private DatabaseUtils databaseUtils;
    private LayoutInflater inflater;
    private boolean isDelete;
    private List<SubNameOf> subNameOfist;

    public SubNameOfListAdapter(Activity activity, List<SubNameOf> subNameOfist, boolean isDelete, Button btnDone, LinearLayout btnEdit) {
        this.inflater = null;
        this.activity = activity;
        this.subNameOfist = subNameOfist;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.databaseUtils = new DatabaseUtils(activity);
        this.isDelete = isDelete;
        this.btnDone = btnDone;
        this.btnEdit = btnEdit;
    }

    @Override
    public int getCount() {
        try {
            return this.subNameOfist.size();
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
        final SubNameOf subnameOf = this.subNameOfist.get(position);
        holder.textName.setText(subnameOf.getTitle());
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
                    SubNameOfListAdapter.this.databaseUtils.deleteSubNamOfById(subnameOf.getId());
                    SubNameOfListAdapter.this.subNameOfist.remove(position);
                    if (SubNameOfListAdapter.this.subNameOfist == null || SubNameOfListAdapter.this.subNameOfist.size() == 0) {
                        SubNameOfListAdapter.this.btnEdit.setVisibility(0);
                    }
                    SubNameOfListAdapter.this.notifyDataSetChanged();
                    return;
                }
                Intent intent = new Intent(SubNameOfListAdapter.this.activity, (Class<?>) EditNameOfBeliver.class);
                intent.putExtra("SubID", subnameOf.getId());
                SubNameOfListAdapter.this.activity.startActivity(intent);
            }
        });
        return vi;
    }
}
