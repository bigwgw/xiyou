 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HorseType;
import com.game.xiyou.bean.MyGoodsBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.HorseDAO;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.HorseLogic;
 import com.game.xiyou.logic.SanGuoLogic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.TransformLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestHorse
 {
   public static void send_horse_main(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int rideFlag = req.getP1();
     int horseId = req.getP2();
     int trainFlag = req.getP3();
     int lastpage = req.getP5();
     String trainStr = null;
 
     gpPack.setPage_id(4419);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑");
     gpPack.setImgId(0);
     gpPack.setPage_style(2);
     gpPack.setRtn_act_id(0);
 
     if (lastpage != 0) {
       gpPack.setRtn_act_id(lastpage);
     }
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (1 == rideFlag)
     {
       HorseLogic.setHorseRest(ses.getRoleid(), horseId);
       User.updateRolePower(ses);
     }
     else if (2 == rideFlag)
     {
       HorseLogic.setHorseRide(ses.getRoleid(), horseId);
       User.updateRolePower(ses);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("骑乘中:");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     HorseBean rideHorse = HorseLogic.getMyRideHorse(ses.getRoleid());
     byte b;
     if (rideHorse == null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       if (1 == trainFlag)
       {
         trainStr = HorseLogic.training(ses.getRoleid(), horseId);
         RequestProcess.sendMsgBox(rps, trainStr);
       } else if (2 == trainFlag)
       {
         RequestProcess.sendMsgBox_Sel_Type3(rps, "坐骑转职后提升0.1的成长率等级降为0级,确定转职吗?", "确定", 4419, req.getP1(), req.getP2(), 3, 0, 0, "取消", 4419, req.getP1(), req.getP2(), 0, 0, 0);
       }
       else if (3 == trainFlag)
       {
         String transformStr = TransformLogic.horseTransform(ses.getSid(), horseId);
         RequestProcess.sendMsgBox(rps, transformStr);
         HorseLogic.terminateHorseCache(ses.getRoleid(), horseId);
         rideHorse = HorseLogic.getMyRideHorse(ses.getRoleid());
       }else if(4==trainFlag) {
    	   MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 488);
    	   if (mgb != null) {
    		   HorseBean bean = HorseDAO.getMyHorseById(ses.getRoleid(), horseId);
    		   if (bean == null)
    		     {
    			   RequestProcess.sendMsgBox(rps, "你没有坐骑。");
    			   return;
    		     }
    		   UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
    		     if ((bean.getLvl() >= user.getLvl() + 10) && (
    		       ((User.getTransformTimes(user.getRoletype()) == 0) && (bean.getTypeid() <= 3)) || 
    		       ((User.getTransformTimes(user.getRoletype()) == 1) && (bean.getTypeid() == 4)) || 
    		       (User.getTransformTimes(user.getRoletype()) == bean.getTransform())))
    		     {
    		       RequestProcess.sendMsgBox(rps, "您的坐骑已经高于本人10级,暂时不能获得经验");
    		       return;
    		     }
    		   if (Goods_Logic.userAddGoods(ses.getRoleid(), 488, -1, 488) == 1) {
    			   HorseLogic.increateExp(ses.getRoleid(), horseId, 10000);
    			   RequestProcess.sendMsgBox(rps, "坐骑获得10000经验。");
    		   }else {
    			   RequestProcess.sendMsgBox(rps, "系统错误。");
    		   }
    		  
    	   }else {
    		   RequestProcess.sendMsgBox(rps, "你没有这个道具了。");
    	   }
       }
       
       
       
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(100);
       gpibean.setContent("");
       gpibean.setAct_id(0);
       gpibean.setP1(User.getModeid(ses.getSid()) + 2000000);
       gpibean.setP2(User.getArm_id(ses.getSid()) + 3000000);
       gpibean.setP3(Integer.valueOf(rideHorse.getImg()).intValue());
       byte r = -1;
       byte g = 88;
       b = -128;
 
       int c = r << 24;
       c |= g << 16;
       c |= b;
       gpibean.setP4(c);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       if (rideHorse.getTransform() == 1) {
         String ss = "转.";
         gpibean.setContent(ss + rideHorse.getName());
       } else {
         gpibean.setContent(rideHorse.getName());
       }
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4422);
       gpibean.setP1(rideHorse.getId());
       gpibean.setP5(req.getAct_id());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("休息");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4419);
       gpibean.setP1(1);
       gpibean.setP2(rideHorse.getId());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("训练");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4419);
       gpibean.setP2(rideHorse.getId());
       gpibean.setP3(1);
       gpPack.list.add(gpibean);
       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 488);
       if(mgb!=null) {
    	   gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("培养");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(4419);
           gpibean.setP2(rideHorse.getId());
           gpibean.setP3(4);
           gpPack.list.add(gpibean);
       }
       if ((rideHorse.getTransform() == 0) && (rideHorse.getLvl() == 100)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("转职");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(4419);
         gpibean.setP2(rideHorse.getId());
         gpibean.setP3(2);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("级别:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(rideHorse.getLvl()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (rideHorse.getLvl() < 100)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("升级所需经验:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(SanGuoLogic.getNextLvlNeedExpCount(rideHorse.getLvl()) - rideHorse.getExp()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       HorseType type = HorseLogic.getHorseType(rideHorse.getHorse_type());
       if (type.isHpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("气血:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(HorseLogic.getHorseHp(rideHorse.getHorse_type(), rideHorse.getLvl(), rideHorse.getHp_p(), rideHorse.getCzl())));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (type.isMpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("法力:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(HorseLogic.getHorseMp(rideHorse.getHorse_type(), rideHorse.getLvl(), rideHorse.getMp_p(), rideHorse.getCzl())));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (type.isApEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("攻击力:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(HorseLogic.getHorseAp(rideHorse.getHorse_type(), rideHorse.getLvl(), rideHorse.getAp_p(), rideHorse.getCzl())));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (type.isSpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("速度:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(HorseLogic.getHorseSp(rideHorse.getHorse_type(), rideHorse.getSp_p(), rideHorse.getCzl())));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("休息中:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList<HorseBean> myHorseList = HorseLogic.getMyRestHorse(ses.getRoleid());
     if ((myHorseList == null) || (myHorseList.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (HorseBean curHorse : myHorseList)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(curHorse.getName());
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(4422);
         gpibean.setP1(curHorse.getId());
         gpibean.setP5(req.getAct_id());
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("骑乘");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(4419);
         gpibean.setP1(2);
         gpibean.setP2(curHorse.getId());
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("培养说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(4420);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("坐骑介绍");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(4421);
     gpibean.setP5(req.getAct_id());
     gpPack.list.add(gpibean);
 
     if (rideFlag != 0) {
       RequestProcess.sendUserInfo(req, rps, ses);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_horse_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int lastpage = req.getP5();
 
     gpPack.setPage_id(4420);
     gpPack.setPage_type(1);
     gpPack.setTitle("培养说明");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     if (lastpage != 0) {
       gpPack.setRtn_act_id(lastpage);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1. 任何玩家均可领取普通免费坐骑");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.vip2玩家可免费领取vip坐骑");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.Vip坐骑升级至30级时即可以申请升级为神兽坐骑");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.玩家骑乘所选坐骑，即可通过喂养、打怪升级战斗、比赛活动中为坐骑升级");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_horse_catalogue(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int typeId = req.getP1();
     int lastPage = req.getP5();
     int usedLineCnt = 0;
     String topInfo = "100级可增加";
 
     gpPack.setPage_id(4421);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑介绍");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (typeId == 0)
     {
       if (lastPage != 0)
       {
         gpPack.setRtn_act_id(lastPage);
       }
     }
     else
     {
       gpPack.setRtn_p5(lastPage);
       gpPack.setRtn_act_id(4421);
     }
 
     if (typeId != 0)
     {
       HorseType type = HorseLogic.getHorseType(typeId);
       if (type == null)
       {
         return;
       }
 
       gpPack.setImgPath(type.getImg().replaceAll("jpg", "sgp"));
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(type.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type.isHpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("气血初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getHp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseHp(type.getId(), 100, 100, type.getCzl_ini()) + "气血";
       }
 
       if (type.isMpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("法力初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getMp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseMp(type.getId(), 100, 100, type.getCzl_ini()) + "法力";
       }
 
       if (type.isApEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("攻击初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getAp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseAp(type.getId(), 100, 100, type.getCzl_ini()) + "攻击";
       }
 
       if (type.isSpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("速度初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getSp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseSp(type.getId(), 100, type.getCzl_ini()) + "速度";
       }
 
       if (usedLineCnt < 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent(type.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(topInfo);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     ArrayList<HorseType> horseTypeList = HorseLogic.getHorseTypeList();
     if ((horseTypeList == null) || (horseTypeList.size() == 0))
     {
       return;
     }
 
     for (HorseType curHorseType : horseTypeList)
     {
       int buttonType = 0;
       if (1 == curHorseType.getTypeid())
       {
         buttonType = 63;
       }
       else if (2 == curHorseType.getTypeid())
       {
         buttonType = 62;
       }
       else
       {
         int roleType = User.getRoleType(ses.getSid());
         if (roleType < 10)
         {
           continue;
         }
 
         buttonType = 60;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(buttonType);
       gpibean.setContent(curHorseType.getName());
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4421);
       gpibean.setP1(curHorseType.getId());
       gpibean.setP5(lastPage);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_userhorse_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int horseId = req.getP1();
     int lastPage = req.getP5();
     String horseImg = null;
     String transformStr = new String();
     String trainStr = new String();
 
     gpPack.setPage_id(4422);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑信息");
     gpPack.setPage_style(2);
     gpPack.setRtn_act_id(lastPage);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     HorseBean horse = HorseLogic.getHorseById(horseId);
     if (horse == null)
     {
       return;
     }
 
     if (780 == lastPage)
     {
       gpPack.setRtn_p1(horse.getRole_id());
     }
 
     gpPack.setImgPath(horse.getImg().replaceAll("jpg", "sgp"));
 
     if (horse.getTransform() == 0)
     {
       transformStr = "";
     }
     else
     {
       transformStr = "(" + Integer.toString(horse.getTransform()) + "转)";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(transformStr + horse.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(18);
     gpibean.setContent("级别:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(18);
     gpibean.setContent(Integer.toString(horse.getLvl()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     HorseType type = HorseLogic.getHorseType(horse.getHorse_type());
     if (type.isHpEffect())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("气血:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(HorseLogic.getHorseHp(horse.getHorse_type(), horse.getLvl(), horse.getHp_p(), horse.getCzl())));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (type.isMpEffect())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("法力:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(HorseLogic.getHorseMp(horse.getHorse_type(), horse.getLvl(), horse.getMp_p(), horse.getCzl())));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (type.isApEffect())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("攻击力:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(HorseLogic.getHorseAp(horse.getHorse_type(), horse.getLvl(), horse.getAp_p(), horse.getCzl())));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (type.isSpEffect())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("速度:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(HorseLogic.getHorseSp(horse.getHorse_type(), horse.getSp_p(), horse.getCzl())));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (horse.getLvl() < 100)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("升级所需经验:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent(Integer.toString(SanGuoLogic.getNextLvlNeedExpCount(horse.getLvl()) - horse.getExp()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_horse_stable(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
     int state = req.getP5();
 
     gpPack.setPage_id(4423);
     gpPack.setPage_type(1);
     gpPack.setTitle("弼马温");
     gpPack.setPage_style(9);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (state == 1000)
       gpPack.list = RequestTab.send_horse_list_lvlup(req, rps, ses);
     else {
       gpPack.list = RequestTab.send_horse_list_get(req, rps, ses);
     }
 
     if (gpPack.list != null)
       rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void lingqu_horse(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int typeId = req.getP1();
     String buyStr = new String();
 
     if (typeId != 0)
     {
       buyStr = HorseLogic.buyHorse(ses.getRoleid(), typeId, ses.getUserRole().getRoletype() % 10);
       RequestProcess.sendMsgBox(rps, buyStr);
     }
   }
 
   public static void lvlup_horse(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int typeId = req.getP2();
     int state = req.getP3();
     String buyStr = new String();
 
     if (state == 0) {
       RequestProcess.sendMsgBox_Sel(rps, "您确定花费4980金砖升级您的vip坐骑为神兽吗？", "确定", 4425, id, typeId, 1, 0, 0);
       return;
     }
 
     if ((state == 1) && 
       (typeId != 0) && (id != 0))
     {
       buyStr = HorseLogic.transform(ses.getRoleid(), ses.getUserRole().getRoletype(), id);
       RequestProcess.sendMsgBox(rps, buyStr);
     }
   }
 
   public static void send_horse_train(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int horseId = req.getP1();
     String trainStr = null;
 
     gpPack.setPage_id(4424);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑训练");
     gpPack.setPage_style(9);
     gpPack.setRtn_act_id(4419);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     trainStr = HorseLogic.training(ses.getRoleid(), horseId);
     if (trainStr == null)
     {
       trainStr = "训练失败,请稍后重试";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(trainStr);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_horse_list_all(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
     int lastpage = req.getP5();
 
     gpPack.setPage_id(4423);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑");
     gpPack.setPage_style(9);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (lastpage != 0) {
       gpPack.setRtn_act_id(lastpage);
     }
 
     gpPack.list = RequestTab.send_horse_list_all(req, rps, ses);
 
     if (gpPack.list != null)
       rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_horse_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int typeId = req.getP1();
     int lastPage = req.getP5();
     int usedLineCnt = 0;
     String topInfo = "100级可增加";
 
     gpPack.setPage_id(4426);
     gpPack.setPage_type(1);
     gpPack.setTitle("坐骑介绍");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (lastPage != 0)
     {
       gpPack.setRtn_act_id(lastPage);
     }
 
     ArrayList list = HorseLogic.getHorseTypeList();
 
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         HorseType bean = (HorseType)list.get(i);
 
         if ((i >= 0) && (i < 3)) {
           if (i != 2) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(73);
             gpibean.setContent(bean.getName());
             if (i == 0)
               gpibean.setIs_NewLine(1);
             else {
               gpibean.setIs_NewLine(0);
             }
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" ");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(73);
             gpibean.setContent(bean.getName());
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
           }
         } else if ((i >= 3) && (i < 6)) {
           if (i != 5) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(75);
             gpibean.setContent(bean.getName());
             if (i == 3)
               gpibean.setIs_NewLine(3);
             else {
               gpibean.setIs_NewLine(0);
             }
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" ");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(75);
             gpibean.setContent(bean.getName());
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
           }
         } else if ((i >= 6) && (i < 10)) {
           if (i != 9) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             if ((i == 6) || (i == 8))
               gpibean.setIs_NewLine(1);
             else {
               gpibean.setIs_NewLine(0);
             }
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" ");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(4426);
             gpibean.setP1(bean.getId());
             gpibean.setP5(lastPage);
             gpPack.list.add(gpibean);
           }
         }
         else if (i == 11) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(4426);
           gpibean.setP1(bean.getId());
           gpibean.setP5(lastPage);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" ");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(4426);
           gpibean.setP1(bean.getId());
           gpibean.setP5(lastPage);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     if (typeId == 0) {
       typeId = 1;
     }
 
     if (typeId != 0)
     {
       HorseType type = HorseLogic.getHorseType(typeId);
       if (type == null)
       {
         return;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(100);
       gpibean.setContent("");
       gpibean.setAct_id(0);
       gpibean.setP1(0);
       gpibean.setP2(0);
       gpibean.setP3(Integer.valueOf(type.getImg()).intValue());
       byte r = -1;
       byte g = 88;
       byte b = -128;
 
       int c = r << 24;
       c |= g << 16;
       c |= b;
       gpibean.setP4(c);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(type.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type.isHpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("气血初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getHp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseHp(type.getId(), 100, 100, type.getCzl_ini()) + "气血";
       }
 
       if (type.isMpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("法力初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getMp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseMp(type.getId(), 100, 100, type.getCzl_ini()) + "法力";
       }
 
       if (type.isApEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("攻击初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getAp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseAp(type.getId(), 100, 100, type.getCzl_ini()) + "攻击";
       }
 
       if (type.isSpEffect())
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("速度初值:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(Integer.toString(type.getSp_ini()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         usedLineCnt++;
         topInfo = topInfo + HorseLogic.getHorseSp(type.getId(), 100, type.getCzl_ini()) + "速度";
       }
 
       if (usedLineCnt < 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent(type.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(topInfo);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_zhuanzhi_horse(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     gpPack.setPage_id(4427);
     gpPack.setPage_type(1);
     gpPack.setTitle("转职坐骑");
     gpPack.setPage_style(9);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.list = RequestTab.send_zhuanzhi_horse_list(req, rps, ses);
 
     if (gpPack.list != null)
       rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void buy_zhuanzhi_horse(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int typeId = req.getP1();
     int state = req.getP2();
     String buyStr = new String();
 
     if (state == 100) {
       RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要以9980金砖购买转职坐骑么?", "确定", 
         4428, typeId, 0, 0, 0, 0, "取消", 4427, 0, 0, 0, 0, 0);
       return;
     }
 
     if (typeId != 0)
     {
       buyStr = HorseLogic.buyzhuanzhihorse(ses.getRoleid(), typeId, ses.getUserRole().getRoletype());
       RequestProcess.sendMsgBox(rps, buyStr);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestHorse
 * JD-Core Version:    0.6.2
 */