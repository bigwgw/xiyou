 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.MyGoodsBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Send_FightGoodsList_Pack extends BasePack
 {
   public ArrayList<MyGoodsBean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
 
     out.putUnsignedShort((short)this.list.size());
     for (MyGoodsBean bean : this.list) {
       String str = "";
       if (bean.getAdd_mp() > 0) {
         str = "+" + bean.getAdd_mp();
       }
       if (bean.getAdd_mp_rate() > 0) {
         str = "+" + bean.getAdd_mp_rate() / 10 + "成";
       }
       if (bean.getAdd_hp() > 0) {
         str = "+" + bean.getAdd_hp();
       }
       if (bean.getAdd_hp_rate() > 0) {
         str = "+" + bean.getAdd_hp_rate() / 10 + "成";
       }
       out.putUnsigned((short)bean.getType());
       out.putInt(bean.getId());
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
       out.putUnsignedShort(bean.getNum());
       out.putInt(bean.getPic() + 200000);
       out.putPrefixedString(str, 1, getChar(isutf8));
     }
 
     return out.position() - encode_pos;
   }
   public ArrayList<MyGoodsBean> getList() {
     return this.list;
   }
   public void setList(ArrayList<MyGoodsBean> list) {
     this.list = new ArrayList(list);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Send_FightGoodsList_Pack
 * JD-Core Version:    0.6.2
 */