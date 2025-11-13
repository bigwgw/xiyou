 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MailBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.MailDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class MailLogic
 {
   private static String sync = "";
 
   public static String deleteMailAttachment(String sid, int mailid, int thingtype, int thingid)
   {
     synchronized (sync)
     {
       String message = null;
       Session ses = Session.getSession(sid);
       if (ses != null) {
         MailBean mail = getSendMailDetail(mailid, 
           ses.getRoleid());
         if (mail != null) {
           Attachment attach = MailDAO.getMailAttachment(mailid, 
             thingtype, thingid);
           if ((attach != null) && (attach.getState() == 0)) {
             boolean allowdelete = false;
             if (attach.getThingtype() == 0) {
               allowdelete = true;
             } else if (attach.getThingtype() == 1) {
               Goods_Bean gb = Goods_Logic.getGoodsInfo(attach
                 .getThingid());
 
               if (TempLogic.getUserSpace(sid) >= gb.getWeight() * 
                 attach.getNum())
                 allowdelete = true;
               else
                 message = "你负重不够，无法删除物品.";
             }
             else if (attach.getThingtype() == 2) {
               Arming_Bean myarming = 
                 ArmingLogic.getArmingBeanByID(attach.getThingid(), 
                 1000);
 
               if (TempLogic.getUserSpace(sid) >= myarming
                 .getWeight() * attach.getNum())
                 allowdelete = true;
               else
                 message = "你负重不够，无法删除装备.";
             }
             else if (attach.getThingtype() == 5) {
               StoneBean bean = ArmingLogic.getStoneBeanByID(
                 attach.getThingid(), 1000);
               if (bean != null)
                 allowdelete = true;
             }
             else if (attach.getThingtype() == 3) {
               allowdelete = true;
             }
 
             if (allowdelete)
               if (MailDAO.deleteMailAttachment(mailid, thingtype, 
                 thingid))
                 switch (attach.getThingtype())
                 {
                 case 0:
                   TempLogic.userAddMoney(ses.getRoleid(), 
                     attach.getNum(), 37, 0, 0);
                   message = "已成功删除附件,返回你" + attach.getNum() + 
                     "银两!";
                   break;
                 case 1:
                   Goods_Bean goods = 
                     Goods_Logic.getGoodsInfo(attach.getThingid());
                   if (goods == null) break;
                   Goods_Logic.userAddGoods(
                     ses.getRoleid(), 
                     attach.getThingid(), 
                     attach.getNum(), 80);
                   message = "已成功删除附件,返回" + 
                     attach.getNum() + "个" + 
                     goods.getName() + "物品";
 
                   break;
                 case 2:
                   Arming_Bean arming = 
                     ArmingLogic.getArmingBeanByID(
                     attach.getThingid(), 1000);
                   if (arming == null) break;
                   ArmingLogic.updateArmingUser(1000, 
                     ses.getRoleid(), 
                     attach.getThingid(), 
                     arming.getType());
                   message = "已成功删除附件,返回" + 
                     attach.getNum() + "件" + 
                     arming.getName() + "装备";
 
                   break;
                 case 3:
                   CortegeBean bean = CortegeLogic.getMyCortege(
                     1000, attach.getThingid());
                   if (bean == null) break;
                   CortegeLogic.updateCortegeRoleID(1000, 
                     ses.getRoleid(), 
                     attach.getThingid());
                   message = "已成功删除附件,返还" + bean.getName();
 
                   break;
                 case 5:
                   StoneBean stonebean = 
                     ArmingLogic.getStoneBeanByID(
                     attach.getThingid(), 1000);
                   if (stonebean == null) break;
                   ArmingDAO.delUserStone(1000, 
                     attach.getThingid());
                   ArmingDAO.userAddStone(ses.getRoleid(), 
                     attach.getThingid());
                   ArmingLogic.clearUserStoneBufByUser(ses
                     .getRoleid());
 
                   ArmingLogic.clearUserStoneBufByUser(1000);
                   message = "已成功删除附件,返还" + 
                     stonebean.getName();
 
                   ArmingDAO.save_stone_log(ses.getRoleid(), attach.getThingid(), stonebean.getLevel(), 24);
                 case 4:
                 default:
                   break;
                 }
               else message = "删除失败,请重新操作！";
           }
           else
           {
             message = "没有该附件，删除失败！";
           }
         } else {
           message = "没有该邮件！";
         }
       }
       return message;
     }
   }
 
   public static String deleteMailAllAttachment(String sid, int mailid)
   {
     synchronized (sync)
     {
       String message = null;
       Session ses = Session.getSession(sid);
       if (ses != null)
       {
         ArrayList attachList = 
           MailDAO.getMailAttachment(mailid);
 
         if (MailDAO.deleteMailAllAttachment(mailid))
         {
           for (Attachment attach : attachList) {
             if (attach.getState() == 0) {
               boolean allowdelete = false;
               if (attach.getThingtype() == 0) {
                 allowdelete = true;
               } else if (attach.getThingtype() == 1) {
                 Goods_Bean gb = Goods_Logic.getGoodsInfo(attach
                   .getThingid());
 
                 if (TempLogic.getUserSpace(sid) >= gb
                   .getWeight() * attach.getNum())
                   allowdelete = true;
                 else
                   message = "你负重不够，无法删除物品.";
               }
               else if (attach.getThingtype() == 2) {
                 Arming_Bean myarming = 
                   ArmingLogic.getArmingBeanByID(attach.getThingid(), 
                   1000);
 
                 if (TempLogic.getUserSpace(sid) >= myarming
                   .getWeight() * attach.getNum())
                   allowdelete = true;
                 else
                   message = "你负重不够，无法删除装备.";
               }
               else if (attach.getThingtype() == 5) {
                 allowdelete = true;
               } else if (attach.getThingtype() == 3) {
                 allowdelete = true;
               }
 
               if (allowdelete)
                 switch (attach.getThingtype())
                 {
                 case 0:
                   TempLogic.userAddMoney(ses.getRoleid(), 
                     attach.getNum(), 37, 0, 0);
                   break;
                 case 1:
                   Goods_Bean goods = 
                     Goods_Logic.getGoodsInfo(attach.getThingid());
                   if (goods == null) continue;
                   Goods_Logic.userAddGoods(
                     ses.getRoleid(), 
                     attach.getThingid(), 
                     attach.getNum(), 80);
                   message = "已成功删除附件,返回" + 
                     attach.getNum() + "个" + 
                     goods.getName() + "物品";
 
                   break;
                 case 2:
                   Arming_Bean arming = 
                     ArmingLogic.getArmingBeanByID(
                     attach.getThingid(), 1000);
                   if (arming == null) continue;
                   ArmingLogic.updateArmingUser(1000, 
                     ses.getRoleid(), 
                     attach.getThingid(), 
                     arming.getType());
                   message = "已成功删除附件,返回" + 
                     attach.getNum() + "件" + 
                     arming.getName() + "装备";
 
                   break;
                 case 3:
                   CortegeBean bean = CortegeLogic.getMyCortege(
                     1000, attach.getThingid());
                   if (bean == null) continue;
                   CortegeLogic.updateCortegeRoleID(1000, 
                     ses.getRoleid(), 
                     attach.getThingid());
                   message = "已成功删除附件,返还" + bean.getName();
 
                   break;
                 case 5:
                   StoneBean stonebean = 
                     ArmingLogic.getStoneBeanByID(
                     attach.getThingid(), 1000);
                   if (stonebean == null) continue;
                   ArmingDAO.delUserStone(1000, 
                     attach.getThingid());
                   ArmingDAO.userAddStone(ses.getRoleid(), 
                     attach.getThingid());
                   ArmingLogic.clearUserStoneBufByUser(ses
                     .getRoleid());
 
                   ArmingLogic.clearUserStoneBufByUser(1000);
                   message = "已成功删除附件,返还" + 
                     stonebean.getName();
 
                   ArmingDAO.save_stone_log(ses.getRoleid(), attach.getThingid(), stonebean.getLevel(), 24);
                 case 4:
                 default:
                   break;
                 }
               else message = "删除失败,请重新操作！";
             }
           }
         }
         else {
           message = "删除失败！";
         }
       }
       return message;
     }
   }
 
   public static String takeAttachment(String sid, int mailid, int thingtype, int thingid, int confirmmoney)
   {
     synchronized (sync)
     {
       String message = null;
       Session ses = Session.getSession(sid);
       if (ses != null) {
         synchronized (ses.getRoleid().intern()) {
           MailBean mail = getReciveMailDetail(mailid, 
             ses.getRoleid());
           if (mail != null) {
             Attachment attach = MailDAO.getMailAttachment(mailid, 
               thingtype, thingid);
             if ((attach != null) && (attach.getState() == 0)) {
               boolean taked = false; boolean allowtakething = false;
               if (attach.getThingtype() == 0)
               {
                 TempLogic.userAddMoney(ses.getRoleid(), 
                   attach.getNum(), 37, 0, 0);
                 taked = true;
                 message = "成功提取" + attach.getNum() + "银两!";
               } else if ((attach.getMoney() > 0) && (
                 (confirmmoney == 0) || 
                 (confirmmoney < attach
                 .getMoney()))) {
                 message = "您输入银两不足，无法交易";
               } else if (attach.getThingtype() == 1) {
                 Goods_Bean gb = Goods_Logic.getGoodsInfo(attach
                   .getThingid());
 
                 if (TempLogic.getUserSpace(sid) >= gb.getWeight() * 
                   attach.getNum())
                   allowtakething = true;
                 else
                   message = "你负重不够，无法提取物品";
               }
               else if (attach.getThingtype() == 2) {
                 Arming_Bean myarming = 
                   ArmingLogic.getArmingBeanByID(attach.getThingid(), 
                   1000);
 
                 if (TempLogic.getUserSpace(sid) >= myarming
                   .getWeight() * attach.getNum())
                   allowtakething = true;
                 else
                   message = "你负重不够，无法提取装备";
               }
               else if (attach.getThingtype() == 5) {
                 allowtakething = true;
               } else if (attach.getThingtype() == 3) {
                 allowtakething = true;
               }
 
               if (allowtakething)
               {
                 if (User.getRoleSilver(ses.getRoleid()) >= attach
                   .getMoney())
                 {
                   if (TempLogic.userAddMoney(ses.getRoleid(), 
                     -attach.getMoney(), 38, 0, 0) == 1)
                   {
                     int money = attach.getMoney();
                     if (attach.getMoney() > 1000) {
                       money = SanGuoUtil.floatToint(attach
                         .getMoney() * 0.95F);
                     }
                     TempLogic.userAddMoney(mail.getFromid(), 
                       money, 38, 0, 0);
                     if (attach.getThingtype() == 1) {
                       Goods_Bean goods = 
                         Goods_Logic.getGoodsInfo(attach
                         .getThingid());
                       if (goods != null) {
                         Goods_Logic.userAddGoods(
                           ses.getRoleid(), 
                           attach.getThingid(), 
                           attach.getNum(), 81);
                         GoodsTradeLogic.back_user_jinquan(ses.getRoleid(), mail.getFromid(), attach.getThingid());
                         message = "成功提取" + attach.getNum() + 
                           "个" + goods.getName() + 
                           "物品";
                       }
                     } else if (attach.getThingtype() == 2) {
                       Arming_Bean arming = 
                         ArmingLogic.getArmingBeanByID(attach
                         .getThingid());
                       if (arming != null) {
                         ArmingLogic.updateArmingUser(1000, 
                           ses.getRoleid(), 
                           attach.getThingid(), 
                           arming.getType());
                         message = "成功提取" + arming.getName() + 
                           "装备";
                       }
                     } else if (attach.getThingtype() == 3) {
                       CortegeBean bean = 
                         CortegeLogic.getMyCortege(1000, 
                         attach.getThingid());
                       if (bean != null) {
                         CortegeLogic.updateCortegeRoleID(
                           1000, ses.getRoleid(), 
                           attach.getThingid());
                         if (bean.getSort() < 5)
                         {
                           if ((bean.getSort() < 5) && 
                             (bean.getLvl() > 40))
                           {
                             CortegeDAO.updateCortegeZCD(
                               attach.getThingid(), 
                               0);
                           }
 
                           CortegeDAO.updateCortegeMqd(
                             attach.getThingid(), 
                             SanGuoUtil.floatToint(bean
                             .getMqd() * 0.9F));
                         }
                         message = "成功提取" + bean.getName();
                       }
                     } else if (attach.getThingtype() == 5) {
                       StoneBean stonebean = 
                         ArmingLogic.getStoneBeanByID(
                         attach.getThingid(), 
                         1000);
                       if (stonebean != null) {
                         ArmingDAO.delUserStone(1000, 
                           attach.getThingid());
                         ArmingDAO.userAddStone(
                           ses.getRoleid(), 
                           attach.getThingid());
 
                         ArmingLogic.clearUserStoneBufByUser(ses
                           .getRoleid());
 
                         ArmingLogic.clearUserStoneBufByUser(1000);
                         message = "成功提取" + 
                           stonebean.getName();
 
                         ArmingDAO.save_stone_log(ses.getRoleid(), thingid, stonebean.getLevel(), 23);
                       }
                     }
 
                     taked = true;
                   } else {
                     message = "提取出错，请重新操作.";
                   }
                 }
                 else message = "你没有足够的银两提取该附件！";
 
               }
 
               if (taked)
                 MailDAO.setAttachmentTaked(mailid, thingtype, 
                   thingid);
             }
             else {
               message = "没有该附件或附件已被提取！";
             }
           } else {
             message = "没有该邮件！";
           }
         }
       }
       return message;
     }
   }
 
   public static String sendMail(String sid, String touser, String content, int pmoney)
   {
     String message = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       label410: synchronized (ses.getRoleid().intern()) {
         if (User.isFight(ses.getSid())) {
           message = "战斗中不能发送邮件.";
         } else if (!SanGuoUtil.SYS_IS_BUSY) {
           UserManager cache = User.getUserManagerCache(sid);
           if (cache != null)
           {
             if (System.currentTimeMillis() - 
               cache.getLastsendmailtime() > 15000L) {
               if (cache != null) {
                 cache.setLastsendmailtime(
                   System.currentTimeMillis());
               }
               int touserid = 0;
               boolean existUser = false;
               try
               {
                 touserid = Integer.parseInt(touser);
                 if (User.loadUserRole(touserid) != null)
                   existUser = true;
               }
               catch (NumberFormatException e) {
                 touserid = SanGuoLogic.getUserIdByName(touser);
                 if (touserid > 0) {
                   existUser = true;
                 }
               }
               if (existUser)
               {
                 Hashtable attachments = null;
                 MailBean bean = (MailBean)ses
                   .getAttribute("mailinfo");
                 if (pmoney > 0) {
                   Attachment attach = new Attachment(0, 0, 
                     pmoney, "银两", 0);
                   if (bean == null) {
                     bean = new MailBean(touser, 
                       String.valueOf(pmoney), content);
                   }
                   bean.addAttachment(attach);
                 }
                 if ((bean != null) && (GoodsTradeLogic.getJinQuanTypeByThingid(bean.getId()) > 0)) {
                   if (Integer.valueOf(bean.getCount()).intValue() > 1) {
                     return "汉风券每次最多允许交易一张";
                   }
                   String jqMessage = GoodsTradeLogic.isHanFengJinquan(ses.getRoleid(), bean.getId(), touserid);
 
                   if (jqMessage != null) {
                     return jqMessage;
                   }
                 }
                 if (bean != null) {
                   attachments = bean.getAttachments();
                 }
 
                 if (((attachments == null) || (bean.getAttachCount() == 0)) && 
                   (pmoney == 0)) {
                   return "请添加银两或者附件";
                 }
 
                 long lastacttime = 0L;
                 try {
                   lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
                 }
                 catch (Exception localException) {
                 }
                 if (System.currentTimeMillis() - lastacttime < 5000L) {
                   return "操作太快,请稍后再试";
                 }
                 message = sendMail(ses.getRoleid(), touserid, content, attachments, cache);
               }
               else {
                 message = "收件人不存在.";
               }
               ses.removeAttribute("mailinfo"); break label410;
             }
           }
           message = "请不要太过频繁发送邮件.";
         }
         else {
           message = "系统正在自我升级,此功能稍后开放!";
         }
       }
     }
     return message;
   }
 
   public static String sendMail(int fromuserid, int touserid, String content, Hashtable attachments, UserManager cache)
   {
     String message = null;
     if ((touserid > 0) && (content != null)) {
       if (touserid != fromuserid)
       {
         if (attachments != null)
           for (Enumeration e = attachments.elements(); e
             .hasMoreElements(); )
           {
             Attachment attach = (Attachment)e.nextElement();
             switch (attach.getThingtype())
             {
             case 0:
               if (User.getRoleSilver(fromuserid) < attach
                 .getNum()) {
                 message = "你的银两数量不够!";
                 return message;
               }
               break;
             case 1:
               MyGoodsBean goods = Goods_Logic.getMyGoods(
                 fromuserid, attach.getThingid());
               if ((goods != null) && (GoodsTradeLogic.getJinQuanTypeByThingid(attach.getThingid()) > 0)) {
                 if (attach.getNum() > 1) {
                   return "汉风券每次最多允许交易一张";
                 }
                 String jqMessage = GoodsTradeLogic.isHanFengJinquan(fromuserid, attach.getThingid(), touserid);
 
                 if (jqMessage != null) {
                   return jqMessage;
                 }
               }
 
               if ((goods == null) || 
                 (goods.getNum() < attach.getNum())) {
                 message = "你的" + attach.getName() + "数量不够!";
                 return message;
               }
               break;
             case 2:
               Arming_Bean myarming = 
                 ArmingLogic.getArmingBeanByID(attach.getThingid(), 
                 fromuserid);
               if (myarming == null) {
                 message = "你没有" + attach.getName() + "装备!";
                 return message;
               }
               break;
             case 3:
               CortegeBean bean = CortegeLogic.getMyCortege(
                 fromuserid, attach.getThingid());
               if ((bean == null) || (bean.getState() != 0)) {
                 message = "你没有" + attach.getName();
                 return message;
               }
               break;
             case 5:
               StoneBean stonebean = ArmingLogic.getStoneBeanByID(
                 attach.getThingid(), fromuserid);
               if (stonebean == null) {
                 message = "你没有" + attach.getName();
                 return message;
               }
               break;
             case 4:
             }
           }
         int mailid = 0;
         if ((mailid = insertMail(fromuserid, touserid, content)) > 0) {
           if (attachments != null) {
             boolean f = false;
             for (Enumeration e = attachments.elements(); e
               .hasMoreElements(); )
             {
               Attachment attach = (Attachment)e.nextElement();
               f = false;
               switch (attach.getThingtype())
               {
               case 0:
                 if (TempLogic.userAddMoney(fromuserid, 
                   -attach.getNum(), 38, 0, 0) == 1) {
                   f = true;
                 }
                 break;
               case 1:
                 MyGoodsBean mygoods = Goods_Logic.getMyGoods(
                   fromuserid, attach.getThingid());
                 if ((mygoods != null) && 
                   (Goods_Logic.userAddGoods(fromuserid, 
                   mygoods.getId(), -attach.getNum(), 
                   82) == 1)) {
                   f = true;
                 }
 
                 break;
               case 2:
                 Arming_Bean myarming = 
                   ArmingLogic.getArmingBeanByID(attach.getThingid(), 
                   fromuserid);
                 if (myarming != null) {
                   ArmingLogic.updateArmingUser(fromuserid, 
                     1000, attach.getThingid(), 
                     myarming.getType());
                   f = true;
                 }
                 break;
               case 3:
                 if (CortegeLogic.updateCortegeRoleID(
                   fromuserid, 1000, attach.getThingid())) {
                   f = true;
                 }
                 break;
               case 5:
                 StoneBean stonebean = 
                   ArmingLogic.getStoneBeanByID(attach.getThingid(), 
                   fromuserid);
                 if (stonebean != null) {
                   int d_r = ArmingDAO.delUserStone(
                     fromuserid, attach.getThingid());
                   if (d_r == 1) {
                     ArmingDAO.userAddStone(1000, 
                       attach.getThingid());
 
                     ArmingLogic.clearUserStoneBufByUser(fromuserid);
 
                     ArmingLogic.clearUserStoneBufByUser(1000);
                     f = true;
 
                     ArmingDAO.save_stone_log(fromuserid, attach.getThingid(), stonebean.getLevel(), 22);
                   }
                 }
                 break;
               case 4:
               }
               if (f) {
                 insertIntoMailAppachment(mailid, 
                   attach.getThingtype(), 
                   attach.getThingid(), attach.getNum(), 
                   attach.getMoney());
               }
             }
           }
           message = "邮包发送成功！";
           terminateMailCache(fromuserid);
           terminateMailCache(touserid);
         } else {
           message = "发送邮包出错,请重新发送.";
         }
       } else {
         message = "不能给自己发邮包！";
       }
     }
     else message = "收件人ID和内容不能为空.";
 
     return message;
   }
 
   public static void terminateMailCache(int userid) {
     FluctuantCache.getInstance().terminateCacheObject(
       "getSendedMailCount|" + userid);
     FluctuantCache.getInstance().terminateCacheObject(
       "getReadedMailCount|" + userid);
     FluctuantCache.getInstance().terminateCacheObject(
       "getUnReadMailCount|" + userid);
     FluctuantCache.getInstance().terminateCacheObject(
       "getSendMailList|" + userid + "|0");
     FluctuantCache.getInstance().terminateCacheObject(
       "getReadedMailList|" + userid + "|0");
     FluctuantCache.getInstance().terminateCacheObject(
       "getUnReadMailList|" + userid + "|0");
     FluctuantCache.getInstance().terminateCacheObject(
       "getSendMailList|" + userid + "|1");
     FluctuantCache.getInstance().terminateCacheObject(
       "getReadedMailList|" + userid + "|1");
     FluctuantCache.getInstance().terminateCacheObject(
       "getUnReadMailList|" + userid + "|1");
   }
 
   private static boolean insertIntoMailAppachment(int mail_id, int thing_type, int thing_id, int num, int money)
   {
     return MailDAO.insertIntoMailAppachment(mail_id, thing_type, thing_id, 
       num, money);
   }
 
   private static int insertMail(int from_uid, int to_uid, String body) {
     return MailDAO.insertIntoMail(from_uid, to_uid, body);
   }
 
   public static int getSendedMailCount(int userid) {
     Integer count = null;
     String key = "getSendedMailCount|" + userid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(MailDAO.getSendedMailCount(userid));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static int getReadedMailCount(int userid) {
     Integer count = null;
     String key = "getReadedMailCount|" + userid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(MailDAO.getReadedMailCount(userid));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static int getUnReadMailCount(int userid) {
     Integer count = null;
     String key = "getUnReadMailCount|" + userid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(MailDAO.getUnReadMailCount(userid));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static MailBean getSendMailDetail(int id, int userid) {
     MailBean bean = MailDAO.getSendMailDetail(id, userid);
     if (bean != null) {
       ArrayList list = MailDAO.getMailAttachment(id);
       for (Attachment attach : list) {
         bean.addAttachment(attach);
       }
     }
     return bean;
   }
 
   public static MailBean getReciveMailDetail(int id, int userid) {
     MailBean bean = MailDAO.getReciveMailDetail(id, userid);
     if (bean != null) {
       ArrayList list = MailDAO.getMailAttachment(id);
       for (Attachment attach : list) {
         bean.addAttachment(attach);
       }
     }
     return bean;
   }
 
   public static ArrayList<MailBean> getSendMailList(int userid, int begin, int length)
   {
     ArrayList list = null;
     String key = "getSendMailList|" + userid + "|" + begin;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = MailDAO.getSendMail(userid, begin, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<MailBean> getReadedMailList(int userid, int begin, int length)
   {
     ArrayList list = null;
     String key = "getReadedMailList|" + userid + "|" + begin;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = MailDAO.getReciveMail(userid, 1, begin, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<MailBean> getUnReadMailList(int userid, int begin, int length)
   {
     ArrayList list = null;
     String key = "getUnReadMailList|" + userid + "|" + begin;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = MailDAO.getReciveMail(userid, 0, begin, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static String deleteAllSendedMail(String sid)
   {
     String message = null;
     Session ses = Session.getSession(sid);
     if (ses != null) {
       ArrayList list = MailDAO.getAllSendMail(ses.getRoleid());
       if (MailDAO.deleteAllSendedMail(ses.getRoleid()))
       {
         for (MailBean mail : list)
         {
           message = deleteMailAllAttachment(sid, mail.getId());
           if (message != null)
             break;
         }
       }
       else {
         message = "删除失败";
       }
     }
     terminateMailCache(ses.getRoleid());
     return message;
   }
 
   public static boolean deleteAllUnReadMail(int userid) {
     terminateMailCache(userid);
     return MailDAO.deleteAllReciveMail(userid, 0);
   }
 
   public static boolean deleteAllReadedMail(int userid) {
     terminateMailCache(userid);
     return MailDAO.deleteAllReciveMail(userid, 1);
   }
 
   public static boolean deleteReciveMail(int mailid, int userid) {
     terminateMailCache(userid);
     return MailDAO.updateMail(mailid, userid, 
       MailDAO.UPDATE_RECIVED_MAIL_DELETE);
   }
 
   public static boolean deleteSendMail(String sid, int mailid) {
     Session ses = Session.getSession(sid);
     if ((ses != null) && 
       (MailDAO.updateMail(mailid, ses.getRoleid(), 
       MailDAO.UPDATE_SENDED_MAIL_DELETE)))
     {
       terminateMailCache(ses.getRoleid());
       return true;
     }
 
     return false;
   }
 
   public static void dealOutTimeAttache() {
     synchronized (sync)
     {
       ArrayList list = MailDAO.getOutTimeAttachment();
       String attachname = "";
       for (Attachment attach : list) {
         attachname = "";
         try
         {
           if (MailDAO.deleteMailAttachment(attach.getMailid(), 
             attach.getThingtype(), attach.getThingid()))
           {
             switch (attach.getThingtype()) {
             case 0:
               if (attach.getNum() >= 0)
               {
                 TempLogic.userAddMoney(attach.getF_uid(), 
                   attach.getNum(), 37, 0, 0);
                 attachname = attach.getNum() + "银两";
               }
               break;
             case 1:
               Goods_Bean goods = Goods_Logic.getGoodsInfo(attach
                 .getThingid());
               if (goods != null)
               {
                 if (GoodsTradeLogic.getJinQuanTypeByThingid(goods.getId()) > 0) {
                   GoodsTradeLogic.back_user_jinquan(0, attach.getF_uid(), attach.getThingid());
                   Goods_Logic.userAddGoods(attach.getF_uid(), attach.getThingid(), attach.getNum(), 83);
                   attachname = goods.getName() + "(数量" + 
                     attach.getNum() + ")";
 
                   ChatLogic.addSystemMessage(attach.getF_uid(), "您发给[" + 
                     RoleLogic.getRoleName(attach.getT_uid()) + 
                     "]的邮包物品[" + attachname + 
                     "],对方在5分钟内没有提取.系统已自动返还给您.");
                   return;
                 }
 
                 InnLogic.reBackMailToUserInn(attach.getF_uid(), 
                   attach.getThingid(), attach.getNum(), 
                   83);
                 attachname = goods.getName() + "(数量" + 
                   attach.getNum() + ")";
               }
 
               break;
             case 2:
               Arming_Bean arming = ArmingLogic.getArmingBeanByID(
                 attach.getThingid(), 1000);
               if (arming != null) {
                 ArmingLogic.updateArmingUser(1000, 
                   attach.getF_uid(), attach.getThingid(), 
                   arming.getType());
 
                 attachname = arming.getName();
               }
 
               break;
             case 3:
               CortegeBean bean = CortegeLogic.getMyCortege(1000, 
                 attach.getThingid());
               if (bean != null) {
                 CortegeLogic.updateCortegeRoleID(1000, 
                   attach.getF_uid(), attach.getThingid());
                 attachname = bean.getName();
               }
 
               break;
             case 5:
               StoneBean stonebean = ArmingLogic.getStoneBeanByID(
                 attach.getThingid(), 1000);
               if (stonebean != null) {
                 ArmingDAO.delUserStone(1000, 
                   attach.getThingid());
                 ArmingDAO.userAddStone(attach.getF_uid(), 
                   attach.getThingid());
                 ArmingLogic.clearUserStoneBufByUser(attach
                   .getF_uid());
                 ArmingLogic.clearUserStoneBufByUser(1000);
                 attachname = stonebean.getName();
 
                 ArmingDAO.save_stone_log(attach.getF_uid(), attach.getThingid(), stonebean.getLevel(), 24);
               }
 
               break;
             case 4:
             }
 
             ChatLogic.addSystemMessage(attach.getF_uid(), "您发给[" + 
               RoleLogic.getRoleName(attach.getT_uid()) + 
               "]的邮包物品[" + attachname + 
               "],对方在5分钟内没有提取.系统已自动返还给您，请到童子那里领取.");
           }
         } catch (Exception e) {
           e.printStackTrace();
         }
       }
     }
   }
 
   public static boolean allowSendMail(int roleid)
   {
     UserMission mission = Mission.getUserMission(roleid, 146);
     if ((mission != null) && (
       (mission.getMissionstate() >= 100) || 
       (mission
       .getMissionstate() == -1))) {
       return true;
     }
     return false;
   }
 
   public static boolean setMailReaded(int mailid, int userid) {
     boolean flag = MailDAO.updateMail(mailid, userid, 
       MailDAO.UPDATE_MAIL_READED);
     terminateMailCache(userid);
     return flag;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MailLogic
 * JD-Core Version:    0.6.2
 */