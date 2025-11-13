 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FightPowerBean;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import java.util.ArrayList;
 
 public class FightPowerLogic
 {
   public static boolean initFightPower(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int enemyId = req.getP1();
     if (enemyId > 0)
     {
       ArrayList list = getRndPowerFightUser(ses.getSid());
 
       if ((list != null) && (list.size() > 0)) {
         for (FightPowerBean bean : list) {
           if ((bean.getRoleId() == enemyId) && 
             (bean.getFightResult() == 0))
           {
             FightBase fight = FightLogic.initPlayerZLFight(ses.getSid(), enemyId, User.getUserCurSiteId(ses.getSid()));
             if (fight != null) {
               MTK_Logic.process_user_Fight_con(req, rps, ses, User.getUserCurSite(ses.getSid()));
               return true;
             }
           }
         }
       }
 
     }
 
     RequestProcess.sendMsgBox(rps, "获取战力列表失败，请重新操作！");
     return false;
   }
 
   public static ArrayList<FightPowerBean> getRndPowerFightUser(String sid)
   {
     ArrayList list = RoleLogic.getPowerFightUserListByRoleid(User.getRoleId(sid));
     if ((list == null) || (list.size() == 0))
     {
       ArrayList tmp1 = RoleDAO.getRandPowerFightUserByLvl(User.getLvl(sid), 1, 5, 2);
       ArrayList tmp2 = RoleDAO.getRandPowerFightUserByLvl(User.getLvl(sid), 6, 10, 3);
       if ((tmp1 != null) && (tmp1.size() > 0)) {
         list.addAll(tmp1);
       }
       if ((tmp2 != null) && (tmp2.size() > 0)) {
         list.addAll(tmp2);
       }
 
       if ((list != null) && (list.size() > 0))
       {
         if (RoleDAO.insertPowerFight(User.getRoleId(sid), list) == 1)
         {
           RoleLogic.clearPowerFightUserListBuf(User.getRoleId(sid));
         }
       }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FightPowerLogic
 * JD-Core Version:    0.6.2
 */