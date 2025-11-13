 package com.game.xiyou.manager;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.logic.ChatLogic;
 import java.io.IOException;
 
 public class PostSZFPayThread
   implements Runnable
 {
   private int amount;
   private int payMoney;
   private int cid;
   private String cardnum;
   private String cardpwd;
   private String card_type1;
   private String orderid;
   private int roleid;
   private String req_url;
   private String callback_url;
 
   public void setReq_url(String req_url)
   {
     this.req_url = req_url;
   }
 
   public void setCallback_url(String callback_url) {
     this.callback_url = callback_url;
   }
 
   public void setAmount(int amount) {
     this.amount = amount;
   }
 
   public void setCid(int cid) {
     this.cid = cid;
   }
 
   public void setCardnum(String cardnum) {
     this.cardnum = cardnum;
   }
 
   public void setCardpwd(String cardpwd) {
     this.cardpwd = cardpwd;
   }
 
   public void setCard_type1(String card_type1) {
     this.card_type1 = card_type1;
   }
 
   public void setOrderid(String orderid) {
     this.orderid = orderid;
   }
 
   public void setPayMoney(int payMoney) {
     this.payMoney = payMoney;
   }
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public void run()
   {
     try {
       String ret_mess = HttpUtils.URLPost(this.req_url, 
         "payMoney=" + this.payMoney + "&" + 
         "productName=HYXY(CID" + this.cid + ")&" + 
         "callback=" + this.callback_url + "&" + 
         "cardMoney=" + this.amount + "&" + 
         "sn=" + this.cardnum + "&" + 
         "password=" + this.cardpwd + "&" + 
         "cardtype=" + this.card_type1 + "&" + 
         "orderId=" + this.orderid);
 
       if (!ret_mess.contains("OK"))
         ChatLogic.addSystemMessage(this.roleid, "充值提交失败[" + ret_mess + "],请确认充值卡信息是否正确,稍后再试");
     }
     catch (IOException e)
     {
       e.printStackTrace();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.manager.PostSZFPayThread
 * JD-Core Version:    0.6.2
 */