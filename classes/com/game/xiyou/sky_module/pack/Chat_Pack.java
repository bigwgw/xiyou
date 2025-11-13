 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Chat_Pack extends BasePack
 {
   public ArrayList<ChatRecord> list = new ArrayList();
 
   private int new_chat = 0;
 
   public int getNew_chat()
   {
     return this.new_chat;
   }
 
   public void setNew_chat(int new_chat)
   {
     this.new_chat = new_chat;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.new_chat);
 
     out.putUnsigned((short)this.list.size());
     for (ChatRecord cr : this.list)
     {
       out.putUnsignedShort(cr.getTuserid());
       out.putInt(cr.getFuserid());
       out.putPrefixedString(cr.getFname(), 1, getChar(isutf8));
       out.putPrefixedString(cr.getDate(), 1, getChar(isutf8));
 
       if ((cr.getFname() != null) && (!cr.getFname().equals("")))
       {
         if (cr.getContent().length() <= 100) {
           if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
             if (cr.getContent().length() >= 60)
               out.putPrefixedString(":" + MTK_Logic.strFilter(cr.getContent().substring(0, 60), ""), 1, getChar(isutf8));
             else
               out.putPrefixedString(":" + MTK_Logic.strFilter(cr.getContent(), ""), 1, getChar(isutf8));
           }
           else
             out.putPrefixedString(":" + MTK_Logic.strFilter(cr.getContent(), ""), 1, getChar(isutf8));
         }
         else {
           out.putPrefixedString(":", 1, getChar(isutf8));
         }
       }
       else
       {
         out.putPrefixedString(MTK_Logic.strFilter(cr.getContent(), ""), 1, getChar(isutf8));
       }
 
       out.putUnsigned((short)cr.getAddtype());
       out.putInt(cr.getAddid());
       if (cr.getDescr() == null)
         out.putPrefixedString("", 1, getChar(isutf8));
       else {
         out.putPrefixedString(cr.getDescr(), 1, getChar(isutf8));
       }
 
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Chat_Pack
 * JD-Core Version:    0.6.2
 */