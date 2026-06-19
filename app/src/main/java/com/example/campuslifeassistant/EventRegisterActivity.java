package com.example.campuslifeassistant;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * EventRegisterActivity: 活动报名页面
 * 用户可以填写报名信息并查看报名历史
 */
public class EventRegisterActivity extends AppCompatActivity {

    private EditText etName, etClass, etPhone, etEventName, etNotes;
    private Spinner spinnerEventType;
    private Button btnSubmit, btnClear;
    private TextView tvRegisterResult, tvEmptyHistory;
    private ListView lvRegisterHistory;
    private DataManager dataManager;
    private List<Map<String, String>> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_register);

        dataManager = new DataManager(this);
        initViews();
        setupSpinner();
        loadRegisterHistory();
        setupListeners();
    }

    /**
     * 初始化UI组件
     */
    private void initViews() {
        etName = findViewById(R.id.et_register_name);
        etClass = findViewById(R.id.et_register_class);
        etPhone = findViewById(R.id.et_register_phone);
        etEventName = findViewById(R.id.et_event_name);
        etNotes = findViewById(R.id.et_notes);
        spinnerEventType = findViewById(R.id.spinner_event_type);
        btnSubmit = findViewById(R.id.btn_submit_register);
        btnClear = findViewById(R.id.btn_clear_register);
        tvRegisterResult = findViewById(R.id.tv_register_result);
        lvRegisterHistory = findViewById(R.id.lv_register_history);
        tvEmptyHistory = findViewById(R.id.tv_empty_history);

        // 返回按钮
        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    /**
     * 设置Spinner选项
     */
    private void setupSpinner() {
        String[] eventTypes = {"文艺活动", "体育赛事", "学术讲座", "志愿服务", "社团活动"};
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, eventTypes
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEventType.setAdapter(adapter);
    }

    /**
     * 加载报名历史
     */
    private void loadRegisterHistory() {
        historyList = new ArrayList<>();
        String historyText = dataManager.getEventHistory();

        if (!historyText.equals("暂无报名记录")) {
            String[] records = historyText.split("\n");
            for (String record : records) {
                if (!record.isEmpty()) {
                    Map<String, String> map = new HashMap<>();
                    map.put("history", record);
                    historyList.add(map);
                }
            }
        }

        updateHistoryDisplay();
    }

    /**
     * 更新历史显示
     */
    private void updateHistoryDisplay() {
        if (historyList.isEmpty()) {
            tvEmptyHistory.setVisibility(TextView.VISIBLE);
            lvRegisterHistory.setVisibility(ListView.GONE);
        } else {
            tvEmptyHistory.setVisibility(TextView.GONE);
            lvRegisterHistory.setVisibility(ListView.VISIBLE);
            
            SimpleAdapter adapter = new SimpleAdapter(
                    this,
                    historyList,
                    android.R.layout.simple_list_item_1,
                    new String[]{"history"},
                    new int[]{android.R.id.text1}
            );
            lvRegisterHistory.setAdapter(adapter);
        }
    }

    /**
     * 设置按钮监听
     */
    private void setupListeners() {
        btnSubmit.setOnClickListener(v -> submitRegistration());
        btnClear.setOnClickListener(v -> clearForm());
    }

    /**
     * 提交报名
     */
    private void submitRegistration() {
        String name = etName.getText().toString().trim();
        String className = etClass.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String eventType = spinnerEventType.getSelectedItem().toString();
        String eventName = etEventName.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        if (name.isEmpty() || className.isEmpty() || phone.isEmpty() || eventName.isEmpty()) {
            Toast.makeText(this, "请填写所有必填项", Toast.LENGTH_SHORT).show();
            return;
        }

        // 保存报名记录
        dataManager.saveEventRegistration(name, className, phone, eventType, eventName, notes);

        // 显示报名结果
        String result = String.format(
                "报名成功!\n\n姓名: %s\n班级: %s\n电话: %s\n活动类型: %s\n活动名称: %s\n备注: %s",
                name, className, phone, eventType, eventName, notes
        );
        tvRegisterResult.setText(result);

        // 刷新历史
        loadRegisterHistory();

        Toast.makeText(this, "报名成功", Toast.LENGTH_SHORT).show();
    }

    /**
     * 清空表单
     */
    private void clearForm() {
        etName.setText("");
        etClass.setText("");
        etPhone.setText("");
        etEventName.setText("");
        etNotes.setText("");
        spinnerEventType.setSelection(0);
        Toast.makeText(this, "表单已清空", Toast.LENGTH_SHORT).show();
    }
}
