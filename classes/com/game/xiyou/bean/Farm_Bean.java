 package com.game.xiyou.bean;
 
 public class Farm_Bean
 {
   private int farm_id;
   private int id;
   private int status;
   private int ext_status;
   private int type;
   private int sum_num;
   private int left_num;
   private String start_time;
   private String end_time;
   private String role_name;
   private int role_id;
   private int exp;
   private int silver;
   private int level;
   private int warehouse_level;
   private int shop_level;
   private int warehouse_num;
   private int guard_level;
   private String guard_time;
   private int delay_time;
   private int guard_id;
   private int newactionnum;
   private int newmessagenum;
 
   public int getFarm_id()
   {
     return this.farm_id;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getStatus() {
     return this.status;
   }
 
   public int getExt_status() {
     return this.ext_status;
   }
 
   public int getType() {
     return this.type;
   }
 
   public int getSum_num() {
     return this.sum_num;
   }
 
   public int getLeft_num() {
     return this.left_num;
   }
 
   public String getStart_time() {
     return this.start_time;
   }
 
   public String getEnd_time() {
     return this.end_time;
   }
 
   public String getRole_name() {
     return this.role_name;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public int getExp() {
     return this.exp;
   }
 
   public int getSilver() {
     return this.silver;
   }
 
   public int getLevel() {
     return this.level;
   }
 
   public int getWarehouse_level() {
     return this.warehouse_level;
   }
 
   public int getShop_level() {
     return this.shop_level;
   }
 
   public int getWarehouse_num() {
     return this.warehouse_num;
   }
 
   public int getGuard_level() {
     return this.guard_level;
   }
 
   public String getGuard_time() {
     return this.guard_time;
   }
 
   public int getDelay_time() {
     return this.delay_time;
   }
 
   public int getGuard_id() {
     return this.guard_id;
   }
 
   public int getNewactionnum() {
     return this.newactionnum;
   }
 
   public int getNewmessagenum() {
     return this.newmessagenum;
   }
 
   public int getLevel(int level) {
     int sumexp = 0;
     if (level == 1) sumexp = 500;
     if (level == 2) sumexp = 1000;
     if (level == 3) sumexp = 2000;
     if (level == 4) sumexp = 4000;
     if (level == 5) sumexp = 8000;
     if (level == 6) sumexp = 16000;
     if (level == 7) sumexp = 32000;
     if (level == 8) sumexp = 64000;
     return sumexp;
   }
 
   public String getStatusName(int status) {
     String name = new String();
     if (status == 1) name = "田地";
     if (status == 2) name = "发芽";
     if (status == 3) name = "开花";
     if (status == 4) name = "结果";
     if (status == 5) name = "成熟";
     if (status == 6) name = "收获";
     if (status == 7) name = "枯萎";
     return name;
   }
   public String getStatusDescr(int status) {
     String name = new String();
     if (status == 1) name = "田地";
     if (status == 2) name = "发芽";
     if (status == 3) name = "开花";
     if (status == 4) name = "结果";
     if (status == 5) name = "成熟";
     if (status == 6) name = "收获";
     if (status == 7) name = "枯萎";
 
     return name;
   }
   public int getWarehouseSum(int level) {
     int num = 0;
     if (level == 1) num = 50;
     if (level == 2) num = 100;
     if (level == 3) num = 150;
     if (level == 4) num = 200;
     if (level == 5) num = 300;
 
     return num;
   }
   public int getWarehouseUpgradeNeedLevel(int level) {
     int num = 1;
     if (level == 2) num = 2;
     if (level == 3) num = 4;
     if (level == 4) num = 6;
     if (level == 5) num = 9;
     return num;
   }
   public int getWarehouseUpgradeNeedSilver(int level) {
     int num = 1;
     if (level == 2) num = 5000;
     if (level == 3) num = 20000;
     if (level == 4) num = 50000;
     if (level == 5) num = 100000;
     return num;
   }
   public int getShopUpgradeNeedSilver(int level) {
     int num = 1;
     if (level == 2) num = 2000;
     if (level == 3) num = 5000;
     if (level == 4) num = 10000;
     if (level == 5) num = 15000;
     if (level == 6) num = 20000;
     if (level == 7) num = 30000;
     if (level == 8) num = 40000;
     if (level == 9) num = 50000;
     return num;
   }
   public String getTypeName(int id) {
     String name = new String();
     if (id == 1)
       name = "小麦";
     if (id == 2)
       name = "大豆";
     if (id == 3)
       name = "萝卜";
     if (id == 4)
       name = "茄子";
     if (id == 5)
       name = "南瓜";
     if (id == 6)
       name = "辣椒";
     if (id == 7)
       name = "桃子";
     if (id == 8)
       name = "葡萄";
     if (id == 9)
       name = "石榴";
     if (id == 10)
       name = "荔枝";
     if (id == 11)
       name = "菊花";
     if (id == 12)
       name = "茱萸";
     if (id == 101)
       name = "小麦种子";
     if (id == 102)
       name = "大豆种子";
     if (id == 103)
       name = "萝卜种子";
     if (id == 104)
       name = "茄子种子";
     if (id == 105)
       name = "南瓜种子";
     if (id == 106)
       name = "辣椒种子";
     if (id == 107)
       name = "桃子种子";
     if (id == 108)
       name = "葡萄种子";
     if (id == 109)
       name = "石榴种子";
     if (id == 110)
       name = "荔枝种子";
     if (id == 111)
       name = "菊花种子";
     if (id == 112)
       name = "茱萸种子";
     if (id == 201)
       name = "化肥";
     return name;
   }
   public String getGuardName(int id) {
     String name = new String();
     if (id == 1) name = "稻草人";
     if (id == 2) name = "老伯";
     if (id == 3) name = "打手";
     if (id == 4) name = "官兵";
     return name;
   }
   public int getGuardBet(int id) {
     int bet = 0;
     if (id == 1) bet = 500;
     if (id == 2) bet = 1000;
     if (id == 3) bet = 2500;
     if (id == 4) bet = 5000;
     return bet;
   }
   public int getGuardUpgradeNeedLevel(int level) {
     int num = 0;
     if (level == 2) num = 3;
     if (level == 3) num = 5;
     if (level == 4) num = 8;
     return num;
   }
   public int getGuardUpgradeNeedSilver(int level) {
     int num = 0;
     if (level == 2) num = 10000;
     if (level == 3) num = 20000;
     if (level == 4) num = 50000;
     return num;
   }
   public int getGuardBonus(int id) {
     int bonus = 0;
     if (id == 1) bonus = 100;
     if (id == 2) bonus = 200;
     if (id == 3) bonus = 500;
     if (id == 4) bonus = 1000;
     return bonus;
   }
   public int getFarmUpgradeExp(int level) {
     int exp = 0;
     if (level == 2) exp = 500;
     if (level == 3) exp = 1000;
     if (level == 4) exp = 2000;
     if (level == 5) exp = 4000;
     if (level == 6) exp = 8000;
     if (level == 7) exp = 16000;
     if (level == 8) exp = 32000;
     if (level == 9) exp = 64000;
     return exp;
   }
   public int getFarmNum(int level) {
     int num = 0;
     if (level == 1) num = 4;
     if (level == 2) num = 5;
     if (level == 3) num = 6;
     if (level == 4) num = 7;
     if (level == 5) num = 8;
     if (level == 6) num = 10;
     if (level == 7) num = 12;
     if (level == 8) num = 14;
     if (level == 9) num = 16;
     return num;
   }
   public int getFarmShopUpgradeBet(int level) {
     int bet = 0;
     if (level == 2) bet = 2000;
     if (level == 3) bet = 5000;
     if (level == 4) bet = 10000;
     if (level == 5) bet = 15000;
     if (level == 6) bet = 20000;
     if (level == 7) bet = 30000;
     if (level == 8) bet = 40000;
     if (level == 9) bet = 50000;
     return bet;
   }
   public int getTypeBonus(int id) {
     int Bonus = 0;
     if (id == 1)
       Bonus = 200;
     if (id == 2)
       Bonus = 260;
     if (id == 3)
       Bonus = 320;
     if (id == 4)
       Bonus = 380;
     if (id == 5)
       Bonus = 450;
     if (id == 6)
       Bonus = 510;
     if (id == 7)
       Bonus = 620;
     if (id == 8)
       Bonus = 720;
     if (id == 9)
       Bonus = 840;
     if (id == 10)
       Bonus = 1050;
     if (id == 11)
       Bonus = 1500;
     if (id == 12) {
       Bonus = 1500;
     }
     return Bonus;
   }
   public int getTypeBet(int id) {
     int Bonus = 0;
     if (id == 1)
       Bonus = 100;
     if (id == 2)
       Bonus = 120;
     if (id == 3)
       Bonus = 150;
     if (id == 4)
       Bonus = 180;
     if (id == 5)
       Bonus = 210;
     if (id == 6)
       Bonus = 240;
     if (id == 7)
       Bonus = 290;
     if (id == 8)
       Bonus = 340;
     if (id == 9)
       Bonus = 400;
     if (id == 10)
       Bonus = 480;
     if (id == 11)
       Bonus = 600;
     if (id == 12)
       Bonus = 600;
     return Bonus;
   }
   public int getTypeNextStatusTime(int id) {
     int time = 0;
     if (id == 1)
       time = 60;
     if (id == 2)
       time = 70;
     if (id == 3)
       time = 80;
     if (id == 4)
       time = 100;
     if (id == 5)
       time = 120;
     if (id == 6)
       time = 140;
     if (id == 7)
       time = 160;
     if (id == 8)
       time = 180;
     if (id == 9)
       time = 210;
     if (id == 10)
       time = 240;
     if (id == 11)
       time = 240;
     if (id == 12) {
       time = 240;
     }
 
     return time;
   }
   public String getExtStatusName(int ext_status) {
     String name = new String();
     if (ext_status == 0) name = "正常";
     if (ext_status == 1) name = "干旱";
     if (ext_status == 2) name = "虫患";
     return name;
   }
   public void setFarm_id(int farm_id) {
     this.farm_id = farm_id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setStatus(int status) {
     this.status = status;
   }
 
   public void setExt_status(int ext_status) {
     this.ext_status = ext_status;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public void setSum_num(int sum_num) {
     this.sum_num = sum_num;
   }
 
   public void setLeft_num(int left_num) {
     this.left_num = left_num;
   }
 
   public void setStart_time(String start_time) {
     this.start_time = start_time;
   }
 
   public void setEnd_time(String end_time) {
     this.end_time = end_time;
   }
 
   public void setRole_name(String role_name) {
     this.role_name = role_name;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public void setExp(int exp) {
     this.exp = exp;
   }
 
   public void setSilver(int silver) {
     this.silver = silver;
   }
 
   public void setLevel(int level) {
     this.level = level;
   }
 
   public void setWarehouse_level(int warehouse_level) {
     this.warehouse_level = warehouse_level;
   }
 
   public void setShop_level(int shop_level) {
     this.shop_level = shop_level;
   }
 
   public void setWarehouse_num(int warehouse_num) {
     this.warehouse_num = warehouse_num;
   }
 
   public void setGuard_level(int guard_level) {
     this.guard_level = guard_level;
   }
 
   public void setGuard_time(String guard_time) {
     this.guard_time = guard_time;
   }
 
   public void setDelay_time(int delay_time) {
     this.delay_time = delay_time;
   }
 
   public void setGuard_id(int guard_id) {
     this.guard_id = guard_id;
   }
 
   public void setNewactionnum(int newactionnum) {
     this.newactionnum = newactionnum;
   }
 
   public void setNewmessagenum(int newmessagenum) {
     this.newmessagenum = newmessagenum;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Farm_Bean
 * JD-Core Version:    0.6.2
 */