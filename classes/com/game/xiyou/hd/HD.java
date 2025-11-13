package com.game.xiyou.hd;

import java.util.*;
import com.game.xiyou.bean.*;

public class HD
{
    public static Hashtable<Integer, String> playerBlessings;
    public static Hashtable<Integer, FunctionState> hdNpcList;
    public static ArrayList<Integer> npcList;
    public static Hashtable<Integer, PhoneValidation> validations;
    
    static {
        HD.playerBlessings = new Hashtable<Integer, String>();
        HD.hdNpcList = new Hashtable<Integer, FunctionState>();
        HD.npcList = new ArrayList<Integer>();
        HD.validations = new Hashtable<Integer, PhoneValidation>();
    }
    
    public static class CJSendPhone
    {
        public static final int BAOMING = 0;
        public static final int SQ_PRIZE = 1;
        public static final int YF_PRIZE = 2;
        public static final int INVALID_PRIZE = 4;
        public static final int GET_PRIZE_LVL = 30;
        public static final int PAY_CARD_GID = 437;
        public static final int HUAFEI_COUNT = 1000;
        public static final int HUAFEI_SHIJI_COUNT = 1000;
        public static final int MONEY = 10;
        public static long FREE_HUAFEI_CHECK_TIME;
        public static int FREE_HUAFEI_CHECK_COUNT;
        
        static {
            CJSendPhone.FREE_HUAFEI_CHECK_TIME = 0L;
            CJSendPhone.FREE_HUAFEI_CHECK_COUNT = 0;
        }
    }
    
    public static class PoundGoldEgg
    {
        public static final int POUND_LVL = 30;
        public static final int JINQAUN_COUNT = 100;
        public static final int PHONE_COUNT = 5;
        public static final int CARD_COUNT = 7;
    }
    
    public static class PlayerBlessing
    {
        public static final int BLESSING_LVL = 40;
    }
    
    public static class DropChipJinQuan
    {
        public static final int RANDOM = 20;
        public static final int PRIZE_LVL = 35;
        public static final int COUNT = 1000;
        public static long FREE_CHECK_TIME;
        public static int FREE_CHECK_COUNT;
        
        static {
            DropChipJinQuan.FREE_CHECK_TIME = 0L;
            DropChipJinQuan.FREE_CHECK_COUNT = 0;
        }
    }
    
    public static class DropChipHuaFei
    {
        public static final int RANDOM = 20;
        public static final int PRIZE_LVL = 35;
    }
    
    public static class ConvertNumberHuaFei
    {
        public static final int PRIZE_LVL = 30;
    }
    
    public static class Max
    {
        public static final int FJ_BOOK = 20;
    }
    
    public static class PrizeType
    {
        public static final int FLOW = 7;
    }
    
    public static class CJSendPhoneFlow
    {
        public static final int BAOMING = 0;
        public static final int SQ_PRIZE = 1;
        public static final int YF_PRIZE = 2;
        public static final int INVALID_PRIZE = 4;
        public static final int GET_PRIZE_LVL = 40;
        public static final int FLOW_COUNT = 1000;
        public static long FREE_FLOW_CHECK_TIME;
        public static int FREE_FLOW_CHECK_COUNT;
        
        static {
            CJSendPhoneFlow.FREE_FLOW_CHECK_TIME = 0L;
            CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT = 0;
        }
    }
}
