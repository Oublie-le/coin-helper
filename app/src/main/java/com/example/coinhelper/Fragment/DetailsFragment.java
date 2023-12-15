package com.example.coinhelper.Fragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.se.omapi.Session;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.coinhelper.Activity.RecordActivity;
import com.example.coinhelper.Activity.SearchActivity;
import com.example.coinhelper.Adapter.DetailsAdapter;
import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.Manage.DetailsManage;
import com.example.coinhelper.R;
import com.example.coinhelper.utils.MySesseion;
import com.example.coinhelper.utils.MySharedViewModel;
import com.example.coinhelper.utils.SlideDeleteCancelListView;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DetailsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DetailsFragment extends Fragment implements View.OnClickListener{


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private DetailsAdapter detailsAdapter;
    private SlideDeleteCancelListView mListView = null;

    ListView todayLv;
    // 声明数据源
    ImageView searchIv;
    ImageButton btn_edit;
    //    List<AccountBean> mDatas;
//    AccountAdapter adapter;
    int year, month, day;
    View headerView = null;
    // 头布局相关控件
    TextView topOutTv, topInTv, topbudgetTv, topConTv;
    ImageView topShowIv;
    List<Details> detailsList;

    int MENU_UPDATE = 0;
    int MENU_DELETE = 1;

    public DetailsFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment DetailsFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static DetailsFragment newInstance(String param1, String param2) {
        DetailsFragment fragment = new DetailsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_details, container, false);


        return view;
//        return inflater.inflate(R.layout.fragment_details, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // 在这里设置监听器
        initView(view);
        initTime();
        addLVHeaderView();
        setLVLongClickListener();
//        setSlideDeleteListener(view);
        // 其他相关的设置监听器的操作

    }

    private void initView(View view) {

        todayLv = view.findViewById(R.id.main_lv);
        btn_edit = view.findViewById(R.id.main_btn_edit);

        searchIv = view.findViewById(R.id.main_iv_search);
        btn_edit.setOnClickListener(this);
        searchIv.setOnClickListener(this);
        //setLVLongClickListener();
        registerForContextMenu(todayLv);
        setScrollListener();
        DetailsManage detailsManage = new DetailsManage(requireContext());
         detailsList = detailsManage.getAllDetailsByUsername(MySesseion.USER.getUsername());
         detailsAdapter = new DetailsAdapter(requireContext(),detailsList);
        // 假设您有一个名为 detailsAdapter 的适配器对象
        ListView listViewDetailView = view.findViewById(R.id.main_lv);
        listViewDetailView.setAdapter(detailsAdapter);
        MySesseion.DETAILSADAPTER = detailsAdapter;

    }
    private void addLVHeaderView() {
        // 将布局转换成view 对象
        headerView = getLayoutInflater().inflate(R.layout.item_main_top, null);
        todayLv.addHeaderView(headerView);
        // 初始化控件
        topOutTv = headerView.findViewById(R.id.item_mainlv_top_tv_out);
        topInTv = headerView.findViewById(R.id.item_main_top_tv_in);
        topbudgetTv = headerView.findViewById(R.id.item_mainlv_top_tv_budget);
        topConTv = headerView.findViewById(R.id.item_mainlv_top_tv_day);
//        topShowIv = headerView.findViewById(R.id.item_mainlv_top_iv_hide);

        topbudgetTv.setOnClickListener(this);
        headerView.setOnClickListener(this);
        {

            double sum_in = 0, sum_out = 0, todaySumIn = 0, todaySumOut = 0;

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm");
            for (Details details:detailsList){
                String timeStr = details.getDate();
                LocalDate time = LocalDate.parse(timeStr, formatter); // 转换为LocalDate对象

                LocalDate currentDate = LocalDate.now();
                if (time.getMonth() == currentDate.getMonth() && time.getYear() == currentDate.getYear()) {
                  if(details.getMoney()<0){
                      sum_out+=details.getMoney();
                  }else{
                      sum_in+=details.getMoney();
                  }
                }
                if (time.isEqual(currentDate)) {
                    if(details.getMoney()<0){
                        todaySumOut+=details.getMoney();
                    }else{
                        todaySumIn+=details.getMoney();
                    }
                }
            }
            YearMonth yearMonth = YearMonth.now();
            int daysInMonth = yearMonth.lengthOfMonth();
            double avgDailyExpenditure = sum_out / daysInMonth;

            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            String formattedSumIn = decimalFormat.format(sum_in);
            String formattedSumOut = decimalFormat.format(sum_out);
            String formattedAvgDailyExpenditure = decimalFormat.format(avgDailyExpenditure);
            String formattedTodaySumIn = decimalFormat.format(todaySumIn);
            String formattedTodaySumOut = decimalFormat.format(todaySumOut);

            topOutTv.setText("￥" + formattedSumOut);
            topInTv.setText("￥" + formattedSumIn);
            topbudgetTv.setText("￥" + formattedAvgDailyExpenditure);

// 今天的收入和支出
            topConTv.setText("今日支出￥" + formattedTodaySumOut+" 今日收入￥" + formattedTodaySumIn);


        }

//        topShowIv.setOnClickListener(this);
    }

    private void setScrollListener() {
        //添加滑动事件监听
        todayLv.setOnScrollListener(new AbsListView.OnScrollListener() {

            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                // TODO Auto-generated method stub
                switch (scrollState) {
                    case SCROLL_STATE_FLING:
                        // 用户在手指离开屏幕之前，用力滑动一下，屏幕仍在下滑
                        btn_edit.setVisibility(View.INVISIBLE);
                        break;
                    case SCROLL_STATE_IDLE:
                        //视图已停止滑动"
                        btn_edit.setVisibility(View.VISIBLE);
                        break;
                    case SCROLL_STATE_TOUCH_SCROLL:
                        // "手指没有离开屏幕，视图正在滑动"
                        btn_edit.setVisibility(View.INVISIBLE);
                    default:
                        break;
                }
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

            }
        });
    }
    private void initTime() {
        Calendar calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH) + 1;
        day = calendar.get(Calendar.DAY_OF_MONTH);
    }
    @Override
    public void onClick(@NonNull View v) {
        Intent intent = null;
        System.out.println("监听");
        int id = v.getId();
        if (id == R.id.main_iv_search) {
            System.out.println("查询按钮");
            intent = new Intent(requireContext(), SearchActivity.class);
            startActivity(intent);
        } else if (id == R.id.main_btn_edit) {
            System.out.println("记一笔");
            // 在 DetailsFragment 中的某个方法中
            intent = new Intent(requireContext(), RecordActivity.class);
            startActivity(intent);
        }
//        } else if (id == R.id.main_btn_more) {}
//            MoreDialog moreDialog = new MoreDialog(this);
//            moreDialog.show();
//            moreDialog.setDialogSize();
//        } else if (id == R.id.item_mainlv_top_tv_budget) {
//            showBudgetDialog();
//        } else if (id == R.id.item_mainlv_top_iv_hide) {// 切换TextView明文和密文
//            toggleShow();
//        }
        if (v == headerView) {
            // 头布局被点击了
//            intent = new Intent(this, MonthOrYearCharActivity.class);
  //          startActivity(intent);
        }
    }
    private void setLVLongClickListener() {
        todayLv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { // 表示点击了头布局
                    return false;
                }
                // 注意，position是从1开始的，而集合是从0开始的
                int pos = position - 1;
                Details clickBean = detailsList.get(pos); // 获取点击的位置
                // 弹出提示用户是否删除的对话框
                //showDeleteItemDialog(clickBean);
                System.out.println(clickBean.toString());
                return false;
            }
        });
    }
//    public void setSlideDeleteListener(View view){
//        mListView = (SlideDeleteCancelListView) view.findViewById(R.id.main_lv);
//        mListView.setDelButtonClickListener(new SlideDeleteCancelListView.DelButtonClickListener() {
//            @Override
//            public void onDelClick(int position) {
//                Toast.makeText(requireContext(), "删除：" + position + " : " + detailsAdapter.getItem(position), Toast.LENGTH_SHORT).show();
//                //从列表中移除当前项
//                detailsAdapter.remove(detailsAdapter.getItem(position));
//            }
//        });
//        //设置列表项Item的取消按钮点击监听事件
//        mListView.setCancelButtonClickListener(new SlideDeleteCancelListView.CancelButtonClickListener() {
//            @Override
//            public void onCancelClick(int position) {
//                Toast.makeText(requireContext(), "取消关注：" + position + " : " + detailsAdapter.getItem(position), Toast.LENGTH_SHORT).show();
//            }
//        });
//        //设置列表项Item点击监听事件
//        mListView.setOnItemClickListener(new AdapterView.OnItemClickListener()
//        {
//            @Override
//            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
//            {
//                Toast.makeText(requireContext(), "您点击的是第 " + position + " 项: " + detailsAdapter.getItem(position), Toast.LENGTH_SHORT).show();
//            }
//        });
//
//    }
}