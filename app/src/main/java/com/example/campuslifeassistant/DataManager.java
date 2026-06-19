package com.example.campuslifeassistant;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * DataManager: 数据管理器
 * 负责与 SharedPreferences 的所有上下文操作
 */
public class DataManager {
    private static final String PREF_NAME = "campus_life";
    private SharedPreferences sp;
    private SharedPreferences.Editor editor;

    public DataManager(Context context) {
        this.sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        this.editor = sp.edit();
    }

    // ==================== 基本信息操作 ====================

    /**
     * 保存用户基本信息
     */
    public void saveBasicInfo(String name, String className, String phone) {
        editor.putString("name", name);
        editor.putString("class", className);
        editor.putString("phone", phone);
        editor.apply();
    }

    /**
     * 获取用户基本信息
     */
    public String getBasicInfo() {
        String name = sp.getString("name", "");
        String className = sp.getString("class", "");
        String phone = sp.getString("phone", "");
        return String.format("姓名: %s\n班级: %s\n电话: %s", name, className, phone);
    }

    public String getName() {
        return sp.getString("name", "");
    }

    public String getClassName() {
        return sp.getString("class", "");
    }

    public String getPhone() {
        return sp.getString("phone", "");
    }

    // ==================== 个人信息操作 ====================

    /**
     * 保存个人详细信息
     */
    public void savePersonalInfo(String name, String email, String dormitory, String major, String studentId) {
        editor.putString("personal_name", name);
        editor.putString("email", email);
        editor.putString("dormitory", dormitory);
        editor.putString("major", major);
        editor.putString("student_id", studentId);
        editor.apply();
    }

    /**
     * 获取个人详细信息
     */
    public String getPersonalInfo() {
        String name = sp.getString("personal_name", "");
        String email = sp.getString("email", "");
        String dormitory = sp.getString("dormitory", "");
        String major = sp.getString("major", "");
        String studentId = sp.getString("student_id", "");
        return String.format("姓名: %s\n邮箱: %s\n宿舍: %s\n专业: %s\n学号: %s",
                name, email, dormitory, major, studentId);
    }

    public String getPersonalName() {
        return sp.getString("personal_name", "");
    }

    public String getEmail() {
        return sp.getString("email", "");
    }

    public String getDormitory() {
        return sp.getString("dormitory", "");
    }

    public String getMajor() {
        return sp.getString("major", "");
    }

    public String getStudentId() {
        return sp.getString("student_id", "");
    }

    // ==================== 活动报名操作 ====================

    /**
     * 保存活动报名记录
     */
    public void saveEventRegistration(String name, String className, String phone, String eventType, String eventName, String notes) {
        String history = sp.getString("event_history", "");
        String newRecord = String.format("[%s] %s - %s (%s)\n", eventType, eventName, name, className);
        editor.putString("event_history", newRecord + history);
        editor.putString("last_event", newRecord);
        editor.apply();
    }

    /**
     * 获取活动报名历史
     */
    public String getEventHistory() {
        String history = sp.getString("event_history", "");
        return history.isEmpty() ? "暂无报名记录" : history;
    }

    /**
     * 获取最后一次报名
     */
    public String getLastEventRegistration() {
        return sp.getString("last_event", "暂无报名");
    }

    // ==================== 失物招领操作 ====================

    /**
     * 保存失物招领信息
     */
    public void saveLostItem(String itemName, String location, String description, String phone) {
        String lostItems = sp.getString("lost_items", "");
        String newItem = String.format("物品: %s | 位置: %s | 特征: %s | 联系: %s\n", itemName, location, description, phone);
        editor.putString("lost_items", newItem + lostItems);
        editor.apply();
    }

    /**
     * 获取所有失物招领
     */
    public String getLostItems() {
        String items = sp.getString("lost_items", "");
        return items.isEmpty() ? "暂无失物招领" : items;
    }

    /**
     * 清空所有数据
     */
    public void clearAll() {
        editor.clear();
        editor.apply();
    }
}
