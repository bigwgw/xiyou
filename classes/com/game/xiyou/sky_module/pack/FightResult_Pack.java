 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FightResult_Pack extends BasePack
 {
   ArrayList<String> msgList;
   int isWin;
   String str;
   int act_id = 0;
   public ArrayList<FightRoleInfo> fRInfos;
 
   public String getStr()
   {
     return this.str;
   }
 
   public void setStr(String str) {
     this.str = str;
   }
 
   public ArrayList<String> getMsgList() {
     return this.msgList;
   }
 
   public void setMsgList(ArrayList<String> msgList) {
     this.msgList = msgList;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.isWin);
 
     out.putUnsignedShort(this.act_id);
     if ((this.fRInfos == null) || (this.fRInfos.size() == 0))
     {
       out.putUnsigned((short)0);
     }
     else
     {
       out.putUnsigned((short)this.fRInfos.size());
 
       for (FightRoleInfo info : this.fRInfos)
       {
         out.putUnsigned((short)info.getIndexID());
         String tmp;
         String tmp;
         if (info.getExp() < 0)
         {
           tmp = info.getExp();
         }
         else
         {
           tmp = "+" + info.getExp();
         }
         if ((!info.getMor_exp().equals(Integer.valueOf(0))) && (info.getMor_exp().indexOf("attobject") == -1)) {
           tmp = tmp + "(+" + info.getMor_exp() + ")";
         }
         out.putPrefixedString(tmp, 1, getChar(isutf8));
       }
 
     }
 
     if ((this.msgList == null) || (this.msgList.size() == 0))
     {
       if (this.str != null) {
         out.putUnsigned((short)1);
         out.putPrefixedString(this.str, 2, getChar(isutf8));
       } else {
         out.putUnsigned((short)0);
       }
 
     }
     else if (this.str != null) {
       out.putUnsigned((short)(this.msgList.size() + 1));
 
       for (String msg : this.msgList)
       {
         out.putPrefixedString(MTK_Logic.strFilter(msg, "您"), 2, getChar(isutf8));
       }
       out.putPrefixedString(this.str, 2, getChar(isutf8));
     } else {
       out.putUnsigned((short)this.msgList.size());
 
       for (String msg : this.msgList)
       {
         out.putPrefixedString(MTK_Logic.strFilter(msg, "您"), 2, getChar(isutf8));
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<FightRoleInfo> getFRInfos() {
     return this.fRInfos;
   }
 
   public void setFRInfos(ArrayList<FightRoleInfo> infos) {
     this.fRInfos = infos;
   }
 
   public int getIsWin() {
     return this.isWin;
   }
 
   public void setIsWin(int isWin) {
     this.isWin = isWin;
   }
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightResult_Pack
 * JD-Core Version:    0.6.2
 */