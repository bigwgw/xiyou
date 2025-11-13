 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.BoutLogs;
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FightRoundInfo_Pack extends BasePack
 {
   public boolean need_ch_ID;
   public boolean up_state;
   ArrayList<BoutLogs> list;
   public ArrayList<FightRoleInfo> fRInfos = new ArrayList();
 
   public ArrayList<BoutLogs> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<BoutLogs> list) {
     this.list = list;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     if (this.list != null)
     {
       for (int i = 0; i < this.list.size(); i++)
       {
         if ((((BoutLogs)this.list.get(i)).getAct_type() >= 30) && (((BoutLogs)this.list.get(i)).getAct_type() != 100))
         {
           this.list.remove(i);
           i--;
         }
       }
     }
     else
     {
       this.list = new ArrayList();
     }
 
     out.putUnsigned((short)this.list.size());
 
     for (BoutLogs log : this.list)
     {
       int att_id = log.getAttIndexID();
       int rec_id = log.getRecIndexID();
 
       if (this.need_ch_ID)
       {
         if (att_id > 3)
         {
           att_id -= 4;
         }
         else
         {
           att_id += 4;
         }
 
         if (rec_id > 3)
         {
           rec_id -= 4;
         }
         else
         {
           rec_id += 4;
         }
       }
 
       out.putUnsigned((short)att_id);
 
       out.putUnsigned((short)rec_id);
 
       out.putUnsigned((short)log.getAct_type());
 
       out.putUnsignedShort(log.getAct_att());
 
       if (log.getAct_att_name() == null)
         out.putPrefixedString("", 1, getChar(isutf8));
       else {
         out.putPrefixedString(log.getAct_att_name(), 1, getChar(isutf8));
       }
 
       out.putUnsigned((short)log.getWood());
 
       out.putUnsigned((short)log.getTalent());
 
       out.putPrefixedString(log.getTalent_name(), 1, getChar(isutf8));
 
       if ((log.getRoleAttChang() != null) && (log.getRoleAttChang().size() > 0))
       {
         out.putUnsigned((short)log.getRoleAttChang().size());
 
         for (int[] cNr : log.getRoleAttChang())
         {
           int index_id = cNr[0];
           if (this.need_ch_ID)
           {
             if (index_id > 3)
               index_id -= 4;
             else {
               index_id += 4;
             }
           }
           out.putUnsigned((short)index_id);
 
           if ((log.getAct_type() == 2) || (log.getAct_type() == 102) || (log.getAct_type() == 20) || (log.getAct_type() == 10)) {
             if (this.up_state)
               out.putInt(cNr[1]);
             else {
               out.putUnsigned((short)cNr[1]);
             }
 
             out.putInt(cNr[2]);
 
             out.putInt(cNr[3]);
           }
           else {
             if (this.up_state) {
               if (log.getAct_type() == 1) {
                 if (log.getTalent_name().equals("禁法"))
                   out.putInt(256);
                 else if (log.getTalent_name().equals("眩晕"))
                   out.putInt(1024);
                 else if (log.getTalent_name().equals("封印"))
                   out.putInt(1);
                 else
                   out.putInt(0);
               }
               else
                 out.putInt(0);
             }
             else {
               out.putUnsigned((short)0);
             }
 
             out.putInt(cNr[1]);
 
             out.putInt(cNr[2]);
           }
 
         }
 
       }
       else
       {
         out.putUnsigned((short)0);
       }
 
     }
 
     out.putUnsigned((short)this.fRInfos.size());
 
     for (FightRoleInfo uInfo : this.fRInfos)
     {
       int index_id = uInfo.getIndexID();
       if (this.need_ch_ID)
       {
         if (index_id > 3)
           index_id -= 4;
         else
           index_id += 4;
       }
       out.putUnsigned((short)index_id);
 
       if (this.up_state)
         out.putInt(uInfo.getState());
       else {
         out.putUnsignedShort(uInfo.getState());
       }
 
       out.putInt(uInfo.getHp());
 
       out.putInt(uInfo.getMp());
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightRoundInfo_Pack
 * JD-Core Version:    0.6.2
 */