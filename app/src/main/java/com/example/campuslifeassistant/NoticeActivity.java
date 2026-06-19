package com.example.campuslifeassistant;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * NoticeActivity: 校园通知页面
 * 显示校园公告和资讯列表
 */
public class NoticeActivity extends AppCompatActivity {

    private ListView lvNoticeList;
    private List<Map<String, String>> noticeDataList;
    private SimpleAdapter adapter;
    private LinearLayout llEmptyState;
    private TextView tvNoticeCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice);

        initViews();
        loadNoticeData();
        setupAdapter();
        setupListeners();
    }

    /**
     * 初始化UI组件
     */
    private void initViews() {
        lvNoticeList = findViewById(R.id.lv_notice_list);
        llEmptyState = findViewById(R.id.ll_empty_state);
        tvNoticeCount = findViewById(R.id.tv_notice_count);

        // 返回按钮
        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    /**
     * 从JSON加载通知数据
     */
    private void loadNoticeData() {
        noticeDataList = new ArrayList<>();
        List<Map<String, String>> dataList = JsonHelper.parseCampusData(this);

        // 过滤通知类型的数据
        for (Map<String, String> item : dataList) {
            if ("notice".equals(item.get("type")) || "course".equals(item.get("type"))) {
                noticeDataList.add(item);
            }
        }

        tvNoticeCount.setText("(" + noticeDataList.size() + ")");

        if (noticeDataList.isEmpty()) {
            llEmptyState.setVisibility(LinearLayout.VISIBLE);
            lvNoticeList.setVisibility(ListView.GONE);
        } else {
            llEmptyState.setVisibility(LinearLayout.GONE);
            lvNoticeList.setVisibility(ListView.VISIBLE);
        }
    }

    /**
     * 设置列表适配器
     */
    private void setupAdapter() {
        String[] from = {"title", "time", "location"};
        int[] to = {android.R.id.text1, android.R.id.text2, android.R.id.text3};

        // 创建包含展示内容的List
        List<Map<String, String>> displayList = new ArrayList<>();
        for (Map<String, String> item : noticeDataList) {
            Map<String, String> map = new HashMap<>();
            map.put("title", "标题: " + item.get("title"));
            map.put("time", "时间: " + item.get("time"));
            map.put("location", "地点: " + item.get("location"));
            displayList.add(map);
        }

        adapter = new SimpleAdapter(
                this,
                displayList,
                android.R.layout.simple_list_item_2,
                new String[]{"title", "time"},
                new int[]{android.R.id.text1, android.R.id.text2}
        );

        lvNoticeList.setAdapter(adapter);
    }

    /**
     * 设置列表项点击监听
     */
    private void setupListeners() {
        lvNoticeList.setOnItemClickListener((parent, view, position, id) -> {
            Map<String, String> selectedItem = noticeDataList.get(position);
            String title = selectedItem.get("title");
            String content = selectedItem.get("content");
            String location = selectedItem.get("location");
            String time = selectedItem.get("time");

            String detailMessage = String.format(
                    "标题: %s\n\n时间: %s\n地点: %s\n\n详情:\n%s",
                    title, time, location, content
            );

            Toast.makeText(this, "已查看: " + title, Toast.LENGTH_SHORT).show();
        });
    }
}
