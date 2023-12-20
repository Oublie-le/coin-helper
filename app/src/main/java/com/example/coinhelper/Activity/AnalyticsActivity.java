package com.example.coinhelper.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;


import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.Manage.DetailsManage;
import com.example.coinhelper.R;
import com.example.coinhelper.utils.MySesseion;
import com.example.coinhelper.utils.chart.LineChartManager;
import com.github.mikephil.charting.charts.LineChart;

import java.util.List;


public class AnalyticsActivity extends AppCompatActivity {

    private LineChart mLineChart;

    private LineChartManager mChartManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics);
        initView();
    }
    private void initView() {
        mLineChart = findViewById(R.id.line_chart);
        mChartManager = new LineChartManager(mLineChart, "支出", Color.BLUE);
        DetailsManage detailsManage = new DetailsManage(this);
        List<Details> detailsList = detailsManage.getAllDetailsByUsername(MySesseion.USER.getUsername());
        mChartManager.setDescription("收支折线图"); // 设置描述信息
//        mChartManager.setHightLimitLine(80f, "High Limit", Color.RED); // 设置高限制线
//        mChartManager.setLowLimitLine(20, "Low Limit"); // 设置低限制线

        float ymax = -10000,ymin = 100000;
        for(int i = detailsList.size()-1;i>=0;i--){
            Details details = detailsList.get(i);
            if(details.getMoney()<0){
                 mChartManager.addEntry((float) -details.getMoney());
                 ymax = (float) Math.max(ymax,-details.getMoney());
                 ymin = (float) Math.min(ymin,-details.getMoney());

            }
        }
        mChartManager.setYAxis(ymax+100, 0f, 5); // 设置Y轴范围和刻度数量
        mLineChart.invalidate(); // 最后更新图表

    }


}