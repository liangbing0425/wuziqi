package com.whale.nangua.pumpkingobang.aty;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.Toast;
import android.net.Uri;
import android.widget.VideoView;

import com.example.wuziqi.R;


public class InitAty extends Activity {
    private Button init_renjibtn;
    private Button init_lanyabtn;
    private Button init_rankbtn;
    private Button init_renrenbtn;
    private Button init_networkbtn;
    private InitButtonListener initButtonListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.init_layout);
        //设置沉浸式标题栏
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            getWindow().addFlags(
                    WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            getWindow().addFlags(
                    WindowManager.LayoutParams.FLAG_TRANSLUCENT_NAVIGATION);
        }
        initView();
    }

    private void initView() {
        init_renjibtn = (Button) findViewById(R.id.init_renjibtn);
        init_lanyabtn = (Button) findViewById(R.id.init_lanyabtn);
        init_networkbtn = (Button) findViewById(R.id.init_networkbtn);
        init_rankbtn = (Button) findViewById(R.id.init_rankbtn);
        init_renrenbtn = (Button) findViewById(R.id.init_renrenbtn);
        initButtonListener = new InitButtonListener();
        init_renjibtn.setOnClickListener(initButtonListener);
        init_lanyabtn.setOnClickListener(initButtonListener);
        init_rankbtn.setOnClickListener(initButtonListener);
        init_networkbtn.setOnClickListener(initButtonListener);
        init_renrenbtn.setOnClickListener(initButtonListener);
    }


    private class InitButtonListener implements View.OnClickListener{
        Intent i ;

        @Override
        public void onClick(View v) {
            int id = v.getId();
            if (id == R.id.init_renjibtn) {
                AlertDialog mydialog = new AlertDialog.Builder(InitAty.this).create();
                mydialog.show();
                mydialog.getWindow().setContentView(R.layout.renjichoice_dialog);
                mydialog.getWindow()
                        .findViewById(R.id.renjichoice_jiandan)
                        .setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                i = new Intent(InitAty.this, RenjiGameAty.class);
                                //设置从右边出现
                                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                                i.putExtra("flag", 1);
                                startActivity(i);
                            }
                        });
                mydialog.getWindow()
                        .findViewById(R.id.renjichoice_kunnan)
                        .setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                i = new Intent(InitAty.this, RenjiGameAty.class);
                                //设置从右边出现
                                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                                i.putExtra("flag", 2);
                                startActivity(i);
                            }
                        });


                //人人对战
            } else if (id == R.id.init_renrenbtn) {
                i = new Intent(InitAty.this, RenRenGameAty.class);
                //设置从右边出现
                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                startActivity(i);
            } else if (id == R.id.init_lanyabtn) {
                i = new Intent(InitAty.this, BlueToothFindOthersAty.class);
                //设置从右边出现
                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                startActivity(i);
            }  else if (id == R.id.init_networkbtn) {
                i = new Intent(InitAty.this, WifiFindOtherAty.class);
                //设置从右边出现
                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                startActivity(i);
            } else if (id == R.id.init_rankbtn) {
                i = new Intent(InitAty.this, RankAty.class);
                //设置从右边出现
                InitAty.this.overridePendingTransition(R.anim.initactivity_open, 0);
                startActivity(i);
            }
        }
    }
    long lastBackPressed = 0;
    @Override
    public void onBackPressed() {
        //当前时间
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastBackPressed < 2000) {
            super.onBackPressed();
        } else {
            Toast.makeText(this, "再按一次退出程序", Toast.LENGTH_SHORT).show();
        }
        lastBackPressed = currentTime;
    }
}
