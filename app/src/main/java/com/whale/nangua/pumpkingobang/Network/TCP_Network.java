package com.whale.nangua.pumpkingobang.Network;

import android.app.Application;
import android.os.Looper;


import com.alibaba.fastjson.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

public class TCP_Network extends Application {
    private Socket socket;
    //private String url = "192.168.194.165";
    private String url = "124.71.108.7";
    private int port = 8885;
    private BufferedReader bufferedReader;
    private PrintStream printStream;
    boolean flag = false;
    public rival_CallBack callback;
    private boolean return_flag=true;

    /**
     * 打开套接字 并且启动in线程
     *
     * @return true=连接成功 false=连接失败
     */
    public boolean Connect_start() {
        flag = false;
        Connect_Thread connect_thread = new Connect_Thread();
        connect_thread.start();
        try {
            connect_thread.join();
            flag=true;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return flag;
    }

    /**
     * 关闭套接字
     */
    public void Connect_clear() {
        try {
            socket.close();
            socket = null;
        } catch (IOException e) {

            e.printStackTrace();
        }
    }


    /**
     * 发送消息函数
     *
     * @param Msg
     * @return
     */
    public String sendAndReceiveMessage(String Msg) {
        StringBuffer getString = new StringBuffer();
        SendAndReceiveMessageThread Msg_Thread = new SendAndReceiveMessageThread(Msg, getString);
        Msg_Thread.start();
        try {
            Msg_Thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return getString.toString();
    }

    public void sendMessage(String Msg) {
        SendMessageThread Msg_Thread = new SendMessageThread(Msg);
        Msg_Thread.start();
        if(return_flag) {
            HandleReturnMessageThread return_thread = new HandleReturnMessageThread();
            return_thread.start();
        }
        return_flag=false;
    }

    /**
     * 启动线程
     */
    class Connect_Thread extends Thread {
        @Override
        public void run() {
            super.run();
            if (socket == null) {
                try {
                    socket = new Socket(url, port);
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    printStream = new PrintStream(socket.getOutputStream(), true);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                flag = true;
            }
        }
    }

    /**
     * 消息线程
     */
    class SendAndReceiveMessageThread extends Thread {
        private String Msg;
        private StringBuffer getString;

        SendAndReceiveMessageThread(String Msg, StringBuffer getstring) {
            this.Msg = Msg;
            this.getString = getstring;
        }

        @Override
        public void run() {
            super.run();
            try {
                printStream.println(Msg);
                getString.append(bufferedReader.readLine());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    class SendMessageThread extends Thread {
        private String Msg;

        SendMessageThread(String Msg) {
            this.Msg = Msg;
        }

        @Override
        public void run() {
            super.run();
            printStream.println(Msg);
        }
    }

    class HandleReturnMessageThread extends Thread {
        public boolean flag=true;
        @Override
        public void run() {
            super.run();
            Looper.prepare();
            while (flag) {
                try {
                    final String string = bufferedReader.readLine();
                    JSONObject object = JSONObject.parseObject(string);
                    String function = object.getString("function");
                    if (function.equals("join")) {
                        callback.init_chess(object);
                    } else if (function.equals("chess")) {
                        callback.rival_chess(object.getInteger("x"), object.getInteger("y"));
                    } else if (function.equals("gameover")) {
                        flag = false;
                        callback.gameover(object);
                    } else if(function.equals("chat")){
                        //((NetworkActivity) getApplicationContext()).runOnUiThread(() -> callback.rival_chat(object));
                        callback.rival_chat(object);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            Looper.loop();
        }
    }
}
