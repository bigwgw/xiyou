 package com.game.xiyou.bean;
 
 public class SectPkUser
 {
   private long lastonlinetime;
   private boolean fight;
   private String sid;
   private int id;
   private int grade;
   private String name;
   private int site;
   private int sectid;
   private String fightuserName;
   private int fightuserId;
   private int winexp;
   private int roletype;
   private int position;
   private int sex;
   private String headerPic;
   private int cm_qz_status;
   private long cm_qz_times;
   private int showRankId;
   private String userReligionName;
   private SectPkUser fightSectUser;
   private int act11_lvl;
   private int status;
 
   public int getStatus()
   {
     return this.status;
   }
 
   public void setStatus(int status) {
     this.status = status;
   }
 
   public int getAct11_lvl() {
     return this.act11_lvl;
   }
 
   public void setAct11_lvl(int act11_lvl) {
     this.act11_lvl = act11_lvl;
   }
 
   public boolean allowPk() {
     return System.currentTimeMillis() - this.lastonlinetime > 15000L;
   }
 
   public long getLastonlinetime() {
     return this.lastonlinetime;
   }
 
   public boolean isFight() {
     return this.fight;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getGrade() {
     return this.grade;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getSite() {
     return this.site;
   }
 
   public int getSectid() {
     return this.sectid;
   }
 
   public String getFightuserName() {
     return this.fightuserName;
   }
 
   public int getFightuserId() {
     return this.fightuserId;
   }
 
   public int getWinexp() {
     return this.winexp;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
 
   public int getPosition() {
     return this.position;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public String getHeaderPic() {
     return this.headerPic;
   }
 
   public int getCm_qz_status() {
     return this.cm_qz_status;
   }
 
   public int getShowRankId() {
     return this.showRankId;
   }
 
   public String getUserReligionName() {
     return this.userReligionName;
   }
 
   public SectPkUser getFightSectUser() {
     return this.fightSectUser;
   }
 
   public void setLastonlinetime(long lastonlinetime) {
     this.lastonlinetime = lastonlinetime;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setGrade(int grade) {
     this.grade = grade;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setSite(int site) {
     this.site = site;
   }
 
   public void setSectid(int sectid) {
     this.sectid = sectid;
   }
 
   public void setFightuserName(String fightuserName) {
     this.fightuserName = fightuserName;
   }
 
   public void setFightuserId(int fightuserId) {
     this.fightuserId = fightuserId;
   }
 
   public void setWinexp(int winexp) {
     this.winexp = winexp;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 
   public void setPosition(int position) {
     this.position = position;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public void setHeaderPic(String headerPic) {
     this.headerPic = headerPic;
   }
 
   public void setCm_qz_status(int cm_qz_status) {
     this.cm_qz_status = cm_qz_status;
     this.cm_qz_times = System.currentTimeMillis();
   }
 
   public void setShowRankId(int showRankId) {
     this.showRankId = showRankId;
   }
 
   public void setUserReligionName(String userReligionName) {
     this.userReligionName = userReligionName;
   }
 
   public void setFightSectUser(SectPkUser fightSectUser) {
     this.fightSectUser = fightSectUser;
   }
 
   public long getCmQzTimes() {
     return this.cm_qz_times;
   }
 
   public void initCmQzTimes() {
     this.cm_qz_times = System.currentTimeMillis();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SectPkUser
 * JD-Core Version:    0.6.2
 */