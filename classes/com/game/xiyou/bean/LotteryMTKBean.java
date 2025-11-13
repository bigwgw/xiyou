 package com.game.xiyou.bean;
 
 public class LotteryMTKBean
 {
   int id;
   int roleid;
   int state;
   int nr;
   int type;
   public static final String[] nr_name = { "未中奖", 
     "银2万两", "银3万两", "银4万两", "银6万两", "银8万两", "银10万两", "银50万两", "银100万两", 
     "100金", "150金", "200金", "300金", "500金", "1000金", "1888金", "3888金", "5888金", "8888金", "18888金", 
     "100次标准经验", "200次标准经验", "300次标准经验", "400次标准经验", "500次标准经验", 
     "600次标准经验", "700次标准经验", "800次标准经验", "900次标准经验", "1000次标准经验", 
     "收妖银葫", "收仙金葫", "微光之钥", "星光之钥", "月光之钥", 
     "原石宝锤", "精石宝锤", "灵石宝锤", "救命毫毛", 
     "塑身丹一个", "换血丹一个", "重生丹一个", "转世丹一个", 
     "[七十二变]", "诛仙剑", "奇珍原石一块", "奇珍精石一块", "奇珍灵石一块", 
     "5级宝石一块", "6级宝石一块", "7级宝石一块", "8级宝石一块", "9级宝石一块", "10级宝石一块", 
     "30元汉风券一张", "国产精品手机1部", "荣耀9一部", "iphone8一部", "iphone8plus一部" };
 
   public static final String[] nr_name_list = { "未中奖", 
     "银2万两若干", "银3万两若干", "银4万两若干", "银6万两若干", "银8万两若干", "银10万两若干", "银50万两若干", "银100万两若干", 
     "100金若干", "150金若干", "200金若干", "300金若干", "500金若干", "1000金若干", "1888金若干", "3888金若干", "5888金若干", "8888金若干", "18888金若干", 
     "100次标准经验若干", "200次标准经验若干", "300次标准经验若干", "400次标准经验若干", "500次标准经验若干", 
     "600次标准经验若干", "700次标准经验若干", "800次标准经验若干", "900次标准经验若干", "1000次标准经验若干", 
     "收妖银葫若干", "收仙金葫若干", "微光之钥若干", "星光之钥若干", "月光之钥若干", 
     "原石宝锤若干", "精石宝锤若干", "灵石宝锤若干", "救命毫毛若干", 
     "塑身丹若干", "换血丹若干", "重生丹若干", "转世丹若干", 
     "[七十二变]若干", "诛仙剑若干", "奇珍原石若干", "奇珍精石若干", "奇珍灵石若干", 
     "5级宝石若干", "6级宝石若干", "7级宝石若干", "8级宝石若干", "9级宝石若干", "10级宝石若干", 
     "30元汉风券若干", "国产精品手机若干", "荣耀9", "iphone8", "iphone8plus" };
 
   public static final int[] nr_rnd = { 
     0, 5000, 15000, 20000, 23000, 24000, 24970, 24990, 25000, 
     43000, 48000, 49000, 49400, 49600, 49750, 49850, 49930, 49970, 49990, 
     50000, 53000, 58000, 68000, 75000, 77000, 78500, 79100, 79500, 79800, 
     80000, 85000, 85500, 87000, 88500, 89500, 91000, 92000, 92500, 92900, 
     93400, 93900, 94400, 94900, 94990, 95000, 96500, 97500, 98000, 99000, 
     99500, 99700, 99800, 99870, 99895, 99995, 100000 };
 
   public String getNr_Name()
   {
     return nr_name[this.nr];
   }
 
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getNr() {
     return this.nr;
   }
   public void setNr(int nr) {
     this.nr = nr;
   }
   public int getRoleid() {
     return this.roleid;
   }
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LotteryMTKBean
 * JD-Core Version:    0.6.2
 */