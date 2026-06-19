package com.example.campuslifeassistant;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

/**
 * MainActivity: 主页面
 * 显示APP标题、基本信息输入框、服务按钮等
 */
public class MainActivity extends AppCompatActivity {

    private EditText etName, etClass, etPhone;
    private TextView tvInfoDisplay;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化数据管理器
        dataManager = new DataManager(this);

        // 初始化UI组件
        initViews();

        // 加载已保存的数据
        loadSavedData();

        // 设置按钮监听
        setupButtonListeners();

        // 启动后台服务
        startRemindService();
    }

    /**
     * 初始化UI组件
     */
    private void initViews() {
        etName = findViewById(R.id.et_name);
        etClass = findViewById(R.id.et_class);
        etPhone = findViewById(R.id.et_phone);
        tvInfoDisplay = findViewById(R.id.tv_info_display);
    }

    /**
     * 加载已保存的数据到输入框
     */
    private void loadSavedData() {
        String name = dataManager.getName();
        String className = dataManager.getClassName();
        String phone = dataManager.getPhone();

        if (!name.isEmpty()) {
            etName.setText(name);
            etClass.setText(className);
            etPhone.setText(phone);
            tvInfoDisplay.setText(dataManager.getBasicInfo());
        } else {
            tvInfoDisplay.setText("暂无保存的信息");
        }
    }

    /**
     * 设置按钮监听
     */
    private void setupButtonListeners() {
        // 保存按钮
        Button btnSave = findViewById(R.id.btn_save);
        btnSave.setOnClickListener(v -> saveUserInfo());

        // 查看通知按钮
        Button btnNotice = findViewById(R.id.btn_notice);
        btnNotice.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, NoticeActivity.class)));

        // 报名活动按钮
        Button btnEvent = findViewById(R.id.btn_event);
        btnEvent.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, EventRegisterActivity.class)));

        // 失物招领按钮
        Button btnLostFound = findViewById(R.id.btn_lostfound);
        btnLostFound.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, LostFoundActivity.class)));

        // 个人信息按钮
        Button btnPersonal = findViewById(R.id.btn_personal);
        btnPersonal.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, PersonalInfoActivity.class)));

        // 课程提醒按钮
        Button btnCourse = findViewById(R.id.btn_course);
        btnCourse.setOnClickListener(v -> showCourseReminder());

        // 查询服务按钮
        Button btnService = findViewById(R.id.btn_service);
        btnService.setOnClickListener(v -> Toast.makeText(MainActivity.this, "校医院、图书馆等常用服务已显示在首页", Toast.LENGTH_SHORT).show());
    }

    /**
     * 保存用户基本信息
     */
    private void saveUserInfo() {
        String name = etName.getText().toString().trim();
        String className = etClass.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty() || className.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "请填写所有信息", Toast.LENGTH_SHORT).show();
            return;
        }

        dataManager.saveBasicInfo(name, className, phone);
        tvInfoDisplay.setText(dataManager.getBasicInfo());
        Toast.makeText(this, "保存成功", Toast.LENGTH_SHORT).show();
    }

    /**
     * 显示课程提醒
     */
    private void showCourseReminder() {
        NotificationHelper notificationHelper = new NotificationHelper(this);
        notificationHelper.showCourseNotification(
                "高等数学",
                "周一 10:00-11:30",
                "教室A201"
        );
        Toast.makeText(this, "已发送课程提醒通知", Toast.LENGTH_SHORT).show();
    }

    /**
     * 启动后台提醒服务
     */
    private void startRemindService() {
        Intent serviceIntent = new Intent(this, RemindService.class);
        startService(serviceIntent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
