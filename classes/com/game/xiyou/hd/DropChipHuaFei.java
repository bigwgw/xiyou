 package com.game.xiyou.hd;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import java.util.Hashtable;
 
 public class DropChipHuaFei extends ActivityBase
 {
   private int num;
   private int roleid;
   private long sg_userid;
   private int type;
   private String edit;
 
   public DropChipHuaFei(int roleid)
   {
     this.roleid = roleid;
   }
 
   public void setSg_userid(long sg_userid)
   {
     this.sg_userid = sg_userid;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public void setEdit(String edit)
   {
     this.edit = edit;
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
     if (User.getLvl(this.roleid) < 10) {
       return false;
     }
     if (!FunctionSettingLogic.getHDStateFromMaster(111)) {
       return false;
     }
     if (HDUtil.isNewRole(session.getSid(), this.roleid, 111)) {
       boolean addchip = false;
       int count = HDLogic.getPlayerActivityRewardLogs(this.roleid, 111);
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
         int add = HDDAO.updatePlayerRewardLogsByRoleidType(this.roleid, 111);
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
     if (this.sg_userid <= 0L) {
       return "账号错误";
     }
 
     if (this.type == 1) {
       message = HDLogic.getPhoneMessage(ses, this.edit, this.sg_userid);
     } else if (this.type == 2) {
       if ((HD.validations.size() > 0) && (HD.validations.containsKey(Integer.valueOf(this.roleid)))) {
         PhoneValidation validation = (PhoneValidation)HD.validations.get(Integer.valueOf(this.roleid));
         if (this.edit.equals(validation.getNumber())) {
           int rtn = HDDAO.addPlayerPhone(this.sg_userid, this.roleid, User.getRoleName(ses.getSid()), validation.getPhone());
           if (rtn == 1) {
             message = "报名成功,不要忘记完成任务后来找我领取10元话费哦!";
             ChatLogic.addSystemMessage(this.roleid, message);
           } else if (rtn == -1) {
             message = "抱歉,该手机号已经获得过奖励！";
           } else {
             message = "该手机号已经获得过奖励！";
           }
           HD.validations.remove(Integer.valueOf(this.roleid));
         } else {
           message = "验证码错误，请重新输入";
         }
       } else {
         HD.validations.remove(Integer.valueOf(this.roleid));
         message = "请重新获取验证码";
       }
     } else if (this.type == 3) {
       int count = HDLogic.getPlayerActivityRewardLogs(ses.getRoleid(), 111);
       if (count >= 10) {
         if (User.getLvl(this.roleid) >= 35) {
           int huafei_count = HDDAO.getAllHuaFeiCount();
           if (huafei_count < 1000) {
             int rtn1 = HDLogic.updatePhoneState(this.sg_userid, 1);
             if (rtn1 == 1)
               message = "您已成功兑换到10元话费,活动结束后一周内发奖充值，您会收到成功充值的确认短消息";
           }
           else {
             message = "抱歉，话费已全部发放完毕";
           }
         } else {
           message = "您的等级不够,需要35级才能领取10元话费";
         }
       }
       else message = "不好意思,您还没有集齐10个话费礼券碎片,赶快去打怪获得吧!";
     }
 
     return message;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.hd.DropChipHuaFei
 * JD-Core Version:    0.6.2
 */