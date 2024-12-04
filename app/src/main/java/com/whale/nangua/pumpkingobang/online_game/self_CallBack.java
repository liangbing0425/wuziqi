package com.whale.nangua.pumpkingobang.online_game;


import com.alibaba.fastjson.JSONObject;
import com.whale.nangua.pumpkingobang.ui.Piece;

/**
 * 玩家的回调
 */
public interface self_CallBack {

    void self_chess(Piece piece);

    void self_chat(JSONObject object);
}
