 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Shortcut_Menu_Pack extends BasePack
 {
   public ArrayList<ReqListBean> list = new ArrayList();
 
   public ArrayList<ReqListBean> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<ReqListBean> list)
   {
     this.list = list;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     for (int i = 0; i < this.list.size(); i++) {
       ReqListBean bean = new ReqListBean();
       bean = (ReqListBean)this.list.get(i);
       out.putUnsignedShort(bean.getId());
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
       out.putUnsigned((short)bean.getType());
       out.putUnsignedShort(bean.getAct_id());
       out.putInt(bean.getP1());
       out.putInt(bean.getP2());
       out.putInt(bean.getP3());
       out.putInt(bean.getP4());
       out.putInt(bean.getP5());
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Shortcut_Menu_Pack
 * JD-Core Version:    0.6.2
 */