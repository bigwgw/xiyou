 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class SharePage extends BasePack
 {
   int pagetype = 0;
   int iscortege;
   String page;
   int roleid;
   int header;
   String descr;
   String name = "";
   String tailentName = "";
   int lvl;
   int roletype;
   String title;
   int online;
   int hp;
   int mp;
   int ap;
   int sp;
   int style;
   int wood;
   int modeid;
   int modeidTalent;
   int r = 0;
   int g = 0;
   int b = 0;
   int rtn_act = 0;
   int p1 = 0;
   int p2 = 0;
   int p3 = 0;
   int p4 = 0;
   int p5 = 0;
   int mod_id = 0;
   ArrayList<ReqListBean> actionlist = new ArrayList();
   ArrayList<ReqListBean> conlist = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
     out.putUnsigned((short)this.pagetype);
     out.putPrefixedString(this.page, 1, getChar(isutf8));
 
     out.putInt(this.roleid);
 
     if (this.iscortege == 1) {
       if (this.header == 0)
         out.putInt(0);
       else {
         out.putInt(this.header + 110000);
       }
       if (this.modeid == 0)
         out.putInt(2000000);
       else {
         out.putInt(2200000 + this.modeid);
       }
       out.putInt(2200000 + this.modeidTalent);
     } else {
       if (this.header == 0)
         out.putInt(0);
       else {
         out.putInt(this.header + 100000);
       }
       out.putInt(0);
       out.putInt(0);
     }
 
     if (this.name == null)
       out.putPrefixedString("", 1, getChar(isutf8));
     else {
       out.putPrefixedString(this.name, 1, getChar(isutf8));
     }
 
     out.putPrefixedString(this.descr, 1, getChar(isutf8));
     out.putPrefixedString(this.tailentName, 1, getChar(isutf8));
     out.putUnsigned((short)this.lvl);
 
     out.putUnsignedShort(this.roletype);
 
     out.putUnsigned((short)this.wood);
     if ((this.title == null) || (this.title.equals("")))
       out.putPrefixedString("无", 1, getChar(isutf8));
     else {
       out.putPrefixedString(this.title, 1, getChar(isutf8));
     }
 
     out.putUnsigned((short)this.online);
 
     out.putUnsignedShort(this.hp);
 
     out.putUnsignedShort(this.mp);
 
     out.putUnsignedShort(this.ap);
 
     out.putUnsignedShort(this.sp);
 
     out.putUnsigned((short)this.style);
 
     out.putUnsigned((short)this.r);
     out.putUnsigned((short)this.g);
     out.putUnsigned((short)this.b);
     out.putUnsignedShort(this.rtn_act);
     out.putInt(this.p1);
     out.putInt(this.p2);
     out.putInt(this.p3);
     out.putInt(this.p4);
     out.putInt(this.p5);
     out.putUnsigned((short)this.actionlist.size());
 
     for (int i = 0; i < this.actionlist.size(); i++) {
       ReqListBean action = new ReqListBean();
       action = (ReqListBean)this.actionlist.get(i);
       out.putPrefixedString(action.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(action.getAct_id());
       out.putInt(action.getP1());
       out.putInt(action.getP2());
       out.putInt(action.getP3());
       out.putInt(action.getP4());
       out.putInt(action.getP5());
       out.putPrefixedString(action.getContent(), 1, getChar(isutf8));
     }
     out.putUnsigned((short)this.conlist.size());
 
     for (int i = 0; i < this.conlist.size(); i++) {
       ReqListBean content = new ReqListBean();
       content = (ReqListBean)this.conlist.get(i);
       out.putPrefixedString(content.getContent(), 1, getChar(isutf8));
 
       out.putUnsigned((short)content.getType());
 
       if (content.getAct_name() == null)
         out.putPrefixedString("", 1, getChar(isutf8));
       else {
         out.putPrefixedString(content.getAct_name(), 1, getChar(isutf8));
       }
 
       out.putUnsignedShort(content.getAct_id());
       out.putInt(content.getP1());
       out.putInt(content.getP2());
       out.putInt(content.getP3());
       out.putInt(content.getP4());
       out.putInt(content.getP5());
     }
     return out.position() - encode_pos;
   }
   public ArrayList<ReqListBean> getActionlist() {
     return this.actionlist;
   }
   public void setActionlist(ArrayList<ReqListBean> actionlist) {
     this.actionlist = actionlist;
   }
   public int getAp() {
     return this.ap;
   }
   public void setAp(int ap) {
     this.ap = ap;
   }
   public ArrayList<ReqListBean> getConlist() {
     return this.conlist;
   }
   public void setConlist(ArrayList<ReqListBean> conlist) {
     this.conlist = conlist;
   }
   public int getHp() {
     return this.hp;
   }
   public void setHp(int hp) {
     this.hp = hp;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
   public int getMp() {
     return this.mp;
   }
   public void setMp(int mp) {
     this.mp = mp;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getOnline() {
     return this.online;
   }
   public void setOnline(int online) {
     this.online = online;
   }
   public int getRoleid() {
     return this.roleid;
   }
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
   public int getRoletype() {
     return this.roletype;
   }
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
   public int getSp() {
     return this.sp;
   }
   public void setSp(int sp) {
     this.sp = sp;
   }
   public int getStyle() {
     return this.style;
   }
   public void setStyle(int style) {
     this.style = style;
   }
   public String getTitle() {
     return this.title;
   }
   public void setTitle(String title) {
     this.title = title;
   }
   public int getHeader() {
     return this.header;
   }
   public void setHeader(int header) {
     this.header = header;
   }
   public String getPage() {
     return this.page;
   }
   public void setPage(String page) {
     this.page = page;
   }
   public int getWood() {
     return this.wood;
   }
   public void setWood(int wood) {
     this.wood = wood;
   }
   public int getIscortege() {
     return this.iscortege;
   }
   public void setIscortege(int iscortege) {
     this.iscortege = iscortege;
   }
   public int getModeid() {
     return this.modeid;
   }
   public void setModeid(int modeid) {
     this.modeid = modeid;
   }
   public int getB() {
     return this.b;
   }
   public void setB(int b) {
     this.b = b;
   }
   public int getG() {
     return this.g;
   }
   public void setG(int g) {
     this.g = g;
   }
   public int getR() {
     return this.r;
   }
   public void setR(int r) {
     this.r = r;
   }
   public int getP1() {
     return this.p1;
   }
   public void setP1(int p1) {
     this.p1 = p1;
   }
   public int getP2() {
     return this.p2;
   }
   public void setP2(int p2) {
     this.p2 = p2;
   }
   public int getP3() {
     return this.p3;
   }
   public void setP3(int p3) {
     this.p3 = p3;
   }
   public int getP4() {
     return this.p4;
   }
   public void setP4(int p4) {
     this.p4 = p4;
   }
   public int getP5() {
     return this.p5;
   }
   public void setP5(int p5) {
     this.p5 = p5;
   }
   public int getRtn_act() {
     return this.rtn_act;
   }
   public void setRtn_act(int rtn_act) {
     this.rtn_act = rtn_act;
   }
   public int getPagetype() {
     return this.pagetype;
   }
   public void setPagetype(int pagetype) {
     this.pagetype = pagetype;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getModeidTalent() {
     return this.modeidTalent;
   }
   public void setModeidTalent(int modeidTalent) {
     this.modeidTalent = modeidTalent;
   }
   public String getTailentName() {
     return this.tailentName;
   }
   public void setTailentName(String tailentName) {
     this.tailentName = tailentName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.SharePage
 * JD-Core Version:    0.6.2
 */