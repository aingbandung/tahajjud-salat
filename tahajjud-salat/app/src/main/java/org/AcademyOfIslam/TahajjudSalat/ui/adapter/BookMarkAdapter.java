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
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.ui.tahajjud.ShowContentActivity;
import org.AcademyOfIslam.TahajjudSalat.utils.DatabaseUtils;


public class BookMarkAdapter extends BaseAdapter {
    private Activity activity;
    private Button btnDone;
    private Button btnEdit;
    private DatabaseUtils databaseUtils;
    private List<Details> detailList;
    private LayoutInflater inflater;
    private boolean isDelete;

    public BookMarkAdapter(Activity activity, List<Details> detailList, boolean isDelete, Button btnDone, Button btnEdit) {
        this.inflater = null;
        this.activity = activity;
        this.detailList = detailList;
        this.inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        this.isDelete = isDelete;
        this.databaseUtils = new DatabaseUtils(activity);
        this.btnDone = btnDone;
        this.btnEdit = btnEdit;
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
        final Details details = this.detailList.get(position);
        holder.textName.setText(details.getName());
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
                    BookMarkAdapter.this.databaseUtils.deleteBookMark(details);
                    BookMarkAdapter.this.detailList.remove(position);
                    if (BookMarkAdapter.this.detailList == null || BookMarkAdapter.this.detailList.size() == 0) {
                        BookMarkAdapter.this.btnDone.setVisibility(8);
                        BookMarkAdapter.this.btnEdit.setVisibility(8);
                    }
                    BookMarkAdapter.this.notifyDataSetChanged();
                    return;
                }
                Intent intent = new Intent(BookMarkAdapter.this.activity, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", details.getCategoryId());
                List<Details> detailsList = BookMarkAdapter.this.databaseUtils.getDetailListByCategoryId(details.getCategoryId());
                for (int i = 0; i < detailsList.size(); i++) {
                    Details detail = detailsList.get(i);
                    int detailId = detail.getId();
                    int detailsId = details.getId();
                    if (detailId == detailsId) {
                        intent.putExtra("INDEX", i);
                    }
                }
                BookMarkAdapter.this.activity.startActivity(intent);
            }
        });
        holder.deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.deleteButton.getVisibility() != 8) {
                    BookMarkAdapter.this.databaseUtils.deleteBookMark(details);
                    BookMarkAdapter.this.detailList.remove(position);
                    if (BookMarkAdapter.this.detailList == null || BookMarkAdapter.this.detailList.size() == 0) {
                        BookMarkAdapter.this.btnDone.setVisibility(8);
                        BookMarkAdapter.this.btnEdit.setVisibility(8);
                    }
                    BookMarkAdapter.this.notifyDataSetChanged();
                    return;
                }
                Intent intent = new Intent(BookMarkAdapter.this.activity, (Class<?>) ShowContentActivity.class);
                intent.putExtra("DETAIL_ID", details.getCategoryId());
                List<Details> detailsList = BookMarkAdapter.this.databaseUtils.getDetailListByCategoryId(details.getCategoryId());
                for (int i = 0; i < detailsList.size(); i++) {
                    Details detail = detailsList.get(i);
                    int detailId = detail.getId();
                    int detailsId = details.getId();
                    if (detailId == detailsId) {
                        intent.putExtra("INDEX", i);
                    }
                }
                BookMarkAdapter.this.activity.startActivity(intent);
            }
        });
        return vi;
    }
}
