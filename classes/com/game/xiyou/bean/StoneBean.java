 package com.game.xiyou.bean;
 
 public class StoneBean
 {
   public static final String[] TYPE_NAME = { "", "钻石", "绿宝石", "红宝石", "蓝宝石", "猫眼石", "水晶", "玛瑙", "白玉", "琥珀", "翡翠", "珍珠", "天珠", "蜜蜡" };
   public static final String[] K_TYPE_NAME = { "", "抗物理", "抗舍生", "抗定身", "抗乱魂", "抗封印", "抗飞砂", "抗真火", "抗雷霆", "抗万毒", "反震率", 
     "躲避率", "气血", "法力", "攻击", "防御", "速度", "命中率", "暴击率", "反击率", "致命率", "连击率", "连击数", "体质", "慧根", "力量", "敏捷" };
 
   public static final String[] XG_TYPE_NAME = { "", "抗物", "抗舍", "抗定", "抗乱", "抗封", "抗风", "抗火", "抗雷", "抗毒", "反震", 
     "躲避", "气血", "法力", "攻击", "防御", "速度", "命中", "暴击", "反击", "致命", "连击", "连数", "体质", "慧根", "力量", "敏捷" };
 
   public static final String[] K_TYPE_F_NAME = { "", "k_wl", "k_ss", "k_wei", "k_luan", "k_feng", "k_fa", "k_yao", "k_ll", "k_du", "r_fz", 
     "r_hb", "hp", "mp", "ap", "df", "sp", "r_mz", "r_bj", "r_fj", "r_zm", "r_lj", "lj_count", "a_qx", "a_jl", "a_ll", "a_mj" };
 
   public static final int[][] CAN_K = { { 1, 1, 1 }, { 1, 18, 16 }, { 3, 19, 6 }, { 4, 20, 6 }, { 5, 23, 8 }, { 6, 24, 9 }, { 7, 25, 1 }, { 8, 26, 14 }, { 9, 12, 2 }, { 10, 13, 3 }, { 11, 14, 4 }, { 17, 15, 5 }, { 21, 22, 18 }, { 2, 20, 19 } };
 
   int id = 0;
   int type = 0;
   int k_type = 0;
   int level = 1;
   int realLevel = 0;
 
   public int getRealLevel() {
     return this.level;
   }
   public void setRealLevel(int realLevel) {
     this.realLevel = realLevel;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getK_type() {
     return this.k_type;
   }
   public void setK_type(int k_type) {
     this.k_type = k_type;
   }
 
   public int getLevel() {
     if (this.level > 10) {
       return 10;
     }
     return this.level;
   }
   public void setLevel(int level) {
     this.level = level;
   }
 
   public String getName()
   {
     switch (this.type)
     {
     case 1:
       return "钻石";
     case 2:
       return "绿宝石";
     case 3:
       return "红宝石";
     case 4:
       return "蓝宝石";
     case 5:
       return "猫眼石";
     case 6:
       return "水晶";
     case 7:
       return "玛瑙";
     case 8:
       return "白玉";
     case 9:
       return "琥珀";
     case 10:
       return "翡翠";
     case 11:
       return "珍珠";
     case 12:
       return "天珠";
     case 13:
       return "蜜蜡";
     }
     return "";
   }
 
   public int getPic()
   {
     switch (this.type)
     {
     case 1:
       return 0;
     case 2:
       return 0;
     case 3:
       return 0;
     case 4:
       return 0;
     case 5:
       return 0;
     case 6:
       return 0;
     case 7:
       return 0;
     case 8:
       return 0;
     case 9:
       return 0;
     case 10:
       return 0;
     case 11:
       return 0;
     case 12:
       return 0;
     case 13:
       return 0;
     }
     return 0;
   }
 
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 
   public boolean can_XQ(int arming_type)
   {
     switch (this.k_type)
     {
     case 1:
     case 2:
     case 3:
     case 4:
     case 5:
     case 6:
     case 7:
     case 8:
     case 9:
     case 10:
       if ((arming_type == 1) || (arming_type == 3) || (arming_type == 4))
       {
         return true;
       }
       break;
     case 11:
       if ((arming_type == 1) || (arming_type == 6))
       {
         return true;
       }
       break;
     case 12:
       if ((arming_type == 1) || (arming_type == 5))
       {
         return true;
       }
       break;
     case 13:
       if ((arming_type == 1) || (arming_type == 4))
       {
         return true;
       }
       break;
     case 14:
       if ((arming_type == 2) || (arming_type == 5))
       {
         return true;
       }
       break;
     case 15:
       if ((arming_type == 1) || (arming_type == 3))
       {
         return true;
       }
       break;
     case 16:
       if ((arming_type == 6) || (arming_type == 4))
       {
         return true;
       }
       break;
     case 17:
     case 18:
       if ((arming_type == 2) || (arming_type == 5))
       {
         return true;
       }
       break;
     case 19:
       if ((arming_type == 1) || (arming_type == 3))
       {
         return true;
       }
       break;
     case 20:
       if ((arming_type == 2) || (arming_type == 5))
       {
         return true;
       }
       break;
     case 21:
       if (arming_type == 2)
       {
         return true;
       }
       break;
     case 22:
       if (arming_type == 5)
       {
         return true;
       }
       break;
     case 23:
       if (arming_type == 1)
       {
         return true;
       }
       break;
     case 24:
       if (arming_type == 4)
       {
         return true;
       }
       break;
     case 25:
       if (arming_type == 5)
       {
         return true;
       }
       break;
     case 26:
       if (arming_type == 6)
       {
         return true;
       }
 
       break;
     }
 
     return false;
   }
 
   public String getXQ_Str()
   {
     switch (this.k_type)
     {
     case 1:
     case 2:
     case 3:
     case 4:
     case 5:
     case 6:
     case 7:
     case 8:
     case 9:
     case 10:
       return "头盔,铠甲,项饰";
     case 11:
       return "头盔,靴子";
     case 12:
       return "头盔,护腕";
     case 13:
       return "头盔,项饰";
     case 14:
       return "武器,护腕";
     case 15:
       return "头盔,铠甲";
     case 16:
       return "靴子,项饰";
     case 17:
     case 18:
       return "武器,护腕";
     case 19:
       return "头盔,铠甲";
     case 20:
       return "武器,护腕";
     case 21:
       return "武器";
     case 22:
       return "护腕";
     case 23:
       return "头盔";
     case 24:
       return "项饰";
     case 25:
       return "护腕";
     case 26:
       return "靴子";
     }
 
     return "";
   }
 
   public String getKang_Str()
   {
     String tmpS = "+" + getK_Val();
     if ((this.k_type >= 12) && (this.k_type <= 15))
     {
       tmpS = tmpS + "点";
     }
 
     return K_TYPE_NAME[this.k_type] + tmpS;
   }
 
   public int getK_Val()
   {
     if ((this.k_type == 12) || (this.k_type == 13))
     {
       if (this.level == 10)
       {
         return 1200;
       }
       if (this.level > 10)
       {
         return (this.level + 2) * 100;
       }
 
       return this.level * 100;
     }
 
     if ((this.k_type == 14) || (this.k_type == 15))
     {
       if (this.level == 10)
       {
         return 600;
       }
       if (this.level > 10)
       {
         return (this.level + 2) * 50;
       }
 
       return this.level * 50;
     }
 
     if (this.k_type == 22)
     {
       if (this.level < 6)
         return 1;
       if ((this.level < 10) && (this.level >= 6)) {
         return 2;
       }
       return 3;
     }
 
     if (this.level == 10)
     {
       return 12;
     }
     if (this.level > 10)
     {
       return this.level + 2;
     }
 
     return this.level;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.StoneBean
 * JD-Core Version:    0.6.2
 */