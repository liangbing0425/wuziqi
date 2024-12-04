package com.whale.nangua.pumpkingobang.online_game;

import com.alibaba.fastjson.JSONObject;

/**
 * 联机玩家的回调（对方）
 */
public interface rival_CallBack {
    void init_chess(JSONObject object);

    void rival_chess(int x, int y);

    void gameover(JSONObject object);

    void rival_chat(JSONObject object);
}
