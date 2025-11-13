 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.UserRole;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Fly_Transport_Pack extends BasePack
 {
   int target_site;
   String target_name;
   int mount_id;
   int target_x;
   int target_y;
   ArrayList<UserRole> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putInt(this.target_site);
     out.putPrefixedString(this.target_name, 1, getChar(isutf8));
 
     out.putInt(1500002);
     out.putUnsignedShort(this.target_x);
     out.putUnsignedShort(this.target_y);
 
     if (this.list.size() > 3)
       out.putUnsigned((short)3);
     else {
       out.putUnsigned((short)this.list.size());
     }
     if ((this.list != null) && (this.list.size() > 0)) {
       for (int i = 0; i < this.list.size(); i++) {
         UserRole bean = (UserRole)this.list.get(i);
         out.putInt(bean.getId());
         out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
         out.putUnsigned((short)bean.getLvl());
         out.putUnsigned((short)bean.getSex());
         out.putUnsignedShort(bean.getRoletype());
         out.putInt(2000000 + bean.getModeid());
         out.putInt(3000000 + bean.getArm_id());
         out.putInt(1500001);
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<UserRole> getList()
   {
     return this.list;
   }
   public void setList(ArrayList<UserRole> list) {
     this.list = list;
   }
   public int getMount_id() {
     return this.mount_id;
   }
   public void setMount_id(int mount_id) {
     this.mount_id = mount_id;
   }
   public int getTarget_site() {
     return this.target_site;
   }
 
   public void setTarget_site(int target_site) {
     this.target_site = target_site;
   }
 
   public String getTarget_name() {
     return this.target_name;
   }
   public void setTarget_name(String target_name) {
     this.target_name = target_name;
   }
   public int getTarget_x() {
     return this.target_x;
   }
   public void setTarget_x(int target_x) {
     this.target_x = target_x;
   }
   public int getTarget_y() {
     return this.target_y;
   }
   public void setTarget_y(int target_y) {
     this.target_y = target_y;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Fly_Transport_Pack
 * JD-Core Version:    0.6.2
 */