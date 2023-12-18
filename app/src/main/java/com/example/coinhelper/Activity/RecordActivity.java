package com.example.coinhelper.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.View;

import com.example.coinhelper.Adapter.RecordPageAdapter;
import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.Fragment.IncomeFragment;
import com.example.coinhelper.Fragment.OutcomeFragment;
import com.example.coinhelper.R;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class RecordActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record);
        // 1、初始化控件
        init();
        // 2、设置ViewPage加载页面
        initPage();
    }

    private void initPage() {
        // 初始化
        List<Fragment> fragmentList = new ArrayList<>();
        // 创建收入和支出页面，放入数据源当中
        OutcomeFragment outcomeFragment = new OutcomeFragment();
        IncomeFragment incomeFragment = new IncomeFragment();
        fragmentList.add(outcomeFragment);
        fragmentList.add(incomeFragment);

        // 创建适配器
        RecordPageAdapter adapter = new RecordPageAdapter(getSupportFragmentManager(), fragmentList);
        // 配置适配器
        viewPager.setAdapter(adapter);
        // 将TabLayout和ViewPage进行关联
        tabLayout.setupWithViewPager(viewPager);

       Details details = (Details) getIntent().getParcelableExtra("ListString");
        if (details != null) {
            System.out.println("参数为"+details.toString());
            if (details.getMoney() < 0) {
                outcomeFragment.setAccountBeanBean(details);
            } else {
                incomeFragment.setAccountBeanBean(details);
                tabLayout.getTabAt(1).select();
                viewPager.setCurrentItem(1);
            }
        }
    }

    /**
     * 初始化控件
     */
    private void init() {
        tabLayout = findViewById(R.id.record_tabs);
        viewPager = findViewById(R.id.record_vp);
    }

    /**
     * 点击事件
     */
    public void onClick(View v) {
        if (v.getId() == R.id.record_iv_back) {
            finish();
        }
    }
}
