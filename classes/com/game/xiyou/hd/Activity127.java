 package com.game.xiyou.hd;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.pay.PayDAO;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.Hashtable;
 
 public class Activity127 extends ActivityBase
 {
   private int roleid;
   private long sg_userid;
   private int type;
   private int cln_cid;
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
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public void setCln_cid(int cln_cid)
   {
     this.cln_cid = cln_cid;
   }
 
   public boolean prize()
   {
     return false;
   }
 
   public String getPrize()
   {
     Session ses = Session.getSession(this.roleid);
     if (ses == null) {
       return "请重新登录";
     }
     if (this.sg_userid <= 0L) {
       return "账号错误";
     }
 
     if (!SanGuoUtil.isHFCid(this.cln_cid)) {
       return "您使用的不是官网(17hf.cn)下载的客户端";
     }
 
     UserBean userBean = PayDAO.getUserCid(this.roleid);
     if (userBean == null) {
       return "系统错误，请稍后再试";
     }
 
     if (!SanGuoUtil.isHFCid(userBean.getId())) {
       return "您使用的不是官网版本注册的账号";
     }
 
     int rmb = PayDAO.getHFPayCountBeforeOn25th(this.roleid);
     if (rmb < 300) {
       return "您当月25日前充值未达到300元,还差" + (300 - rmb) + "元可以领取流量券";
     }
 
     int p_count = PayDAO.getRolePayMonthPrizeCount(this.roleid, 7);
     if ((p_count < 0) || (p_count >= 1)) {
       return "您已经成功申请,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候";
     }
 
     String message = "";
 
     if (this.type == 1) {
       String str = HDLogic.checkEntryPhone(this.edit);
       if (str != null) {
         return str;
       }
 
       PhoneValidation myPhone = (PhoneValidation)HD.validations.get(Integer.valueOf(ses.getRoleid()));
       if (myPhone != null) {
         if (System.currentTimeMillis() - myPhone.getSave_time() < 600000L) {
           return "短信已发送至您的手机，请耐心等待";
         }
         HD.validations.remove(Integer.valueOf(ses.getRoleid()));
       }
 
       String validation = InnLogic.getValidation();
 
       String msg = "您好！您的验证码是" + validation + "，请到游戏里输入验证码领取免费流量";
       int rtn = InnLogic.insertSendSms(msg, this.edit);
       if (rtn == 1)
       {
         PhoneValidation bean = new PhoneValidation();
         bean.setPhone(this.edit);
         bean.setNumber(validation);
         bean.setSave_time(System.currentTimeMillis());
         bean.setActId(127);
         HD.validations.put(Integer.valueOf(ses.getRoleid()), bean);
 
         return "验证码将会在2分钟之内发送至您的手机,请注意查收！";
       }if (rtn == -99)
         return "超过每日发送上限";
     }
     else if (this.type == 2) {
       if (HD.validations.containsKey(Integer.valueOf(this.roleid))) {
         PhoneValidation validation = (PhoneValidation)HD.validations.get(Integer.valueOf(this.roleid));
         if (validation == null) {
           return "请填写手机号获取验证码";
         }
         if ((this.edit.equals(validation.getNumber())) && (validation.getActId() == 127)) {
           int rtn = PayDAO.updateRolePayMonthPrizeCount(this.roleid, 7);
           if (rtn != 1) {
             return "系统错误，请重新输入验证码";
           }
           HDDAO.addPlayerPhoneFlow(this.sg_userid, this.roleid, validation.getPhone());
           HD.validations.remove(Integer.valueOf(this.roleid));
           message = "申请成功,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候";
           ChatLogic.addSystemMessage(this.roleid, "申请成功,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候");
         } else {
           message = "验证码错误，请重新输入";
         }
       } else {
         message = "请重新获取验证码";
       }
     }
 
     return message;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.hd.Activity127
 * JD-Core Version:    0.6.2
 */