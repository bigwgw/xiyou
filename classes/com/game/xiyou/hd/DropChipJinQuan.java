 package com.game.xiyou.hd;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.pay.JinQuanService;
 
 public class DropChipJinQuan extends ActivityBase
 {
   private int num;
   private int roleid;
   private long skyid;
 
   public DropChipJinQuan(int roleid)
   {
     this.roleid = roleid;
   }
 
   public void setSkyId(long skyid)
   {
     this.skyid = skyid;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public boolean prize()
   {
     Session session = Session.getSession(this.roleid);
     if (session == null) {
       return false;
     }
     if ((User.getLvl(this.roleid) < 10) || (!FunctionSettingLogic.getHDStateFromMaster(110))) {
       return false;
     }
 
     if (HDUtil.isNewRole(session.getSid(), this.roleid, 110)) {
       boolean addchip = false;
       int count = HDLogic.getPlayerActivityRewardLogs(this.roleid, 110);
       if (count == 0) {
         addchip = true;
       } else if ((count > 0) && (count < 10)) {
         int rand = SanGuoUtil.getRan(100);
         if (rand < 20)
         {
           addchip = true;
         }
       }
 
       if (addchip) {
         int add = HDDAO.updatePlayerRewardLogsByRoleidType(this.roleid, 110);
         if (add > 0) {
           this.num = (count + 1);
           return true;
         }
       }
     }
     return false;
   }
 
   public String getPrize()
   {
     String message = "";
     Session ses = Session.getSession(this.roleid);
     if (ses == null) {
       return "请重新登录";
     }
     if (this.skyid <= 0L) {
       return "账号错误";
     }
 
     int count = HDLogic.getPlayerActivityRewardLogs(this.roleid, 110);
     if (count >= 10) {
       if (User.getLvl(this.roleid) >= 35)
       {
         if (HDDAO.getFree_JinQuan_Card(this.skyid).booleanValue()) {
           return "该账号已经领取过奖励";
         }
 
         int lastCount = HDDAO.getAll_JINQUAN_Card_Count();
         if (lastCount < 1000) {
           if (HDDAO.insertJinQuanLogs(this.skyid, this.roleid, User.getRoleName(ses.getSid())) == 1) {
             int rtn = JinQuanService.addJinquanForKefu(this.roleid, 10);
             if (rtn == 2) {
               message = "您已成功兑换到10元汉风券";
               HD.DropChipJinQuan.FREE_CHECK_COUNT -= 1;
               ChatLogic.sendWordChat("玩家" + User.getRoleName(ses.getSid()) + "使用10个汉风金券碎片兑换到一张面额1000金砖的汉风金券");
             } else {
               message = "金券添加失败,请联系客服";
             }
           } else {
             message = "领取失败,请稍后再试";
           }
         } else {
           HD.DropChipJinQuan.FREE_CHECK_COUNT = 0;
           message = "不好意思,汉风券已全部发完.下次再努力!";
         }
       } else {
         message = "需要35级以上才能兑换一张10元汉风金券";
       }
     }
     else message = "您的碎片不够,需要10个汉风金券碎片才能兑换一张10元汉风金券,赶快去打怪获得吧!";
 
     return message;
   }
 
   public static int getAll_Chip_JinQuan_Count()
   {
     if (System.currentTimeMillis() - HD.DropChipJinQuan.FREE_CHECK_TIME > 20000L)
     {
       int lastCount = HDDAO.getAll_JINQUAN_Card_Count();
 
       HD.DropChipJinQuan.FREE_CHECK_TIME = System.currentTimeMillis();
       if (lastCount >= 1000)
         HD.DropChipJinQuan.FREE_CHECK_COUNT = 0;
       else {
         HD.DropChipJinQuan.FREE_CHECK_COUNT = 1000 - lastCount;
       }
     }
     return HD.DropChipJinQuan.FREE_CHECK_COUNT;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.hd.DropChipJinQuan
 * JD-Core Version:    0.6.2
 */