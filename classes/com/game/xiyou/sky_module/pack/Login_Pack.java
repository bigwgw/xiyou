 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.RoleLogic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Login_Pack extends BasePack
 {
   String sid;
   public ArrayList<UserRole> rolelist;
   int roleCount;
   String online_User_Str;
   String sitename;
 
   public String getSitename()
   {
     return this.sitename;
   }
   public void setSitename(String sitename) {
     this.sitename = sitename;
   }
   public int getRoleCount() {
     return this.roleCount;
   }
   public void setRoleCount(int roleCount) {
     this.roleCount = roleCount;
   }
   public String getOnline_User_Str() {
     return this.online_User_Str;
   }
   public void setOnline_User_Str(String online_User_Str) {
     this.online_User_Str = online_User_Str;
   }
   public String getSid() {
     return this.sid;
   }
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.sid, 2, getChar(isutf8));
     out.putUnsigned((short)this.roleCount);
 
     out.putPrefixedString(this.online_User_Str, 1, getChar(isutf8));
 
     int i = 0;
     for (UserRole bean : this.rolelist) {
       if (!RoleLogic.isDelete(bean.getId()))
       {
         out.putInt(bean.getId());
 
         out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
         out.putUnsignedShort(bean.getRoletype());
 
         out.putPrefixedString(bean.getLvl() + "级", 1, getChar(isutf8));
 
         out.putInt(bean.getHeader() + 100000);
         out.putInt(bean.getModeid() + 2000000);
 
         if (RoleLogic.allowLogon(bean.getId()))
           out.putUnsigned((short)1);
         else {
           out.putUnsigned((short)5);
         }
         out.putPrefixedString(bean.getSitename(), 1, getChar(isutf8));
       }
 
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Login_Pack
 * JD-Core Version:    0.6.2
 */