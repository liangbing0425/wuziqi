package com.whale.nangua.pumpkingobang.aty;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;

import com.example.wuziqi.R;
import com.whale.nangua.pumpkingobang.view.FuPangGobang;

public class FuPangAty extends Activity {

    private FuPangGobang gbv;
    Button Previous;
    Button Next;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fupang_layout);
        initView();
    }

    private void initView() {
        gbv = (FuPangGobang)findViewById(R.id.fupang_gobangview);
        Previous = (Button) findViewById(R.id.previous_btn);
        Next = (Button) findViewById(R.id.next_btn);
        gbv.setButtons(Previous, Next);
    }
}
