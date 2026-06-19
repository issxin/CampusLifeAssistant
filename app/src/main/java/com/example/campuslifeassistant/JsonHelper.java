package com.example.campuslifeassistant;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JsonHelper: JSON 数据辅助类
 * 负责从 assets 文件夹读取校园数据
 */
public class JsonHelper {
    private static final String TAG = "JsonHelper";

    /**
     * 从 assets 文件夹读取 JSON 字符串
     */
    public static String loadJsonFromAssets(Context context, String fileName) {
        String json = "";
        try {
            InputStream is = context.getAssets().open(fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            reader.close();
            is.close();
            json = sb.toString();
        } catch (IOException e) {
            Log.e(TAG, "Failed to read JSON file: " + fileName, e);
        }
        return json;
    }

    /**
     * 解析校园数据 JSON
     * 返回通知列表
     */
    public static List<Map<String, String>> parseCampusData(Context context) {
        List<Map<String, String>> dataList = new ArrayList<>();
        String json = loadJsonFromAssets(context, "campus_data.json");

        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Map<String, String> dataMap = new HashMap<>();
                dataMap.put("id", obj.optString("id"));
                dataMap.put("title", obj.optString("title"));
                dataMap.put("time", obj.optString("time"));
                dataMap.put("location", obj.optString("location"));
                dataMap.put("content", obj.optString("content"));
                dataMap.put("type", obj.optString("type"));
                dataList.add(dataMap);
            }
        } catch (JSONException e) {
            Log.e(TAG, "Failed to parse JSON", e);
        }

        return dataList;
    }

    /**
     * 从通知列表中槈选课程信息
     */
    public static Map<String, String> getCourseInfo(Context context) {
        List<Map<String, String>> dataList = parseCampusData(context);
        for (Map<String, String> item : dataList) {
            if ("course".equals(item.get("type"))) {
                return item;
            }
        }
        return new HashMap<>();
    }
}
