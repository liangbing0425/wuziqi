package com.whale.nangua.pumpkingobang.Network;


import com.alibaba.fastjson.JSONObject;
import com.whale.nangua.pumpkingobang.bean.Piece;

/**
 * 玩家的回调
 */
public interface self_CallBack {

    void self_chess(Piece piece);

    void self_chat(JSONObject object);
}
