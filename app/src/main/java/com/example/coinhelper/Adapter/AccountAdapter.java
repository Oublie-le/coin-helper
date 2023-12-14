package com.example.coinhelper.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.coinhelper.R;
import com.example.coinhelper.Bean.AccountBean;

import java.util.Calendar;
import java.util.List;

/**
 * @author:0.2℃
 * @date： 2021-07-14 21:45
 * @Description ：
 */

public class AccountAdapter extends BaseAdapter {
    Context context;
    List<AccountBean> mDatas;
    // 加载布局
    LayoutInflater inflater;
    int year , month , day;

    public AccountAdapter(Context context, List<AccountBean> mDatas) {
        this.context = context;
        this.mDatas = mDatas;
        // 在适配器加载完成之后立刻加载布局
        inflater = LayoutInflater.from(context);
        Calendar calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH) + 1;
        day = calendar.get(Calendar.DAY_OF_MONTH);
    }

    @Override
    public int getCount() {
        return mDatas.size();
    }

    @Override
    public Object getItem(int position) {
        return mDatas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder = null;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_details , parent , false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        }else{
            /**
             * 不管是if还是else，我们都对holder进行初始化
             * holder的作用就是convertView当中的一些控件统一管理
             */
            holder = (ViewHolder) convertView.getTag();
        }
        AccountBean bean = mDatas.get(position);
        holder.typeIv.setImageResource(bean.getsImageId());
        holder.typeTv.setText(bean.getTypeName());
        holder.beizhuTv.setText(bean.getBeizhu());
        holder.moneyTv.setText("￥ " + bean.getMoney());
        if (bean.getYear() == year && bean.getMonth() == month && bean.getDay() == day) {
            String[] timeArray = bean.getTime().split(" ");
            if(timeArray.length>1) {
                String time = timeArray[1];
                holder.timeTv.setText("今天 " + time);
            }else {
                holder.timeTv.setText("今天 " + bean.getTime());
            }
        }else{
            holder.timeTv.setText(bean.getTime());
        }
        return convertView;
    }
    class ViewHolder{
        ImageView typeIv;
        TextView typeTv , beizhuTv , timeTv , moneyTv;
        public ViewHolder(@NonNull View view){
            typeIv = view.findViewById(R.id.item_details_iv);
            typeTv = view.findViewById(R.id.item_details_tv_title);
            beizhuTv = view.findViewById(R.id.item_details_tv_beizhu);
            timeTv = view.findViewById(R.id.item_details_tv_time);
            moneyTv = view.findViewById(R.id.item_details_tv_money);
        }
    }
}
