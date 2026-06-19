package com.example.campuslifeassistant;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

/**
 * PersonalInfoActivity: 个人信息页面
 * 管理个人详细信息，使用SharedPreferences保存
 */
public class PersonalInfoActivity extends AppCompatActivity {

    private EditText etPersonalName, etEmail, etDormitory, etMajor, etStudentId;
    private Button btnSaveInfo, btnResetInfo;
    private TextView tvInfoPreview;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);

        dataManager = new DataManager(this);
        initViews();
        loadPersonalInfo();
        setupListeners();
    }

    /**
     * 初始化UI组件
     */
    private void initViews() {
        etPersonalName = findViewById(R.id.et_personal_name);
        etEmail = findViewById(R.id.et_email);
        etDormitory = findViewById(R.id.et_dormitory);
        etMajor = findViewById(R.id.et_major);
        etStudentId = findViewById(R.id.et_student_id);
        btnSaveInfo = findViewById(R.id.btn_save_info);
        btnResetInfo = findViewById(R.id.btn_reset_info);
        tvInfoPreview = findViewById(R.id.tv_info_preview);

        // 返回按钮
        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    /**
     * 加载已保存的��人信息
     */
    private void loadPersonalInfo() {
        String name = dataManager.getPersonalName();
        String email = dataManager.getEmail();
        String dormitory = dataManager.getDormitory();
        String major = dataManager.getMajor();
        String studentId = dataManager.getStudentId();

        etPersonalName.setText(name);
        etEmail.setText(email);
        etDormitory.setText(dormitory);
        etMajor.setText(major);
        etStudentId.setText(studentId);

        updatePreview();
    }

    /**
     * 更新信息预览
     */
    private void updatePreview() {
        String name = etPersonalName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String dormitory = etDormitory.getText().toString().trim();
        String major = etMajor.getText().toString().trim();
        String studentId = etStudentId.getText().toString().trim();

        if (name.isEmpty() && email.isEmpty() && dormitory.isEmpty() && major.isEmpty() && studentId.isEmpty()) {
            tvInfoPreview.setText("暂无保存的信息");
        } else {
            String preview = String.format(
                    "姓名: %s\n邮箱: %s\n宿舍: %s\n专业: %s\n学号: %s",
                    name.isEmpty() ? "未填" : name,
                    email.isEmpty() ? "未填" : email,
                    dormitory.isEmpty() ? "未填" : dormitory,
                    major.isEmpty() ? "未填" : major,
                    studentId.isEmpty() ? "未填" : studentId
            );
            tvInfoPreview.setText(preview);
        }
    }

    /**
     * 设置监听器
     */
    private void setupListeners() {
        btnSaveInfo.setOnClickListener(v -> savePersonalInfo());
        btnResetInfo.setOnClickListener(v -> resetForm());

        // 每个EditText改变时更新预览
        etPersonalName.setOnFocusChangeListener((v, hasFocus) -> updatePreview());
        etEmail.setOnFocusChangeListener((v, hasFocus) -> updatePreview());
        etDormitory.setOnFocusChangeListener((v, hasFocus) -> updatePreview());
        etMajor.setOnFocusChangeListener((v, hasFocus) -> updatePreview());
        etStudentId.setOnFocusChangeListener((v, hasFocus) -> updatePreview());
    }

    /**
     * 保存个人信息
     */
    private void savePersonalInfo() {
        String name = etPersonalName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String dormitory = etDormitory.getText().toString().trim();
        String major = etMajor.getText().toString().trim();
        String studentId = etStudentId.getText().toString().trim();

        if (name.isEmpty() && email.isEmpty() && dormitory.isEmpty() && major.isEmpty() && studentId.isEmpty()) {
            Toast.makeText(this, "请填写至少一项信息", Toast.LENGTH_SHORT).show();
            return;
        }

        dataManager.savePersonalInfo(name, email, dormitory, major, studentId);
        updatePreview();
        Toast.makeText(this, "保存成功", Toast.LENGTH_SHORT).show();
    }

    /**
     * 重置表单
     */
    private void resetForm() {
        etPersonalName.setText("");
        etEmail.setText("");
        etDormitory.setText("");
        etMajor.setText("");
        etStudentId.setText("");
        updatePreview();
        Toast.makeText(this, "表单已清空", Toast.LENGTH_SHORT).show();
    }
}
