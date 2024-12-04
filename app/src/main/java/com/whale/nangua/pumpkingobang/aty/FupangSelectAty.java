package com.whale.nangua.pumpkingobang.aty;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.wuziqi.R;

import java.util.ArrayList;

public class FupangSelectAty extends AppCompatActivity {

    // ListView和数据源
    private ListView listView;
    private ArrayList<String> recordList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fupang_select);

        listView = findViewById(R.id.fupang_select);

        // 示例数据：五子棋复盘记录和对战时间
        recordList = new ArrayList<>();
        recordList.add("棋局1 - 2024-12-04 12:30");
        recordList.add("棋局2 - 2024-12-04 14:00");
        recordList.add("棋局3 - 2024-12-05 10:15");
        recordList.add("棋局4 - 2024-12-05 16:30");

        // 创建适配器并设置给ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, recordList);
        listView.setAdapter(adapter);

        // 设置点击事件，点击项将文件名传递给FuPangAty界面
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // 获取当前点击的记录
                String selectedRecord = recordList.get(position);

                // 启动 FuPangAty，并传递点击的记录
                Intent intent = new Intent(FupangSelectAty.this, FuPangAty.class);
                intent.putExtra("record", selectedRecord);  // 传递数据到FuPangAty
                startActivity(intent);
            }
        });
    }
}

