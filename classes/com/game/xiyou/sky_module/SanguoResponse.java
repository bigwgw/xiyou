 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.sky_module.pack.BasePack;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.message.SkymobiProtocolMessage;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.LinkedHashMap;
 import java.util.Set;
 
 public class SanguoResponse extends SkymobiProtocolMessage
 {
   private int hallState;
   private int gameState;
   public HashMap<Integer, BasePack> bufHT = new LinkedHashMap();
 
   public SanguoResponse()
   {
     if ((SanGuoUtil.getAppname() == null) || (!SanGuoUtil.getAppname().equals("HYTC")))
     {
       setMsgCode(16674);
     }
     this.bufHT.clear();
   }
 
   protected void encodeBody(SkymobiBuffer out, boolean isutf8)
   {
     try
     {
       out.putUnsignedShort(this.hallState);
       out.putUnsignedShort(this.gameState);
 
       Iterator iterator = this.bufHT.keySet().iterator();
       while (iterator.hasNext())
       {
         Integer act_id = (Integer)iterator.next();
 
         BasePack bean = (BasePack)this.bufHT.get(act_id);
 
         out.putUnsignedShort(act_id.intValue());
 
         int len_index = out.position();
 
         out.putInt(0);
 
         int len = bean.encode(out, isutf8);
 
         out.putInt(len_index, len);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 
   protected void encodeBody(SkymobiBuffer out)
   {
     try
     {
       out.putUnsignedShort(this.hallState);
       out.putUnsignedShort(this.gameState);
 
       Iterator iterator = this.bufHT.keySet().iterator();
       while (iterator.hasNext())
       {
         Integer act_id = (Integer)iterator.next();
 
         BasePack bean = (BasePack)this.bufHT.get(act_id);
 
         out.putUnsignedShort(act_id.intValue());
 
         int len_index = out.position();
 
         out.putInt(0);
 
         int len = bean.encode(out, false);
 
         out.putInt(len_index, len);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 
   public String toString()
   {
     return null;
   }
 
   public int getHallState()
   {
     return this.hallState;
   }
 
   public void setHallState(int hallState)
   {
     this.hallState = hallState;
   }
 
   public int getGameState()
   {
     return this.gameState;
   }
 
   public void setGameState(int gameState)
   {
     this.gameState = gameState;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SanguoResponse
 * JD-Core Version:    0.6.2
 */