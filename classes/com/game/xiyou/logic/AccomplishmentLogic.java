 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AccomplishmentBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.db.AccomplishmentDAO;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.wapportal.util.Tools;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Iterator;
 
 public class AccomplishmentLogic
 {
   public static int send_acc_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int ptype = req.getP1();
     int act = req.getP2();
     int actId = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1525);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("成就");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     updateAccomplishment(ses.getRoleid(), 24, 0, 0);
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if ((vip != null) && (vip.getLevel() >= 2)) {
       updateAccomplishment(ses.getRoleid(), 25, 0, 0);
     }
 
     if (act == 1) {
       int r = getBonus(ses, actId);
       if (r == -1) {
         RequestProcess.sendMsgBox(rps, "您暂未达到领取该奖励的目标哦,再接再厉吧!");
       } else if (r >= 0) {
         AccomplishmentBean tBean = getSanguoAccBean(actId);
         String msg = "恭喜您";
         if (r > 0) {
           AccomplishmentBean ttBean = getSanguoAccBean(r);
           if (ttBean != null) {
             msg = msg + "解锁了新的成就:" + ttBean.getAchName() + "!";
           }
         }
         if (tBean != null) {
           msg = "获得" + tBean.getPoint() + "成就积分";
           if (tBean.getBonusType() == 1) {
             msg = msg + "," + tBean.getBonus() + "经验";
           }
           msg = msg + "!";
         }
         RequestProcess.sendMsgBox(rps, msg);
       }
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       send_acc_index(req, rps, ses);
       return 1;
     }
 
     AccomplishmentBean userPointBean = getUserAccPointBean(ses.getRoleid());
 
     checkReachAccomplishment(ses);
 
     ArrayList list = getUserAccList(ses.getRoleid(), 0);
     ArrayList list2 = getUserAccList(ses.getRoleid(), 1);
     int sum = list.size() + list2.size();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我的成就");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("总积分:" + userPointBean.getUserPoint());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("完成度:" + list2.size() + "/" + sum);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     AccomplishmentBean bean;
     if (ptype == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("进行中");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("已达成");
       gpibean.setAct_id(5601);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("成就排行");
       gpibean.setAct_id(5601);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       ArrayList list_tmp = new ArrayList();
 
       for (AccomplishmentBean bean : list) {
         if (bean.getCheckState() == 2) {
           list_tmp.add(bean);
         }
       }
       for (AccomplishmentBean bean : list) {
         if (bean.getCheckState() != 2) {
           list_tmp.add(bean);
         }
       }
 
       for (??? = list_tmp.iterator(); ???.hasNext(); ) { bean = (AccomplishmentBean)???.next();
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(bean.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (bean.getReachNum() > 1) {
           if ((bean.getReachType() == 4) || (bean.getReachType() == 5)) {
             if ((bean.getReachType() == 4) && (bean.getNum() == 10)) {
               bean.setNum(1);
             }
             if ((bean.getReachType() == 5) && (bean.getNum() == 12)) {
               bean.setNum(1);
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(进度" + bean.getNum() + "/" + 1 + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(进度" + bean.getNum() + "/" + bean.getReachNum() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("奖励:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         String bonusMsg = bean.getPoint() + "成就";
         if (bean.getBonusType() == 1) {
           bonusMsg = bonusMsg + ";" + bean.getBonus() + "经验";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bonusMsg);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (bean.getCheckState() == 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("         ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("领取");
           gpibean.setAct_id(5601);
           gpibean.setP1(0);
           gpibean.setP2(1);
           gpibean.setP3(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else if (ptype == 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("进行中");
       gpibean.setAct_id(5601);
       gpibean.setP1(0);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("已达成");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("成就排行");
       gpibean.setAct_id(5601);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       for (AccomplishmentBean bean : list2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(bean.getAchName() + "(" + bean.getDescr() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("完成时间:" + bean.getAch_update_date().substring(0, 16));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else if (ptype == 2)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("进行中");
       gpibean.setAct_id(5601);
       gpibean.setP1(0);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("已达成");
       gpibean.setAct_id(5601);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成就排行");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int ran = 0;
       int tmp = 0;
       ArrayList ranList = getUserAccPointList();
       for (AccomplishmentBean bean : ranList) {
         tmp++;
         if (bean.getUserid() == ses.getRoleid()) {
           ran = tmp;
           break;
         }
       }
 
       if (ran <= 0) {
         ran = AccomplishmentDAO.getUserAccPointRan(userPointBean.getUserPoint(), getSumAccPoint());
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("我当前第" + ran + "名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int num = 1;
       for (AccomplishmentBean bean : ranList)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(num + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getUserName());
         gpibean.setAct_id(1000);
         gpibean.setP1(bean.getId());
         gpibean.setP5(req.getAct_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getUserPoint() + "积分)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         num++;
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static AccomplishmentBean getUserAccPointBean(int userid)
   {
     AccomplishmentBean bean = null;
     String key = "sanguo_user_acc_point|" + userid;
     if ((bean = (AccomplishmentBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = AccomplishmentDAO.getUserAccPoint(userid);
       if (bean == null) {
         AccomplishmentDAO.insertUserAccPoint(userid);
         bean = new AccomplishmentBean();
         bean.setUserid(userid);
         bean.setPoint(0);
 
         AccomplishmentDAO.newAcc(userid, 0);
         cleanUserAccList(userid);
       }
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void updateUserAccPointBean(int userid, int point) {
     AccomplishmentDAO.updateUserAccPoint(userid, point);
     cleanUserAccPointBeanCache(userid);
   }
 
   public static void cleanUserAccPointBeanCache(int userid) {
     String key = "sanguo_user_acc_point|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getSumAccPoint()
   {
     Integer bean = new Integer(0);
     String key = "getSumAccPoint";
     if ((bean = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = Integer.valueOf(AccomplishmentDAO.getSumAccPoint());
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean.intValue();
   }
 
   public static AccomplishmentBean getSanguoAccBean(int id)
   {
     AccomplishmentBean bean = null;
     String key = "getSanguoAccBean|" + id;
     if ((bean = (AccomplishmentBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = AccomplishmentDAO.getSanguoAccBean(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void checkReachAccomplishment(Session ses)
   {
     if (ses == null) {
       return;
     }
     int userid = ses.getRoleid();
     ArrayList list = getUserAccList(userid, 0);
     for (AccomplishmentBean bean : list)
       if (bean.getCheckState() == 0)
       {
         int checkState = 1;
         int reachNum = bean.getReachNum();
         int reachType = bean.getReachType();
 
         switch (reachType) {
         case 4:
         case 5:
           SiteBean site = User.getUserCurSite(ses.getSid());
           if ((site != null) && (site.getId() == reachNum)) {
             checkState = 2;
           }
           break;
         case 13:
           int case13_num = User.getHyd(ses.getSid());
           if (case13_num >= 100) {
             checkState = 2;
           } else {
             checkState = 0;
             bean.setNum(case13_num);
           }
           break;
         case 12:
         case 14:
           if (reachType == 12) {
             bean.setNum(bean.getNum() + 1);
             bean.setTmpId(Tools.getInt(new SimpleDateFormat("yyyyMMdd").format(new Date())));
           } else if ((reachType == 14) && 
             (User.getHyd(ses.getSid()) >= 100)) {
             bean.setNum(bean.getNum() + 1);
             bean.setTmpId(Tools.getInt(new SimpleDateFormat("yyyyMMdd").format(new Date())));
           }
 
           break;
         case 17:
         case 18:
           break;
         case 21:
         case 22:
           if (reachType == 21) {
             int tmpSilver = User.getRoleSilver(userid);
             if (tmpSilver >= reachNum)
               checkState = 2;
             else
               bean.setNum(tmpSilver);
           }
           else {
             int tmpGold = TempLogic.getUserGold(userid);
             if (tmpGold >= reachNum)
               checkState = 2;
             else {
               bean.setNum(tmpGold);
             }
           }
           break;
         case 28:
           int tmpLvl = User.getLvl(ses.getSid());
           if (tmpLvl >= reachNum)
             checkState = 2;
           else {
             bean.setNum(tmpLvl);
           }
           break;
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 15:
         case 16:
         case 19:
         case 20:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 29:
         case 30:
         case 31:
         case 32:
           if ((reachType == 7) || (reachType == 15) || (reachType == 16) || (reachType == 23) || (reachType == 26) || 
             (reachType == 27) || (reachType == 29) || (reachType == 30) || (reachType == 31) || (reachType == 32))
             checkState = 1;
           else
             switch (reachType) {
             case 6:
               int case6_num = VipLogic.getRoleVipLvlByRoleid(userid);
               if (case6_num >= reachNum)
                 checkState = 2;
               else {
                 bean.setNum(case6_num);
               }
               break;
             case 8:
               ArrayList case8_list = SanGuoLogic.getMyAllFriend(userid);
               if (case8_list.size() >= reachNum)
                 checkState = 2;
               else {
                 bean.setNum(case8_list.size());
               }
               break;
             case 9:
               MyReligion_Bean case9_bean = ReligionLogic.getUserReligion(userid);
               if (case9_bean != null) {
                 checkState = 2;
               }
               break;
             case 10:
               int case10_t_user = SchoolLogic.getUserTeacher(userid);
               if (case10_t_user > 0)
               {
                 checkState = 2;
               }
               break;
             case 11:
               ArrayList case11_list = SchoolLogic.getUserList_By_T(userid);
               if ((case11_list != null) && (case11_list.size() >= reachNum)) {
                 checkState = 2;
               } else {
                 int case11_num = 0;
                 if (case11_list != null) {
                   case11_num = case11_list.size();
                 }
                 bean.setNum(case11_num);
               }
               break;
             case 19:
             case 20:
               ArrayList case19_list = CortegeLogic.getPlayerAllCortege(userid);
               if ((case19_list != null) && (case19_list.size() > 0)) {
                 int case19_num = 0;
                 if (reachType == 19) {
                   for (CortegeBean case19_bean : case19_list) {
                     if (case19_bean.getSort() == 3)
                       case19_num++;
                   }
                 }
                 else if (reachType == 20) {
                   for (CortegeBean case19_bean : case19_list) {
                     if (case19_bean.getSort() == 2) {
                       case19_num++;
                     }
                   }
                 }
                 if (case19_num >= reachNum)
                   checkState = 2;
                 else {
                   bean.setNum(case19_num);
                 }
               }
               break;
             case 24:
             case 25:
               ArrayList case24_list = HorseLogic.getMyHorse(userid);
               int case24_num = 0;
               int case25_num = 0;
               if (case24_list != null) {
                 for (HorseBean horse : case24_list) {
                   if (horse.getTypeid() == 1)
                     case24_num++;
                   else {
                     case25_num++;
                   }
                 }
               }
               if (reachType == 24) {
                 if (case24_num >= reachNum)
                   checkState = 2;
               }
               else if ((reachType == 25) && 
                 (case25_num >= reachNum))
                 checkState = 2; break;
             case 7:
             case 12:
             case 13:
             case 14:
             case 15:
             case 16:
             case 17:
             case 18:
             case 21:
             case 22:
             case 23: }  break; } updateUserAccBean(userid, bean.getId(), bean.getState(), checkState, checkState == 2 ? reachNum : bean.getNum(), bean.getTmpId());
       }
   }
 
   public static void updateAccomplishment(int userid, int accType, int tmpId, int num)
   {
     AccomplishmentBean bean = getUserAccBean(userid, accType, 0);
     boolean canupdate = true;
     if ((bean != null) && (bean.getCheckState() != 2) && (bean.getState() == 0)) {
       int reachNum = bean.getReachNum();
       boolean reach = false;
       int tnum = 0;
       int endCheckState = 1;
 
       switch (accType) {
       case 4:
       case 5:
         if (num == reachNum)
           reach = true;
         else {
           canupdate = false;
         }
         break;
       case 13:
         if (num >= 100)
           reach = true;
         else {
           canupdate = false;
         }
         break;
       case 12:
       case 14:
         if (accType == 12) {
           int dateInt = Tools.getInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
           if (dateInt != bean.getTmpId()) {
             tnum = bean.getNum() + 1;
             tmpId = dateInt;
             if (bean.getNum() >= 10)
               reach = true;
           }
           else {
             canupdate = false;
           }
         } else if (accType == 14) {
           int dateInt = Tools.getInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
           if (dateInt != bean.getTmpId()) {
             if (num >= 100) {
               tnum = bean.getNum() + 1;
               tmpId = dateInt;
               if (bean.getNum() >= 10)
                 reach = true;
             }
           }
           else {
             canupdate = false;
           }
         }
         break;
       case 17:
       case 18:
         if (bean.getTmpId() != tmpId) {
           tnum = bean.getNum() + 1;
           if (tnum >= bean.getReachNum())
             reach = true;
         }
         else {
           canupdate = false;
         }
         break;
       case 21:
       case 22:
         if (accType == 21) {
           int tmpSilver = User.getRoleSilver(userid);
           if (tmpSilver >= reachNum) {
             reach = true;
             tnum = tmpSilver;
           } else {
             canupdate = false;
           }
         } else {
           int tmpGold = TempLogic.getUserGold(userid);
           if (tmpGold >= reachNum) {
             reach = true;
             tnum = tmpGold;
           } else {
             canupdate = false;
           }
         }
         break;
       case 28:
         if (num >= reachNum) {
           reach = true;
           tnum = num;
         } else {
           canupdate = false;
         }
         break;
       case 24:
       case 25:
         ArrayList case24_list = HorseLogic.getMyHorse(userid);
         int case24_num = 0;
         int case25_num = 0;
         if (case24_list != null) {
           for (HorseBean horse : case24_list) {
             if (horse.getTypeid() == 1)
               case24_num++;
             else {
               case25_num++;
             }
           }
         }
         if (accType == 24) {
           if (case24_num >= reachNum) {
             reach = true;
           }
           else if (case24_num > bean.getNum())
             bean.setNum(case24_num);
           else {
             canupdate = false;
           }
         }
         else if (accType == 25) {
           if (case25_num >= reachNum) {
             reach = true;
           }
           else if (case25_num > bean.getNum())
             bean.setNum(case25_num);
           else {
             canupdate = false;
           }
         }
 
         break;
       case 6:
       case 8:
       case 9:
       case 10:
       case 11:
       case 19:
       case 20:
       case 31:
         switch (accType) {
         case 6:
           int case6_num = VipLogic.getRoleVipLvlByRoleid(userid);
           if (case6_num >= reachNum) {
             reach = true;
             bean.setNum(case6_num);
           } else {
             canupdate = false;
           }
           break;
         case 8:
           ArrayList case8_list = SanGuoLogic.getMyAllFriend(userid);
           if (case8_list.size() >= reachNum) {
             reach = true;
             bean.setNum(case8_list.size());
           } else {
             canupdate = false;
           }
           break;
         case 9:
           MyReligion_Bean case9_bean = ReligionLogic.getUserReligion(userid);
           if (case9_bean != null)
             reach = true;
           else {
             canupdate = false;
           }
           break;
         case 10:
           int case10_t_user = SchoolLogic.getUserTeacher(userid);
           if (case10_t_user > 0)
           {
             reach = true;
           }
           else canupdate = false;
 
           break;
         case 11:
           ArrayList case11_list = SchoolLogic.getUserList_By_T(userid);
           if ((case11_list != null) && (case11_list.size() >= reachNum)) {
             reach = true;
             bean.setNum(reachNum);
           } else {
             int case11_num = 0;
             if (case11_list != null) {
               case11_num = case11_list.size();
             }
             if (case11_num > bean.getNum())
               bean.setNum(case11_num);
             else {
               canupdate = false;
             }
           }
           break;
         case 19:
         case 20:
           if (num >= reachNum)
             reach = true;
           else {
             canupdate = false;
           }
           break;
         case 31:
           int case31_t_user = 0;
           try {
             case31_t_user = TitleLogic.getUserYear(userid).getYear();
           } catch (Exception localException) {
           }
           if (case31_t_user > reachNum)
           {
             reach = true;
           }
           else canupdate = false;
           break;
         }
 
         break;
       case 7:
       case 15:
       case 16:
       case 23:
       case 26:
       case 29:
       case 30:
       case 32:
         tnum = bean.getNum() + num;
         if (tnum >= bean.getReachNum()) {
           reach = true;
         }
         break;
       case 27:
         if (tmpId != bean.getTmpId()) {
           tnum = bean.getNum() + num;
           if (tnum >= bean.getReachNum())
             reach = true;
         }
         else {
           canupdate = false;
         }
         break;
       }
       if (canupdate)
         if (reach) {
           updateUserAccBean(userid, bean.getId(), bean.getState(), 2, bean.getReachNum(), tmpId);
         }
         else
           updateUserAccBean(userid, bean.getId(), bean.getState(), endCheckState, tnum, tmpId);
     }
   }
 
   public static void updateUserAccBean(int userid, int accid, int state, int checkState, int num, int tmpId)
   {
     AccomplishmentDAO.updateUserAcc(userid, accid, state, checkState, num, tmpId);
     cleanUserAccList(userid);
   }
 
   public static void insertUserAccBean(int userid, int accid) {
     AccomplishmentDAO.insertUserAcc(userid, accid);
     cleanUserAccList(userid);
   }
 
   public static ArrayList<AccomplishmentBean> getUserAccList(int userid, int state)
   {
     ArrayList list = null;
     String key = "sanguo_user_accList|" + userid + "|" + state;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = AccomplishmentDAO.getUserAccList(userid, state);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<AccomplishmentBean> getUserAccPointList()
   {
     ArrayList list = null;
     String key = "sanguo_user_accPointList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = AccomplishmentDAO.getUserAccPointList(getSumAccPoint());
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void cleanUserAccList(int userid)
   {
     String key = "sanguo_user_accList|" + userid + "|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "sanguo_user_accList|" + userid + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "sanguo_user_accList|" + userid + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static AccomplishmentBean getUserAccBean(int userid, int m, int t) {
     ArrayList list = getUserAccList(userid, 0);
     for (AccomplishmentBean bean : list) {
       if (t == 0) {
         if (bean.getReachType() == m) {
           return bean;
         }
       }
       else if (bean.getId() == m) {
         return bean;
       }
     }
 
     return null;
   }
 
   public static int getBonus(Session ses, int accId)
   {
     int userid = ses.getRoleid();
     AccomplishmentBean bean = getUserAccBean(userid, accId, 1);
     if ((bean != null) && (bean.getCheckState() == 2) && (bean.getState() == 0))
     {
       updateUserAccBean(userid, bean.getId(), 1, 2, bean.getReachNum(), bean.getTmpId());
 
       int bonus = bean.getBonus();
       int bonusType = bean.getBonusType();
       int point = bean.getPoint();
       if (bonusType == 1) {
         User.increateRoleExp(userid, bonus);
         User.reloadUserRole(userid);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
       }
       updateUserAccPointBean(userid, point);
 
       if (accId == 17) {
         SanGuoUtil.playerUpgrade_spec_oper(ses, 6);
       }
 
       if (bean.getReachPushAchId() > 0) {
         insertUserAccBean(userid, bean.getReachPushAchId());
         checkReachAccomplishment(ses);
         return bean.getReachPushAchId();
       }
       return 0;
     }
 
     return -1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.AccomplishmentLogic
 * JD-Core Version:    0.6.2
 */