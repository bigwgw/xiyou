 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.DialogReply;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class NpcDialog_Pack extends BasePack
 {
   String username;
   int npcid = 0;
   String npcName = "";
   String npcHead;
   String userHead;
   short type = 0;
   String content;
   String prizemessage;
   ArrayList<DialogReply> list = new ArrayList();
   ArrayList<String[]> conlist = new ArrayList();
   int missionid;
   int dialog_type;
   int id;
   String reply_content;
   int state;
   int act_id;
   int header;
   int noheader;
 
   public int getNoheader()
   {
     return this.noheader;
   }
   public void setNoheader(int noheader) {
     this.noheader = noheader;
   }
   public int getHeader() {
     return this.header;
   }
   public void setHeader(int header) {
     this.header = header;
   }
   public int getAct_id() {
     return this.act_id;
   }
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
   public int getDialog_type() {
     return this.dialog_type;
   }
   public void setDialog_type(int dialog_type) {
     this.dialog_type = dialog_type;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getMissionid() {
     return this.missionid;
   }
   public void setMissionid(int missionid) {
     this.missionid = missionid;
   }
   public String getReply_content() {
     return this.reply_content;
   }
   public void setReply_content(String reply_content) {
     this.reply_content = reply_content;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public String getContent() {
     return this.content;
   }
   public void setContent(String content) {
     this.content = content;
   }
   public int getNpcid() {
     return this.npcid;
   }
   public ArrayList<DialogReply> getList() {
     return this.list;
   }
   public void setList(ArrayList<DialogReply> list) {
     this.list = list;
   }
   public void setNpcid(int npcid) {
     this.npcid = npcid;
   }
   public String getNpcName() {
     return this.npcName;
   }
   public void setNpcName(String npcName) {
     this.npcName = npcName;
   }
   public short getType() {
     return this.type;
   }
   public void setType(short type) {
     this.type = type;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.npcid);
 
     if (this.noheader == 1)
       out.putInt(this.header);
     else {
       out.putInt(this.header + 110000);
     }
 
     if (this.npcName == null)
       out.putPrefixedString("", 1, getChar(isutf8));
     else {
       out.putPrefixedString(this.npcName, 1, getChar(isutf8));
     }
 
     out.putUnsigned(this.type);
 
     out.putUnsignedShort(this.missionid);
 
     if (this.conlist.size() > 10) {
       out.putUnsigned((short)10);
     }
     else {
       out.putUnsigned((short)this.conlist.size());
     }
 
     for (int i = 0; (i < this.conlist.size()) && (i < 10); i++) {
       String[] aa = new String[2];
       aa = (String[])this.conlist.get(i);
       this.dialog_type = Integer.parseInt(aa[0]);
       this.content = aa[1];
       out.putUnsigned((short)this.dialog_type);
 
       out.putPrefixedString(this.content, 2, getChar(isutf8));
     }
 
     if (this.list != null)
     {
       for (int i = 0; i < this.list.size(); i++) {
         DialogReply reply = new DialogReply();
         reply = (DialogReply)this.list.get(i);
         out.putUnsignedShort(reply.getAct_id());
         out.putInt(reply.getP1());
         out.putInt(reply.getP2());
         out.putInt(reply.getP3());
         out.putInt(reply.getP4());
         out.putInt(reply.getP5());
 
         if (this.list.size() > 1) {
           if (reply.getMissionid() == 0) {
             out.putUnsignedShort(this.missionid);
           }
           else
             out.putUnsignedShort(reply.getMissionid());
         }
         else {
           out.putUnsignedShort(reply.getMissionid());
         }
         out.putUnsigned((short)(i + 1));
 
         out.putPrefixedString(reply.getContent(), 1, getChar(isutf8));
 
         out.putUnsigned((short)reply.getState());
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public String getPrizemessage()
   {
     return this.prizemessage;
   }
   public void setPrizemessage(String prizemessage) {
     this.prizemessage = prizemessage;
   }
   public String getNpcHead() {
     return this.npcHead;
   }
   public void setNpcHead(String npcHead) {
     this.npcHead = npcHead;
   }
   public String getUserHead() {
     return this.userHead;
   }
   public void setUserHead(String userHead) {
     this.userHead = userHead;
   }
   public String getUsername() {
     return this.username;
   }
   public void setUsername(String username) {
     this.username = username;
   }
   public ArrayList<String[]> getConlist() {
     return this.conlist;
   }
   public void setConlist(ArrayList<String[]> conlist) {
     this.conlist = conlist;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.NpcDialog_Pack
 * JD-Core Version:    0.6.2
 */