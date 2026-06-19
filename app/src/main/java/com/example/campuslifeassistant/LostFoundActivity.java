package com.example.campuslifeassistant;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SimpleAdapter;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LostFoundActivity: 失物招领页面
 * 支持发布和查看失物招领信息
 */
public class LostFoundActivity extends AppCompatActivity {

    private ScrollView svPublishMode;
    private LinearLayout llViewMode;
    private Button btnPublish, btnView;
    private EditText etItemName, etLostLocation, etItemDescription, etContactPhone;
    private EditText etSearchItem;
    private Button btnPublishItem, btnSearchItem;
    private ListView lvLostItems;
    private LinearLayout llEmptyItems;
    private DataManager dataManager;
    private List<Map<String, String>> lostItemsList;
    private SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lost_found);

        dataManager = new DataManager(this);
        initViews();
        loadLostItems();
        setupListeners();
    }

    /**
     * 初始化UI组件
     */
    private void initViews() {
        // 根布局组件
        btnPublish = findViewById(R.id.btn_publish);
        btnView = findViewById(R.id.btn_view);
        svPublishMode = findViewById(R.id.sv_publish_mode);
        llViewMode = findViewById(R.id.ll_view_mode);

        // 发布模式组件
        etItemName = findViewById(R.id.et_item_name);
        etLostLocation = findViewById(R.id.et_lost_location);
        etItemDescription = findViewById(R.id.et_item_description);
        etContactPhone = findViewById(R.id.et_contact_phone);
        btnPublishItem = findViewById(R.id.btn_publish_item);

        // 查看模式组件
        etSearchItem = findViewById(R.id.et_search_item);
        btnSearchItem = findViewById(R.id.btn_search_item);
        lvLostItems = findViewById(R.id.lv_lost_items);
        llEmptyItems = findViewById(R.id.ll_empty_items);

        // 返回按钮
        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    /**
     * 加载失物招领信息
     */
    private void loadLostItems() {
        lostItemsList = new ArrayList<>();
        String itemsText = dataManager.getLostItems();

        if (!itemsText.equals("暂无失物招领")) {
            String[] items = itemsText.split("\n");
            for (String item : items) {
                if (!item.isEmpty()) {
                    Map<String, String> map = new HashMap<>();
                    map.put("item", item);
                    lostItemsList.add(map);
                }
            }
        }

        updateLostItemsDisplay();
    }

    /**
     * 更新失物招领显示
     */
    private void updateLostItemsDisplay() {
        if (lostItemsList.isEmpty()) {
            llEmptyItems.setVisibility(LinearLayout.VISIBLE);
            lvLostItems.setVisibility(ListView.GONE);
        } else {
            llEmptyItems.setVisibility(LinearLayout.GONE);
            lvLostItems.setVisibility(ListView.VISIBLE);
            
            adapter = new SimpleAdapter(
                    this,
                    lostItemsList,
                    android.R.layout.simple_list_item_1,
                    new String[]{"item"},
                    new int[]{android.R.id.text1}
            );
            lvLostItems.setAdapter(adapter);
        }
    }

    /**
     * 设置监听器
     */
    private void setupListeners() {
        // 切换模式按钮
        btnPublish.setOnClickListener(v -> switchToPublishMode());
        btnView.setOnClickListener(v -> switchToViewMode());

        // 发布按钮
        btnPublishItem.setOnClickListener(v -> publishLostItem());

        // 搜索按钮
        btnSearchItem.setOnClickListener(v -> searchLostItems());
    }

    /**
     * 切换到发布模式
     */
    private void switchToPublishMode() {
        svPublishMode.setVisibility(ScrollView.VISIBLE);
        llViewMode.setVisibility(LinearLayout.GONE);
        btnPublish.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
        btnPublish.setTextColor(getResources().getColor(android.R.color.white));
        btnView.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        btnView.setTextColor(getResources().getColor(android.R.color.darker_gray));
    }

    /**
     * 切换到查看模式
     */
    private void switchToViewMode() {
        svPublishMode.setVisibility(ScrollView.GONE);
        llViewMode.setVisibility(LinearLayout.VISIBLE);
        btnView.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
        btnView.setTextColor(getResources().getColor(android.R.color.white));
        btnPublish.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        btnPublish.setTextColor(getResources().getColor(android.R.color.darker_gray));
    }

    /**
     * 发布失物招领
     */
    private void publishLostItem() {
        String itemName = etItemName.getText().toString().trim();
        String location = etLostLocation.getText().toString().trim();
        String description = etItemDescription.getText().toString().trim();
        String phone = etContactPhone.getText().toString().trim();

        if (itemName.isEmpty() || location.isEmpty() || description.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "请填写所有信息", Toast.LENGTH_SHORT).show();
            return;
        }

        // 保存失物招领
        dataManager.saveLostItem(itemName, location, description, phone);

        // 清空表单
        etItemName.setText("");
        etLostLocation.setText("");
        etItemDescription.setText("");
        etContactPhone.setText("");

        // 刷新列表
        loadLostItems();

        Toast.makeText(this, "发布成功", Toast.LENGTH_SHORT).show();
    }

    /**
     * 搜索失物招领
     */
    private void searchLostItems() {
        String keyword = etSearchItem.getText().toString().trim().toLowerCase();

        if (keyword.isEmpty()) {
            loadLostItems();
            return;
        }

        List<Map<String, String>> filteredList = new ArrayList<>();
        for (Map<String, String> item : lostItemsList) {
            if (item.get("item").toLowerCase().contains(keyword)) {
                filteredList.add(item);
            }
        }

        if (filteredList.isEmpty()) {
            llEmptyItems.setVisibility(LinearLayout.VISIBLE);
            lvLostItems.setVisibility(ListView.GONE);
        } else {
            llEmptyItems.setVisibility(LinearLayout.GONE);
            lvLostItems.setVisibility(ListView.VISIBLE);
            
            SimpleAdapter adapter = new SimpleAdapter(
                    this,
                    filteredList,
                    android.R.layout.simple_list_item_1,
                    new String[]{"item"},
                    new int[]{android.R.id.text1}
            );
            lvLostItems.setAdapter(adapter);
        }
    }
}
