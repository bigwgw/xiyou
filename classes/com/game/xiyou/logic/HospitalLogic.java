 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.CortegeBean;
 
 public class HospitalLogic
 {
   public static int cureUserNeedMoney(int user_id, String sid)
   {
     int rtn = 0;
 
     int lvl = User.getLvl(sid);
 
     if (lvl <= 10)
     {
       return 0;
     }
 
     float rate = BankLogic.getBankRate();
     int hp = User.getMaxHp(sid) - User.getHp(sid);
     int mp = User.getMaxMp(sid) - User.getMp(sid);
     rtn = (int)(hp / 20 * rate + mp / 20 * rate);
 
     return rtn;
   }
 
   public static int cureFGNeedMoney(int user_id, int fj, String sid)
   {
     int rtn = 0;
     int lvl = User.getLvl(sid);
 
     if (lvl <= 10)
     {
       return 0;
     }
 
     CortegeBean cb = CortegeLogic.getMyCortege(user_id, fj);
 
     float rate = BankLogic.getBankRate();
     int hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl(), cb.getHp_p(), cb.getCzl(), cb.getHp_ini()) - cb.getHp();
     int mp = Formulary.calcNpcMaxMp(cb.getLvl(), cb.getMp_p(), cb.getCzl(), cb.getMp_ini()) - cb.getMp();
     rtn = (int)(hp / 20 * rate + mp / 20 * rate);
 
     return rtn;
   }
 
   public static String cure_do(int user_id, String sid)
   {
     int hp = User.getMaxHp(sid) - User.getHp(sid);
     int mp = User.getMaxMp(sid) - User.getMp(sid);
 
     if (hp > 0)
     {
       User.increateRoleHp(user_id, hp);
     }
     else if (hp < 0)
     {
       User.setRoleHp(user_id, User.getMaxHp(sid));
     }
 
     if (mp > 0)
     {
       User.increateRoleMp(user_id, mp);
     }
     else if (mp < 0)
     {
       User.setRoleMp(user_id, User.getMaxMp(sid));
     }
 
     String rtn = "";
     if (hp > 0) rtn = rtn + hp + "气血";
     if (mp > 0) rtn = rtn + mp + "法力";
 
     User.reloadUserRole(user_id);
 
     return rtn;
   }
 
   public static String cure_FJ_do(int user_id, int fj)
   {
     CortegeBean cb = CortegeLogic.getMyCortege(user_id, fj);
 
     int hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl(), cb.getHp_p(), cb.getCzl(), cb.getHp_ini()) - cb.getHp();
     int mp = Formulary.calcNpcMaxMp(cb.getLvl(), cb.getMp_p(), cb.getCzl(), cb.getMp_ini()) - cb.getMp();
 
     CortegeLogic.updateCortegeAtt(fj, cb.getMp() + mp, cb.getHp() + hp, cb.getExp(), cb.getMqd());
 
     CortegeLogic.terminateCortegeList(user_id);
 
     String rtn = "";
     if (hp > 0) rtn = rtn + hp + "气血";
     if (mp > 0) rtn = rtn + mp + "法力";
 
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.HospitalLogic
 * JD-Core Version:    0.6.2
 */