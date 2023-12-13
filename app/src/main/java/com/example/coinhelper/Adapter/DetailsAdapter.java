package com.example.coinhelper.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.R;
import java.util.List;

public class DetailsAdapter extends BaseAdapter {
    private Context context;
    private List<Details> detailsList;

    public DetailsAdapter(Context context, List<Details> detailsList) {
        this.context = context;
        this.detailsList = detailsList;
    }

    @Override
    public int getCount() {
        return detailsList.size();
    }

    @Override
    public Object getItem(int position) {
        return detailsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_details, parent, false);

            viewHolder = new ViewHolder();
            viewHolder.dateTextView = convertView.findViewById(R.id.item_details_tv_time);
            viewHolder.operationTextView = convertView.findViewById(R.id.item_details_tv_title);
            viewHolder.moneyTextView = convertView.findViewById(R.id.item_details_tv_money);
            viewHolder.iconImageView = convertView.findViewById(R.id.item_details_iv);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        Details details = detailsList.get(position);

        viewHolder.usernameTextView.setText(details.getUsername());
        viewHolder.dateTextView.setText(details.getDate());
        viewHolder.operationTextView.setText(details.getOperation());
        viewHolder.moneyTextView.setText(String.valueOf(details.getMoney()));
        viewHolder.iconImageView.setImageResource(details.getIcon());
        return convertView;
    }

    private static class ViewHolder {
        TextView usernameTextView;
        TextView dateTextView;
        TextView operationTextView;
        TextView moneyTextView;
        ImageView iconImageView;
    }
}
