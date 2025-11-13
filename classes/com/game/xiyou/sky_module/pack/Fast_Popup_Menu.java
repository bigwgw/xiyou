 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Fast_Popup_Menu extends BasePack
 {
   int x;
   int y;
   ArrayList<ReqListBean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putUnsignedShort(this.x);
     out.putUnsignedShort(this.y);
     out.putUnsigned((short)this.list.size());
     for (ReqListBean bean : this.list) {
       out.putPrefixedString(bean.getAct_name(), 1, getChar(isutf8));
       out.putUnsignedShort(bean.getAct_id());
       out.putInt(bean.getP1());
       out.putInt(bean.getP2());
       out.putInt(bean.getP3());
       out.putInt(bean.getP4());
       out.putInt(bean.getP5());
     }
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<ReqListBean> getList() {
     return this.list;
   }
   public void setList(ArrayList<ReqListBean> list) {
     this.list = list;
   }
   public int getX() {
     return this.x;
   }
   public void setX(int x) {
     this.x = x;
   }
   public int getY() {
     return this.y;
   }
   public void setY(int y) {
     this.y = y;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Fast_Popup_Menu
 * JD-Core Version:    0.6.2
 */