 package com.game.xiyou.hd;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.HDPhoneFlow;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.Hashtable;
 
 public class Activity128 extends ActivityBase
 {
   private int num;
   private int roleid;
   private long sg_userid;
   private int type;
   private String edit;
 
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
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public boolean prize()
   {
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
 
     if (!HDUtil.isNewRole(ses.getSid(), this.roleid, 128)) {
       return "您不是活动期间注册的角色";
     }
 
     HDPhoneFlow pf = HDLogic.getMyPhoneFlow(this.sg_userid);
     if ((pf != null) && (pf.getState() == 1)) {
       return "您已经成功申请,下月1日开始7日内流量赠送到位，会有短信通知，请您耐心等候~";
     }
 
     BindPhoneRole bp = InnLogic.getBingingPhoneInfo(this.sg_userid);
     if ((bp != null) && (this.edit.length() > 8) && (!this.edit.equals(bp.getPhone()))) {
       return "您填写的手机号和该账号绑定的手机号不一致哦";
     }
 
     int count = HDLogic.getAllPhoneFlowCount();
     if (count <= 0) {
       return "非常遗憾，1000份免费流量已发放完毕";
     }
 
     if (this.type == 1) {
       String str = HDLogic.checkEntryPhone(this.edit);
       if (str != null) {
         return str;
       }
 
       PhoneValidation myPhone = (PhoneValidation)HD.validations.get(Integer.valueOf(ses.getRoleid()));
       if (myPhone != null) {
         if (System.currentTimeMillis() - myPhone.getSave_time() < 180000L) {
           return "短信已发送至您的手机，请耐心等待";
         }
         HD.validations.remove(Integer.valueOf(ses.getRoleid()));
       }
 
       long p_sgUserId = InnDAO.getSgUserIdByPhone(this.edit);
       if ((p_sgUserId != 0L) && (this.sg_userid != p_sgUserId)) {
         return "该手机号已被其它账号绑定了哦";
       }
 
       String validation = InnLogic.getValidation();
 
       String msg = "您好！您的验证码是" + validation + "，请到游戏里输入验证码参加冲级领流量活动";
       int rtn = InnLogic.insertSendSms(msg, this.edit);
       if (rtn == 1) {
         PhoneValidation bean = new PhoneValidation();
         bean.setPhone(this.edit);
         bean.setNumber(validation);
         bean.setSave_time(System.currentTimeMillis());
         bean.setActId(128);
         HD.validations.put(Integer.valueOf(ses.getRoleid()), bean);
         return "验证码将会在2分钟之内发送至您的手机,请注意查收！";
       }if (rtn == -99)
         return "超过每日发送上限";
     }
     else if (this.type == 2) {
       PhoneValidation validation = (PhoneValidation)HD.validations.get(Integer.valueOf(this.roleid));
       if (validation == null) {
         return "请填写手机号获取验证码";
       }
 
       if ((!this.edit.equals(validation.getNumber())) || (validation.getActId() != 128)) {
         return "验证码错误，请重新输入";
       }
 
       HD.validations.remove(Integer.valueOf(this.roleid));
       int rtn = HDDAO.addCJPhoneFlow(this.sg_userid, this.roleid, validation.getPhone());
       if (rtn < 1) {
         return "该手机号已领取过免费流量";
       }
       message = "报名申请成功,不要忘记40级后来找我领取免费流量哦!";
       ChatLogic.addSystemMessage(this.roleid, message);
     } else if (this.type == 3) {
       if (User.getLvl(this.roleid) < 40) {
         return "40级才可以领取免费流量,先到先得";
       }
       if (pf == null) {
         return "您没有报名申请免费流量";
       }
       if ((bp == null) || (bp.getState() == 1) || (bp.getState() == 3)) {
         return "您没有绑定手机号哦(提示:请去系统->功能设置里 绑定报名时申请的手机号)";
       }
       if (!pf.getPhone().equals(bp.getPhone())) {
         return "报名申请的手机号和绑定的手机号不一致";
       }
       int flow_count = HDDAO.getAllPhoneFlowCount();
       if (flow_count >= 1000) {
         HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT = 0;
         return "非常遗憾，1000份免费流量已发放完毕";
       }
 
       int rtn = HDDAO.updateCJPhoneFlowState(pf.getPhone());
       FluctuantCache.getInstance().terminateCacheObject("getMyPhoneFlow|" + this.sg_userid);
       if (rtn < 1) {
         return "该手机号已领取过免费流量";
       }
       HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT -= 1;
       message = "申请成功,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候";
       ChatLogic.addSystemMessage(this.roleid, "申请成功,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候");
     }
     return message;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.hd.Activity128
 * JD-Core Version:    0.6.2
 */