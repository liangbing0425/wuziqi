package com.whale.nangua.pumpkingobang.aty;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.wuziqi.R;
import com.whale.nangua.pumpkingobang.view.FuPanGobang;

public class FuPanAty extends Activity {

    private FuPanGobang gbv;
    Button Previous;
    Button Next;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fupan_layout);
        initView();
    }

    private void initView() {
        gbv = (FuPanGobang)findViewById(R.id.fupang_gobangview);
        Previous = (Button) findViewById(R.id.previous_btn);
        Next = (Button) findViewById(R.id.next_btn);
        gbv.setButtons(Previous, Next);

        Previous.setOnClickListener(myButtonListener);
        Next.setOnClickListener(myButtonListener);
    }


    class MyButtonListener implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            int id = v.getId();//如果是上一步
            if (id == R.id.previous_btn) {


                //如果是下一步
            } else if (id == R.id.next_btn) {

            }
        }
    }
    //按钮监听器
    MyButtonListener myButtonListener;
}
