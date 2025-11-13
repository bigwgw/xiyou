 package com.game.xiyou;
 
 import com.game.xiyou.manager.Session;
 import java.io.UnsupportedEncodingException;
 import java.net.URLEncoder;
 
 public class Constant
 {
   public static final int CARD_GOLD = 12;
   public static final int CHAT_MAX_WORD = 50;
   public static final int CPC_TYPE = 2;
   public static final int CREATE_ROLE_NUM = 3;
   public static final int DF_MUL = 2;
   public static final int EACH_LVL_POINT = 8;
   public static final int FIGHT_FAIL_TO_SCENE = 34;
   public static final int GOLD_LIMIT = 2147483647;
   public static final int GRADE_1_EXP = 0;
   public static final int GRADE_1_FIGHT_NUM = 0;
   public static final int GRADE_1_MONEY = 300;
   public static final int GRADE_1_NEED_EXP = 100;
   public static final int GRADE_1_NEED_FIGHT_NUM = 2;
   public static final int GRADE_1_STANDDARD_EXP = 50;
   public static String LOCK_KEY_STR = "_xy_hy_lk_key_";
   public static final int LVL_POINT = 8;
   public static final int MAX_FIGHT_BOUT = 99;
   public static final int MAX_FLLOWCORTEGE = 10;
   public static final int MAX_JYD_USE_TIMES = 3;
   public static final int MAX_PK_FLAG = 5;
   public static final int MIN_PK_FLAG = -5;
   public static final int PK_TYPE = 1;
   public static final int PNPC_TYPE = 5;
   public static final int PUSH_GOLD = 10;
   public static final int QC_TYPE = 3;
   public static final String RSA_ALIPAY_PUBLIC = "f5LSKE8WoDz8iYjB05KjlrB2/81yCEnSx784weFmAWewAr5+QeTXjeYNuP1n7rQ8Yz35WM+zLgxaH0oJshY04cxUPgqEQKcwGjrxVIeirOzhsHM/oWqqOi38L9peOOOQE9trNTFnz8ci2bUkKc44bH14pydAKpl5552pAL3MXe41Hesct5ctwquvBqBvURsVBUdhqiMfGbTbCljmTtwugIVmBvp19G/NsRsQJg7b20NBDrVh6opdLBSTF8R//CGOWSocgoz5JV60W7lnS";
   public static final int SILVER_LIMIT = 2147483647;
   public static final int SMS_GOLD = 10;
   public static String SMS_MESSAGE = null;
   public static final int TALENT_GRADE_1_NEED_EXP = 100;
   public static final int TEAM_MAX_COUNT = 5;
   public static final int WEIGHT_INIT = 50;
   public static final int WEIGHT_MUL = 2;
   public static final int kefu_id = 1001;
   public static int[] managerUserId = { 66, 1013, 1011, 2002 };
   public static final int pengyou_id = 1008;
   public static String[] qiushi = { "拜师拜师了！", "有人收徒吗？", "求师傅！", "找个好点的师傅", "希望得到高师指点", "谁来教我啊，我是个好徒弟", "找个好师傅", "新人加入，找师傅", "谁来教我，滴水之恩当涌泉相报", "各位哥哥姐姐谁来带带我", "大家好，我新来的，想拜师", "急切拜师", "跪求师傅", "那位把我领上道", "冰天雪地裸跪玻璃渣求一位师傅收留", "四方作揖,拜师求友", "求严师一名", "这游戏谁玩得好?能不能教教我?" };
   public static final String[][][] roleIcon = { { new String[0], new String[0] }, { { "ws4.jpg", "ws5.jpg", "ws6.jpg" }, { "ws1.jpg", "ws2.jpg", "ws3.jpg" } }, { { "wr4.jpg", "wr5.jpg", "wr6.jpg" }, { "wr1.jpg", "wr2.jpg", "wr3.jpg" } }, { { "yr4.jpg", "yr5.jpg", "yr6.jpg" }, { "yr1.jpg", "yr2.jpg", "yr3.jpg" } } };
   public static final int role_trade_limit_lvl = 35;
   public static final String[] roleyname = { "", "金刚", "仙人", "妖魔" };
   public static final String[] roleyshotname = { "", "佛", "仙", "妖" };
 
   public static int getsilverlimit(int roleid) {
     Session ses = Session.getSession(roleid);
     if ((ses == null) || (ses.getCid() != 1009)) {
       return 2147483647;
     }
 
     return 2147483647;
   }
 
   public static int getgoldlimit(int roleid) {
     Session ses = Session.getSession(roleid);
     if ((ses == null) || (ses.getCid() != 1009)) {
       return 2147483647;
     }
 
     return 2147483647;
   }
 
   static {
     SMS_MESSAGE = "";
     try {
       SMS_MESSAGE = URLEncoder.encode("恭喜你！短信充值成功,获得10金砖,请你查收.", "UTF-8");
     }
     catch (UnsupportedEncodingException localUnsupportedEncodingException)
     {
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.Constant
 * JD-Core Version:    0.6.2
 */