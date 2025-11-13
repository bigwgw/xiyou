 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FightReplayState_Pack extends BasePack
 {
   int replay_state;
   int bout_index;
   int bout_count;
   int fightid;
   int indexID;
   public boolean need_ch_ID;
   public ArrayList<FightRoleInfo> listsp = new ArrayList();
 
   public int getReplay_state() {
     return this.replay_state;
   }
 
   public void setReplay_state(int replay_state) {
     this.replay_state = replay_state;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.replay_state);
 
     out.putUnsigned((short)this.bout_index);
 
     out.putUnsigned((short)this.bout_count);
 
     out.putInt(this.fightid);
 
     for (FightRoleInfo frInfo : this.listsp)
     {
       int index_id = frInfo.getIndexID();
       if (this.need_ch_ID)
       {
         if (index_id > 3)
         {
           index_id -= 4;
         }
         else
         {
           index_id += 4;
         }
       }
       out.putUnsigned((short)index_id);
       out.putInt(frInfo.getSp());
     }
 
     return out.position() - encode_pos;
   }
 
   public int getBout_index() {
     return this.bout_index;
   }
 
   public void setBout_index(int bout_index) {
     this.bout_index = bout_index;
   }
 
   public int getBout_count() {
     return this.bout_count;
   }
 
   public void setBout_count(int bout_count) {
     this.bout_count = bout_count;
   }
 
   public int getFightid() {
     return this.fightid;
   }
 
   public void setFightid(int fightid) {
     this.fightid = fightid;
   }
 
   public int getIndexID() {
     return this.indexID;
   }
 
   public void setIndexID(int indexID) {
     this.indexID = indexID;
   }
 
   public boolean isNeed_ch_ID() {
     return this.need_ch_ID;
   }
 
   public void setNeed_ch_ID(boolean need_ch_ID) {
     this.need_ch_ID = need_ch_ID;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightReplayState_Pack
 * JD-Core Version:    0.6.2
 */