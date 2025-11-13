 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class ChatList_Pack extends BasePack
 {
   int type;
   int page_id;
   int new_chat = 0;
 
   public ArrayList<ChatRecord> list = new ArrayList();
 
   public int getNew_chat()
   {
     return this.new_chat;
   }
 
   public void setNew_chat(int new_chat)
   {
     this.new_chat = new_chat;
   }
 
   public int getPage_id()
   {
     return this.page_id;
   }
 
   public void setPage_id(int page_id)
   {
     this.page_id = page_id;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.new_chat);
 
     out.putUnsignedShort(this.type);
     out.putUnsignedShort(this.page_id);
     for (ChatRecord cr : this.list)
     {
       out.putUnsignedInt(cr.getFuserid());
       out.putPrefixedString(cr.getFname(), 1, getChar(isutf8));
       out.putPrefixedString(cr.getDate(), 1, getChar(isutf8));
 
       if ((cr.getFname() != null) && (!cr.getFname().equals("")))
       {
         out.putPrefixedString(":" + MTK_Logic.strFilter(cr.getContent(), ""), 2, getChar(isutf8));
       }
       else
       {
         out.putPrefixedString(MTK_Logic.strFilter(cr.getContent(), ""), 2, getChar(isutf8));
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type)
   {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.ChatList_Pack
 * JD-Core Version:    0.6.2
 */