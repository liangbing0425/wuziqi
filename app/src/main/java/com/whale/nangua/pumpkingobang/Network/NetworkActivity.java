package com.whale.nangua.pumpkingobang.Network;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;

import com.example.wuziqi.R;
import com.whale.nangua.pumpkingobang.aty.InitAty;
import com.whale.nangua.pumpkingobang.bean.Piece;

import androidx.appcompat.app.AppCompatActivity;


public class NetworkActivity extends AppCompatActivity implements View.OnClickListener, rival_CallBack, self_CallBack {
    private PopupWindow matching;
    private NetworkBoard gobang;
    private int width;
    private int height;
    private TCP_Network client;
    int board[][] = new int[15][15];
    private int SelfChessColor;
    private int RivalChessColor;
    private Button sendMsgButton;
    private TextView selfMsg;
    private TextView rivalMsg;
    private EditText editText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //消除上方框
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.network);
        client = (TCP_Network) this.getApplication();
        initView();
        //创建一个监听每当视图树发生改变时执行 用于获取整体界面的大小
        gobang.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                //为了防止多次触发 注销监听
                gobang.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                //通过DisplayMetrics来获取界面大小
                DisplayMetrics dm = getResources().getDisplayMetrics();
                width = dm.widthPixels;
                height = dm.heightPixels;
                initPop();
                initserver();
            }
        });
    }

    private void initserver() {
        JSONObject object = new JSONObject();
        object.put("function", "match");
        client.sendMessage(object.toString());
    }

    private void initView() {
        gobang = (NetworkBoard) findViewById(R.id.onlineUI);
        gobang.setCallback(this);
        //共享棋盘
        gobang.setBoard(board);
        gobang.setTouch_mark(false);

        selfMsg = (TextView) findViewById(R.id.self_msg);
        rivalMsg = (TextView) findViewById(R.id.rival_msg);
        editText = (EditText) findViewById(R.id.input_message);
        sendMsgButton = (Button) findViewById(R.id.sendMessageButton);
        sendMsgButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = editText.getText().toString().trim();
                if (!message.isEmpty()) {
                    // 创建一个JSON格式的消息对象
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("function", "chat");
                    jsonObject.put("name","self");
                    jsonObject.put("message", message);
                    // 有消息时，设置聊天气泡可见，并设置显示的消息内容
                    selfMsg.setText(message);
                    selfMsg.setVisibility(View.VISIBLE);
                    editText.setText("");

                    // 通过Handler的postDelayed方法，延迟5秒后执行隐藏聊天气泡的操作
                    Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            selfMsg.setVisibility(View.INVISIBLE);
                        }
                    }, 5000);

                    // 将要发送的消息上传服务器
                    self_chat(jsonObject);
                } else {
                    // 如果消息为空，提示用户输入内容
                    editText.setError("请输入消息内容");
                }
            }
        });
        client.callback = this;

    }

    private void initPop() {
        //创建等待框
        View view = View.inflate(this, R.layout.ing, null);
        //绑定监听
        Button cancel = (Button) view.findViewById(R.id.cancel_button);
        cancel.setOnClickListener(this);
        matching = new PopupWindow(view, width, height);
        matching.showAsDropDown(gobang, Gravity.CENTER, 0, 0);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.cancel_button) {
            startActivity(new Intent(this, InitAty.class));
            finish();
        }
    }


    @Override
    public void init_chess(JSONObject object) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                matching.dismiss();
            }
        });
        if (object.getInteger("color") == 1) {
            gobang.setTouch_mark(true);
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(NetworkActivity.this, "你是先手", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(NetworkActivity.this, "你是后手", Toast.LENGTH_SHORT).show();
                }
            });
        }
        SelfChessColor = object.getInteger("color");
        RivalChessColor = object.getInteger("color") == 1 ? 2 : 1;
        gobang.setColor(SelfChessColor);
    }

    @Override
    public void rival_chess(int x, int y) {
        board[x][y] = RivalChessColor;
        gobang.postInvalidate();
        gobang.setTouch_mark(true);
    }

    @Override
    public void gameover(JSONObject object) {
        if (object.getInteger("color") == SelfChessColor)
            Toast.makeText(this, "你赢了", Toast.LENGTH_SHORT).show();
        else {
            int x = object.getInteger("x");
            int y = object.getInteger("y");
            board[x][y] = RivalChessColor;
            gobang.postInvalidate();
            Toast.makeText(this, "你输了", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void self_chess(Piece piece) {
        gobang.setTouch_mark(false);
        JSONObject object = new JSONObject();
        object.put("x", piece.x);
        object.put("y", piece.y);
        object.put("function", "xiaqi");
        client.sendMessage(object.toString());
    }

    @Override
    public void self_chat(JSONObject object) {
        client.sendMessage(object.toString());
    }

    @Override
    public void rival_chat(JSONObject object){
        String message = object.get("message").toString();
        final String finalMessage = message;
        runOnUiThread(() -> {
            // 有消息时，设置聊天气泡可见，并设置显示的消息内容
            rivalMsg.setText(finalMessage);
            rivalMsg.setVisibility(View.VISIBLE);

            Handler handler = new Handler();
            // 通过Handler的postDelayed方法，延迟5秒后执行隐藏聊天气泡的操作
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    rivalMsg.setVisibility(View.INVISIBLE);
                }
            }, 5000);
        });

    }
}