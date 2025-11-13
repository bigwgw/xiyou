 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.message.SkymobiProtocolMessage;
 import java.util.ArrayList;
 
 public class SanguoRequest extends SkymobiProtocolMessage
 {
   private int hallState;
   private int act_id;
   private int type = 0;
 
   private int is_Cipher = 0;
   private String sid;
   private int p1;
   private int p2;
   private int p3;
   private int p4;
   private int p5;
   private String p_str1 = "";
   private String p_str2 = "";
   private String p_str3 = "";
   private int count;
   private long Account_id;
   private ArrayList<ReqListBean> list = new ArrayList();
 
   private int cln_type = 0;
   private String user_ip;
   private String cln_ver = null;
   private int sg_userid;
   private int cid = 0;
 
   private String IMEI = "";
   private String phone = "";
 
   private String str_userid = "";
 
   private int socket = 0;
   private String socketID;
   private String spec_para = "";
 
   private int intefaceID = 0;
 
   private boolean is_GQ = false;
 
   private int td = 0;
 
   public int getTd() {
     return this.td;
   }
 
   public void setTd(int td) {
     this.td = td;
   }
 
   public long getSg_userid() {
     return getAccount_id();
   }
 
   public String getIMEI() {
     return this.IMEI;
   }
 
   public void setIMEI(String iMEI) {
     this.IMEI = iMEI;
   }
 
   public void setSg_userid(int sg_userid) {
     this.sg_userid = sg_userid;
   }
 
   public String getCln_ver() {
     if ((this.cln_ver == null) || (this.cln_ver == "")) {
       return "0";
     }
     return this.cln_ver;
   }
 
   public void setCln_ver(String cln_ver) {
     this.cln_ver = cln_ver;
   }
 
   public ArrayList<ReqListBean> getList() {
     return this.list;
   }
 
   public void setList(ArrayList<ReqListBean> list) {
     this.list = list;
   }
 
   public SanguoRequest()
   {
     if ((SanGuoUtil.getAppname() == null) || (!SanGuoUtil.getAppname().equals("HYTC")))
     {
       setMsgCode(16673);
     }
   }
 
   public int getHallState()
   {
     return this.hallState;
   }
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public boolean isIs_GQ()
   {
     return this.is_GQ;
   }
 
   public void setIs_GQ(boolean isGQ) {
     this.is_GQ = isGQ;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public String getP_str1() {
     return this.p_str1;
   }
 
   public String getP_str2() {
     return this.p_str2;
   }
   public int getP1() {
     return this.p1;
   }
 
   public int getP2() {
     return this.p2;
   }
 
   public int getP3() {
     return this.p3;
   }
 
   protected void decodeBody(SkymobiBuffer in)
   {
     try
     {
       this.hallState = in.getUnsignedShort();
       this.act_id = in.getUnsignedShort();
       this.sid = in.getPrefixedString(2);
 
       this.type = in.getUnsignedShort();
 
       if (this.type == 0)
       {
         this.p1 = in.getInt();
         this.p2 = in.getInt();
         this.p3 = in.getInt();
         this.p4 = in.getInt();
         this.p5 = in.getInt();
 
         this.p_str1 = in.getPrefixedString(2);
         this.p_str2 = in.getPrefixedString(2);
         this.p_str3 = in.getPrefixedString(2);
       }
       else if (this.type == 1)
       {
         this.count = in.getUnsigned();
 
         for (int i = 0; i < this.count; i++) {
           ReqListBean re = new ReqListBean();
           re.setP1(in.getInt());
           re.setP2(in.getInt());
           re.setP3(in.getInt());
           re.setP4(in.getInt());
           re.setP5(in.getInt());
           this.list.add(re);
         }
       } else if (this.type == 10) {
         this.p1 = in.getInt();
         this.p2 = in.getInt();
         this.p3 = in.getInt();
         this.p4 = in.getInt();
         this.p5 = in.getInt();
 
         this.p_str1 = in.getPrefixedString(2);
         this.p_str2 = in.getPrefixedString(2);
         this.p_str3 = in.getPrefixedString(2);
         this.cln_ver = "21000";
       } else if (this.type == 11) {
         this.count = in.getUnsigned();
 
         for (int i = 0; i < this.count; i++) {
           ReqListBean re = new ReqListBean();
           re.setP1(in.getInt());
           re.setP2(in.getInt());
           re.setP3(in.getInt());
           re.setP4(in.getInt());
           re.setP5(in.getInt());
           this.list.add(re);
         }
         this.cln_ver = "21000";
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public String toString()
   {
     return String.format("Request : hallState=%d,act_id=%d,sid=%s,p1=%d,p2=%d,p3=%d,p34=%d,p5=%d,p_str1=%s,p_str2=%s,p_str3=%s ", new Object[] { this.sid, Integer.valueOf(this.act_id), this.sid, Integer.valueOf(this.p1), Integer.valueOf(this.p2), Integer.valueOf(this.p3), Integer.valueOf(this.p4), Integer.valueOf(this.p5), this.p_str1, this.p_str2, this.p_str3 });
   }
 
   public String getP_str3() {
     return this.p_str3;
   }
 
   public int getP4() {
     return this.p4;
   }
 
   public int getP5() {
     return this.p5;
   }
 
   public void setP_str1(String p_str1) {
     this.p_str1 = p_str1;
   }
 
   public void setP_str2(String p_str2) {
     this.p_str2 = p_str2;
   }
 
   public void setP_str3(String p_str3) {
     this.p_str3 = p_str3;
   }
 
   public void setP1(int p1) {
     this.p1 = p1;
   }
 
   public void setP2(int p2) {
     this.p2 = p2;
   }
 
   public void setP3(int p3) {
     this.p3 = p3;
   }
 
   public void setP4(int p4) {
     this.p4 = p4;
   }
 
   public void setP5(int p5) {
     this.p5 = p5;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public int getCount() {
     return this.count;
   }
 
   public void setCount(int count) {
     this.count = count;
   }
 
   public void setHallState(int hallState) {
     this.hallState = hallState;
   }
 
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
 
   public long getAccount_id() {
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
       if (this.Account_id == 0L) {
         return this.sg_userid;
       }
       return this.Account_id;
     }
 
     return getSkyId();
   }
 
   public void setAccount_id(long account_id)
   {
     this.Account_id = account_id;
   }
 
   public int getCln_type() {
     return this.cln_type;
   }
 
   public void setCln_type(int cln_type) {
     this.cln_type = cln_type;
   }
 
   public String getUser_ip() {
     return this.user_ip;
   }
 
   public void setUser_ip(String user_ip) {
     this.user_ip = user_ip;
   }
 
   public int getCid() {
     return this.cid;
   }
 
   public void setCid(int cid) {
     this.cid = cid;
   }
 
   public String getPhone() {
     return this.phone;
   }
 
   public void setPhone(String phone) {
     this.phone = phone;
   }
 
   public String getStr_userid() {
     return this.str_userid;
   }
 
   public void setStr_userid(String strUserid) {
     this.str_userid = strUserid;
   }
 
   public int getIs_Cipher() {
     return this.is_Cipher;
   }
   public void setIs_Cipher(int is_Cipher) {
     this.is_Cipher = is_Cipher;
   }
   public String getSocketID() {
     return this.socketID;
   }
   public void setSocketID(String socketID) {
     this.socketID = socketID;
   }
   public void setSocket(int socket) {
     this.socket = socket;
   }
   public int getSocket() {
     return this.socket;
   }
   public boolean isSocket() {
     return (this.socket == 1) || (this.socket == 2);
   }
   public String getSpec_para() {
     return this.spec_para;
   }
   public void setSpec_para(String spec_para) {
     this.spec_para = spec_para;
   }
   public int getIntefaceID() {
     return this.intefaceID;
   }
   public void setIntefaceID(int intefaceID) {
     this.intefaceID = intefaceID;
   }

 Object getSkyId() {
	// TODO Auto-generated method stub
	return null;
}

public long getSkyId() {
	// TODO Auto-generated method stub
	return 0;
}

public byte[] getTerInfo() {
	// TODO Auto-generated method stub
	return null;
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SanguoRequest
 * JD-Core Version:    0.6.2
 */