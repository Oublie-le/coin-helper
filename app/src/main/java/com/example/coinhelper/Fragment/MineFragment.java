package com.example.coinhelper.Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.coinhelper.Activity.LoginActivity;
import com.example.coinhelper.Activity.MainActivity;
import com.example.coinhelper.Activity.NoteActivity;
import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.Manage.DetailsManage;
import com.example.coinhelper.R;
import com.example.coinhelper.utils.ExportUtil;
import com.example.coinhelper.utils.MySesseion;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MineFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MineFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private TextView usernameView;
    private TextView lastLoginView;
    private LinearLayout bianqianView;
    private LinearLayout outputView;

    public MineFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MineFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static MineFragment newInstance(String param1, String param2) {
        MineFragment fragment = new MineFragment();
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
        View view = inflater.inflate(R.layout.fragment_mine, container, false);
        InitView(view);
        // Inflate the layout for this fragment
        return view;
    }
    public void InitView(View view){
        usernameView = view.findViewById(R.id.mine_tv_username);
        lastLoginView = view.findViewById(R.id.fragmentSetting_tv_lastLoginTime);
        usernameView.setText(MySesseion.USER.getUsername());
        lastLoginView.setText(MySesseion.USER.getRegistrationTime());
        bianqianView = view.findViewById(R.id.mine_ll_bianqian);
        outputView = view.findViewById(R.id.output_details);
        bianqianView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(requireContext(), NoteActivity.class));
                //getActivity().getSupportFragmentManager().beginTransaction().remove(MineFragment.this).commit();

            }
        });
        outputView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DetailsManage detailsManage = new DetailsManage(requireContext());
                List<Details> detailsList = detailsManage.getAllDetailsByUsername(MySesseion.USER.getUsername());
                String filePath = "账单.txt";
                boolean flag = ExportUtil.exportToTxt(requireContext(),detailsList,filePath);
                if(flag){
                    Toast.makeText(requireContext(),"导出成功",Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent();
                    intent.setAction(Intent.ACTION_SEND);
                    intent.setType("text/plain"); // 设置文件类型为纯文本文件 (txt)
                    intent.putExtra(Intent.EXTRA_STREAM, filePath); // 设置文件路径为Uri
                    startActivity(intent); // 启动分享意图
                }else{
                    Toast.makeText(requireContext(),"导出失败",Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

}