 package com.game.xiyou.bean;
 
 import com.game.xiyou.logic.User;
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class Arming_Bean
 {
   int id = 0;
   int class_id = 0;
   int type = 0;
   int base_id = 0;
   String name = "";
   String pic = "";
   String desc = "";
   int level = 1;
 
   int n_qx = 0;
   int n_jl = 0;
   int n_ll = 0;
   int n_mj = 0;
   int n_level = 0;
 
   int k_wl = 0;
   int k_xi = 0;
   int k_feng = 0;
   int k_luan = 0;
   int k_wei = 0;
   int k_fa = 0;
   int k_yao = 0;
   int k_du = 0;
   int k_ll = 0;
   int k_ss = 0;
 
   int ap = 0;
   int df = 0;
   int hp = 0;
   int mp = 0;
   int sp = 0;
 
   int a_qx = 0;
   int a_jl = 0;
   int a_ll = 0;
   int a_mj = 0;
 
   int r_mz = 0;
   int r_bj = 0;
   int r_fj = 0;
   int r_zm = 0;
   int r_mf = 0;
   int r_fz = 0;
   int r_hb = 0;
 
   int weight = 0;
 
   int price = 0;
 
   int user_id = 0;
   int sh_id = 0;
 
   Date creation_date = new Date();
   int state = 0;
   int is_use;
   int xq_1 = 0;
   int xq_2 = 0;
   int xq_3 = 0;
   int xq;
   int c_user = 0;
 
   int is_lock = 0;
   private int roletype;
   private int r_lj;
   private float r_lj_f;
   private int lj_count;
   private int loc_id = 0;
 
   private int wood = 5;
   private boolean body;
   private boolean left_hand;
   private boolean right_hand;
   private boolean neck;
   private boolean head;
   private boolean foot;
   private boolean can_up_or_buy = false;
   private int bd_arming;
 
   public boolean isCan_up_or_buy()
   {
     return this.can_up_or_buy;
   }
 
   public void setCan_up_or_buy(boolean canUpOrBuy) {
     this.can_up_or_buy = canUpOrBuy;
   }
 
   public boolean isBody() {
     return this.body;
   }
 
   public void setBody(boolean body) {
     this.body = body;
   }
 
   public boolean isLeft_hand() {
     return this.left_hand;
   }
 
   public void setLeft_hand(boolean leftHand) {
     this.left_hand = leftHand;
   }
 
   public boolean isRight_hand() {
     return this.right_hand;
   }
 
   public void setRight_hand(boolean rightHand) {
     this.right_hand = rightHand;
   }
 
   public boolean isNeck() {
     return this.neck;
   }
 
   public void setNeck(boolean neck) {
     this.neck = neck;
   }
 
   public boolean isHead() {
     return this.head;
   }
 
   public void setHead(boolean head) {
     this.head = head;
   }
 
   public boolean isFoot() {
     return this.foot;
   }
 
   public void setFoot(boolean foot) {
     this.foot = foot;
   }
 
   public int getLj_count() {
     return this.lj_count;
   }
 
   public void setLj_count(int lj_count) {
     this.lj_count = lj_count;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 
   public void setR_lj_f(float r_lj_f) {
     this.r_lj_f = r_lj_f;
   }
 
   public float getR_mz_f() {
     return this.r_mz / 100.0F;
   }
 
   public float getR_bj_f() {
     return this.r_bj / 100.0F;
   }
 
   public float getR_fj_f() {
     return this.r_fj / 100.0F;
   }
 
   public float getR_zm_f() {
     return this.r_zm / 100.0F;
   }
 
   public float getR_mf_f() {
     return this.r_mf / 100.0F;
   }
 
   public float getR_fz_f() {
     return this.r_fz / 100.0F;
   }
 
   public float getR_lj_f() {
     return this.r_lj / 100.0F;
   }
 
   public float getR_hb_f() {
     return this.r_hb / 100.0F;
   }
 
   public float getK_wl_f()
   {
     return this.k_wl / 100.0F;
   }
 
   public float getK_xi_f() {
     return this.k_xi / 100.0F;
   }
 
   public float getK_feng_f() {
     return this.k_feng / 100.0F;
   }
 
   public float getK_luan_f() {
     return this.k_luan / 100.0F;
   }
 
   public float getK_wei_f() {
     return this.k_wei / 100.0F;
   }
 
   public float getK_fa_f() {
     return this.k_fa / 100.0F;
   }
 
   public float getK_yao_f() {
     return this.k_yao / 100.0F;
   }
 
   public float getK_du_f() {
     return this.k_du / 100.0F;
   }
 
   public float getK_ll_f() {
     return this.k_ll / 100.0F;
   }
 
   public float getK_ss_f() {
     return this.k_ss / 100.0F;
   }
 
   public int getA_jl()
   {
     return this.a_jl;
   }
 
   public void setA_jl(int a_jl) {
     this.a_jl = a_jl;
   }
 
   public int getA_ll() {
     return this.a_ll;
   }
 
   public void setA_ll(int a_ll) {
     this.a_ll = a_ll;
   }
 
   public int getA_mj() {
     return this.a_mj;
   }
 
   public void setA_mj(int a_mj) {
     this.a_mj = a_mj;
   }
 
   public int getA_qx() {
     return this.a_qx;
   }
 
   public void setA_qx(int a_qx) {
     this.a_qx = a_qx;
   }
 
   public int getAp() {
     return this.ap;
   }
 
   public void setAp(int ap) {
     this.ap = ap;
   }
 
   public int getBase_id() {
     return this.base_id;
   }
 
   public void setBase_id(int base_id) {
     this.base_id = base_id;
   }
 
   public int getClass_id() {
     return this.class_id;
   }
 
   public void setClass_id(int class_id) {
     this.class_id = class_id;
   }
 
   public String getDesc() {
     return this.desc;
   }
 
   public void setDesc(String desc) {
     this.desc = desc;
   }
 
   public int getDf() {
     return this.df;
   }
 
   public void setDf(int df) {
     this.df = df;
   }
 
   public int getHp() {
     return this.hp;
   }
 
   public void setHp(int hp) {
     this.hp = hp;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getK_du() {
     return this.k_du;
   }
 
   public void setK_du(int k_du) {
     this.k_du = k_du;
   }
 
   public int getK_fa() {
     return this.k_fa;
   }
 
   public void setK_fa(int k_fa) {
     this.k_fa = k_fa;
   }
 
   public int getK_feng() {
     return this.k_feng;
   }
 
   public void setK_feng(int k_feng) {
     this.k_feng = k_feng;
   }
 
   public int getK_luan() {
     return this.k_luan;
   }
 
   public void setK_luan(int k_luan) {
     this.k_luan = k_luan;
   }
 
   public int getK_wei() {
     return this.k_wei;
   }
 
   public void setK_wei(int k_wei) {
     this.k_wei = k_wei;
   }
 
   public int getK_wl() {
     return this.k_wl;
   }
 
   public void setK_wl(int k_wl) {
     this.k_wl = k_wl;
   }
 
   public int getK_xi() {
     return this.k_xi;
   }
 
   public void setK_xi(int k_xi) {
     this.k_xi = k_xi;
   }
 
   public int getK_yao() {
     return this.k_yao;
   }
 
   public void setK_yao(int k_yao) {
     this.k_yao = k_yao;
   }
 
   public int getLevel() {
     return this.level;
   }
 
   public void setLevel(int level) {
     this.level = level;
   }
 
   public int getMp() {
     return this.mp;
   }
 
   public void setMp(int mp) {
     this.mp = mp;
   }
 
   public int getN_jl() {
     return this.n_jl;
   }
 
   public void setN_jl(int n_jl) {
     this.n_jl = n_jl;
   }
 
   public int getN_ll() {
     return this.n_ll;
   }
 
   public void setN_ll(int n_ll) {
     this.n_ll = n_ll;
   }
 
   public int getN_mj() {
     return this.n_mj;
   }
 
   public void setN_mj(int n_mj) {
     this.n_mj = n_mj;
   }
 
   public int getN_qx() {
     return this.n_qx;
   }
 
   public void setN_qx(int n_qx) {
     this.n_qx = n_qx;
   }
 
   public String getPic() {
     return this.pic;
   }
 
   public void setPic(String pic) {
     this.pic = pic;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public int getPrice() {
     return this.price;
   }
 
   public void setPrice(int price) {
     this.price = price;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public int getWeight() {
     return this.weight;
   }
 
   public void setWeight(int weight) {
     this.weight = weight;
   }
 
   public String getXG()
   {
     String rtn = "";
 
     if (this.ap > 0) {
       rtn = rtn + "攻击力+" + this.ap + ",";
     }
     if (this.df > 0) {
       rtn = rtn + "防御力+" + this.df + ",";
     }
     if (this.hp > 0) {
       rtn = rtn + "气血+" + this.hp + ",";
     }
     if (this.mp > 0) {
       rtn = rtn + "法力+" + this.mp + ",";
     }
     if (this.sp > 0) {
       rtn = rtn + "速度+" + this.sp + ",";
     }
 
     if (this.a_qx > 0) {
       rtn = rtn + "体质+" + this.a_qx + ",";
     }
     if (this.a_jl > 0) {
       rtn = rtn + "慧根+" + this.a_jl + ",";
     }
     if (this.a_ll > 0) {
       rtn = rtn + "力量+" + this.a_ll + ",";
     }
     if (this.a_mj > 0) {
       rtn = rtn + "敏捷+" + this.a_mj + ",";
     }
 
     if (this.r_mz > 0) {
       rtn = rtn + "命中率+" + this.r_mz + "%,";
     }
     if (this.r_bj > 0) {
       rtn = rtn + "暴击率+" + this.r_bj + "%,";
     }
     if (this.r_fj > 0) {
       rtn = rtn + "反击率+" + this.r_fj + "%,";
     }
     if (this.r_zm > 0) {
       rtn = rtn + "致命率+" + this.r_zm + "%,";
     }
     if (this.r_mf > 0) {
       rtn = rtn + "法术暴+" + this.r_mf + "%,";
     }
     if (this.r_fz > 0) {
       rtn = rtn + "反震率+" + this.r_fz + "%,";
     }
     if (this.r_hb > 0) {
       rtn = rtn + "躲避率+" + this.r_hb + "%,";
     }
     if (this.r_lj > 0) {
       rtn = rtn + "连击率+" + this.r_lj + "%,";
     }
 
     if (this.k_wl > 0) {
       rtn = rtn + "抗物理+" + this.k_wl + ",";
     }
     if (this.k_xi > 0) {
       rtn = rtn + "抗玄击+" + this.k_xi + ",";
     }
     if (this.k_feng > 0) {
       rtn = rtn + "抗封印+" + this.k_feng + ",";
     }
     if (this.k_luan > 0) {
       rtn = rtn + "抗扰乱+" + this.k_luan + ",";
     }
     if (this.k_wei > 0) {
       rtn = rtn + "抗定身+" + this.k_wei + ",";
     }
     if (this.k_fa > 0) {
       rtn = rtn + "抗飞砂+" + this.k_fa + ",";
     }
     if (this.k_yao > 0) {
       rtn = rtn + "抗真火+" + this.k_yao + ",";
     }
     if (this.k_du > 0) {
       rtn = rtn + "抗万毒+" + this.k_du + ",";
     }
     if (this.k_ll > 0) {
       rtn = rtn + "抗雷霆+" + this.k_ll + ",";
     }
     if (this.k_ss > 0) {
       rtn = rtn + "抗舍生+" + this.k_ss + ",";
     }
     if (this.lj_count > 0) {
       rtn = rtn + "连击次数+" + this.lj_count + ",";
     }
 
     if (rtn.length() > 1) {
       rtn = rtn.substring(0, rtn.length() - 1);
     }
 
     return rtn;
   }
 
   public String getNeed(String sid)
   {
     String rtn = "";
     String user_str = "";
     boolean can_eq = true;
 
     if (this.n_qx > 0) {
       int tmp = User.getHp_p(sid);
       rtn = rtn + "体质大于" + this.n_qx + ",";
       user_str = user_str + "体质:" + tmp + ",";
 
       if (this.n_qx > tmp) {
         can_eq = false;
       }
 
     }
 
     if (this.n_jl > 0) {
       int tmp = User.getMp_p(sid);
       rtn = rtn + "慧根大于" + this.n_jl + ",";
       user_str = user_str + "慧根:" + tmp + ",";
 
       if (this.n_jl > tmp) {
         can_eq = false;
       }
     }
 
     if (this.n_ll > 0) {
       int tmp = User.getAp_p(sid);
       rtn = rtn + "力量大于" + this.n_ll + ",";
       user_str = user_str + "力量:" + tmp + ",";
 
       if (this.n_ll > tmp) {
         can_eq = false;
       }
     }
 
     if (this.n_mj > 0) {
       int tmp = User.getSp_p(sid);
       rtn = rtn + "敏捷大于" + this.n_mj + ",";
       user_str = user_str + "敏捷:" + tmp + ",";
 
       if (this.n_mj > tmp) {
         can_eq = false;
       }
     }
 
     if (this.n_level > 0) {
       int tmp = User.getLvl(sid);
       rtn = rtn + "等级大于" + this.n_level + ",";
       user_str = user_str + "等级:" + tmp + ",";
 
       if (this.n_level > tmp) {
         can_eq = false;
       }
     }
 
     if (user_str.length() > 1) {
       user_str = user_str.substring(0, user_str.length() - 1);
       user_str = "您当前的:" + user_str;
       if (can_eq)
         user_str = user_str + "(可以装备)";
       else {
         user_str = user_str + "(不可装备)";
       }
     }
 
     if (rtn.length() > 1) {
       rtn = rtn.substring(0, rtn.length() - 1);
       rtn = rtn + "<br/>";
       rtn = rtn + user_str;
     }
 
     return rtn;
   }
 
   public int getUser_id()
   {
     return this.user_id;
   }
 
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public int getSh_id() {
     return this.sh_id;
   }
 
   public void setSh_id(int sh_id) {
     this.sh_id = sh_id;
   }
 
   public int getR_bj() {
     return this.r_bj;
   }
 
   public void setR_bj(int r_bj) {
     this.r_bj = r_bj;
   }
 
   public int getR_fj() {
     return this.r_fj;
   }
 
   public void setR_fj(int r_fj) {
     this.r_fj = r_fj;
   }
 
   public int getR_fz() {
     return this.r_fz;
   }
 
   public void setR_fz(int r_fz) {
     this.r_fz = r_fz;
   }
 
   public int getR_hb() {
     return this.r_hb;
   }
 
   public void setR_hb(int r_hb) {
     this.r_hb = r_hb;
   }
 
   public int getR_mf() {
     return this.r_mf;
   }
 
   public void setR_mf(int r_mf) {
     this.r_mf = r_mf;
   }
 
   public int getR_mz() {
     return this.r_mz;
   }
 
   public void setR_mz(int r_mz) {
     this.r_mz = r_mz;
   }
 
   public int getR_zm() {
     return this.r_zm;
   }
 
   public void setR_zm(int r_zm) {
     this.r_zm = r_zm;
   }
 
   public Date getCreation_date() {
     return this.creation_date;
   }
 
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 
   public String getTimeDateFormat()
   {
     SimpleDateFormat df = new SimpleDateFormat("dd日 HH:mm");
 
     return df.format(this.creation_date);
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public int getN_level() {
     return this.n_level;
   }
 
   public void setN_level(int n_level) {
     this.n_level = n_level;
   }
 
   public int getSp() {
     return this.sp;
   }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 
   public Arming_Bean clone() {
     Arming_Bean cab = new Arming_Bean();
 
     cab.setId(this.id);
     cab.setClass_id(this.class_id);
     cab.setType(this.type);
     cab.setBase_id(this.base_id);
     cab.setName(this.name);
     cab.setPic(this.pic);
     cab.setDesc(this.desc);
     cab.setLevel(this.level);
 
     cab.setN_jl(this.n_jl);
     cab.setN_level(this.n_level);
     cab.setN_ll(this.n_ll);
     cab.setN_mj(this.n_mj);
     cab.setN_qx(this.n_qx);
 
     cab.setK_du(this.k_du);
     cab.setK_fa(this.k_fa);
     cab.setK_feng(this.k_feng);
     cab.setK_luan(this.k_luan);
     cab.setK_wei(this.k_wei);
     cab.setK_wl(this.k_wl);
     cab.setK_xi(this.k_xi);
     cab.setK_yao(this.k_yao);
     cab.setK_ll(this.k_ll);
 
     cab.setAp(this.ap);
     cab.setDf(this.df);
     cab.setHp(this.hp);
     cab.setMp(this.mp);
     cab.setSp(this.sp);
 
     cab.setA_jl(this.a_jl);
     cab.setA_ll(this.a_ll);
     cab.setA_mj(this.a_mj);
     cab.setA_qx(this.a_qx);
 
     cab.setR_bj(this.r_bj);
     cab.setR_fj(this.r_fj);
     cab.setR_fz(this.r_fz);
     cab.setR_hb(this.r_hb);
     cab.setR_mf(this.r_mf);
     cab.setR_mz(this.r_mz);
     cab.setR_zm(this.r_zm);
 
     cab.setWeight(this.weight);
     cab.setPrice(this.price);
     cab.setSh_id(this.sh_id);
     cab.setCreation_date(this.creation_date);
     cab.setState(this.state);
 
     return cab;
   }
 
   public int getXq_1()
   {
     return this.xq_1;
   }
 
   public void setXq_1(int xq_1) {
     this.xq_1 = xq_1;
   }
 
   public int getXq_2() {
     return this.xq_2;
   }
 
   public void setXq_2(int xq_2) {
     this.xq_2 = xq_2;
   }
 
   public int getXq_3() {
     return this.xq_3;
   }
 
   public void setXq_3(int xq_3) {
     this.xq_3 = xq_3;
   }
 
   public int getXq_count()
   {
     int c = 0;
     if (this.xq_1 > 0) {
       c++;
     }
     if (this.xq_2 > 0) {
       c++;
     }
     if (this.xq_3 > 0) {
       c++;
     }
 
     return c;
   }
 
   public int getK_ll() {
     return this.k_ll;
   }
 
   public void setK_ll(int k_ll) {
     this.k_ll = k_ll;
   }
 
   public int getC_user() {
     return this.c_user;
   }
 
   public void setC_user(int c_user) {
     this.c_user = c_user;
   }
 
   public String getCreateDate() {
     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     return df.format(this.creation_date);
   }
 
   public int getIs_lock() {
     return this.is_lock;
   }
 
   public int getR_lj() {
     return this.r_lj;
   }
 
   public void setIs_lock(int is_lock) {
     this.is_lock = is_lock;
   }
 
   public void setR_lj(int r_lj) {
     this.r_lj = r_lj;
   }
 
   public int getIs_use() {
     return this.is_use;
   }
 
   public void setIs_user(int is_use) {
     this.is_use = is_use;
   }
 
   public int getXq() {
     return this.xq;
   }
 
   public void setXq(int xq) {
     this.xq = xq;
   }
 
   public void setIs_use(int is_use) {
     this.is_use = is_use;
   }
 
   public int getK_ss() {
     return this.k_ss;
   }
 
   public void setK_ss(int k_ss) {
     this.k_ss = k_ss;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public int getLoc_id() {
     return this.loc_id;
   }
 
   public void setLoc_id(int locId) {
     this.loc_id = locId;
   }
 
   public void setBd_arming(int bd_arming) {
     this.bd_arming = bd_arming;
   }
 
   public int getBd_arming() {
     return this.bd_arming;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Arming_Bean
 * JD-Core Version:    0.6.2
 */