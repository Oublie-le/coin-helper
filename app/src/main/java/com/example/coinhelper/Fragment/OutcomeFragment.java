package com.example.coinhelper.Fragment;

import android.content.Intent;
import android.inputmethodservice.KeyboardView;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.coinhelper.Adapter.TypeAdapter;
import com.example.coinhelper.Bean.Type;
import com.example.coinhelper.R;
import com.example.coinhelper.db.TypeDBHelper;
import com.example.coinhelper.utils.KeyBoardUtils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link OutcomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class OutcomeFragment extends Fragment implements View.OnClickListener{

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    TextView typeTv , beizhu , timeTv;
    private Handler handler = new Handler();
    private TextView liveTimeText;
    KeyboardView keyboardView;
    EditText moneyEt;
    ImageView typeIv;
    GridView typeGv;
    public OutcomeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment OutcomeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static OutcomeFragment newInstance(String param1, String param2) {
        OutcomeFragment fragment = new OutcomeFragment();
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
        View view = inflater.inflate(R.layout.fragment_outcome, container, false);
        GridView TypeGridView = view.findViewById(R.id.frag_record_gv);
        TypeDBHelper typeDBHelper=new TypeDBHelper(requireContext());
        List<Type> typeList =  typeDBHelper.getTypesByKind(0);
        TypeAdapter typeAdapter = new TypeAdapter(requireContext(),typeList);
        TypeGridView.setAdapter(typeAdapter);
        liveTimeText = view.findViewById(R.id.frag_record_tv_time);
        startUpdatingTime();
        initView(view);
        return view;
    }
    /*获取当前时间*/
    private void startUpdatingTime() {
        // 每隔一秒更新一次时间
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                updateTime();
                handler.postDelayed(this, 1000); // 每秒更新一次
            }
        }, 1000); // 初始延迟 1 秒开始执行
    }

    private void updateTime() {
        // 获取当前时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm", Locale.getDefault());
        String currentTime = sdf.format(new Date());

        // 更新 TextView 显示的时间
        liveTimeText.setText(currentTime);
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null); // 停止更新时间
    }
    private void initView(View view) {
        keyboardView = (KeyboardView)(view).findViewById(R.id.frag_record_keyboard);
        moneyEt = view.findViewById(R.id.frag_record_et_money);
        typeIv = view.findViewById(R.id.frag_record_iv);
        typeGv = view.findViewById(R.id.frag_record_gv);
        typeTv = view.findViewById(R.id.frag_record_tv_type);
        beizhu = view.findViewById(R.id.frag_record_tv_beizhu);
        timeTv = view.findViewById(R.id.frag_record_tv_time);
        beizhu.setOnClickListener(this);
        timeTv.setOnClickListener(this);



        // 让自定义的键盘显示出来
        KeyBoardUtils keyBoardUtils = new KeyBoardUtils(keyboardView, moneyEt);
        keyBoardUtils.showKeyboard();
        // 设置接口，监听确定键盘被点击
        keyBoardUtils.setOnEnsureListener(new KeyBoardUtils.OnEnsureListener() {
            @Override
            public void onEnsure() {
                // 获取输入钱数
                String moneyStr = moneyEt.getText().toString();
                if (TextUtils.isEmpty(moneyStr) ) {
                    //getActivity().finish();
                    //这里不在默认结束本层会话，而是添加提示
                    Toast.makeText(getActivity(), "金额不能为空", Toast.LENGTH_LONG).show();
                    return;
                }else {
                    String regex = "[0]+";
                    Pattern pattern = Pattern.compile(regex);
                    Matcher matcher = pattern.matcher(moneyStr);
                    if(matcher.matches()){
                        Toast.makeText(getActivity(), "金额不能为0", Toast.LENGTH_LONG).show();
                        return;
                    }
                }
                float money = Float.parseFloat(moneyStr);
                // 返回上一级
                getActivity().finish();
            }
        });
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.frag_record_tv_time) {
            showTimeDialog();
        } else if (id == R.id.frag_record_tv_beizhu) {
            showDialog();
        }
    }

    private void showDialog() {

    }

    private void showTimeDialog() {

    }
}