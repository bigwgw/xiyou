 package com.game.xiyou.bean;
 
 public class ArmingIncAttValueTemp
 {
   int n_qx = 0;
   int n_jl = 0;
   int n_ll = 0;
   int n_mj = 0;
   int n_level = 0;
 
   float k_wl = 0.0F;
   float k_xi = 0.0F;
   float k_feng = 0.0F;
   float k_luan = 0.0F;
   float k_wei = 0.0F;
   float k_fa = 0.0F;
   float k_yao = 0.0F;
   float k_du = 0.0F;
   float k_ll = 0.0F;
   float k_ss = 0.0F;
 
   int ap = 0;
   int df = 0;
   int hp = 0;
   int mp = 0;
 
   int a_qx = 0;
   int a_jl = 0;
   int a_ll = 0;
   int a_mj = 0;
 
   float r_mz = 0.0F;
   float r_bj = 0.0F;
   float r_fj = 0.0F;
   float r_zm = 0.0F;
   float r_mf = 0.0F;
   float r_fz = 0.0F;
   float r_hb = 0.0F;
   private int sp;
   float r_lj;
   int lj_count;
   int wood = 5;
 
   public void incLj_count(int lj_count) {
     this.lj_count += lj_count;
   }
 
   public void incA_jl(int a_jl) {
     this.a_jl += a_jl;
   }
 
   public void incA_ll(int a_ll) {
     this.a_ll += a_ll;
   }
 
   public void incA_mj(int a_mj) {
     this.a_mj += a_mj;
   }
 
   public void incA_qx(int a_qx) {
     this.a_qx += a_qx;
   }
 
   public void incAp(int ap) {
     this.ap += ap;
   }
 
   public void incDf(int df) {
     this.df += df;
   }
 
   public void incHp(int hp) {
     this.hp += hp;
   }
 
   public void incK_du(float k_du) {
     this.k_du += k_du;
   }
 
   public void incK_ll(float k_ll) {
     this.k_ll += k_ll;
   }
 
   public void incK_feng(float k_feng) {
     this.k_feng += k_feng;
   }
 
   public void incK_luan(float k_luan) {
     this.k_luan += k_luan;
   }
 
   public void incK_wei(float k_wei) {
     this.k_wei += k_wei;
   }
 
   public void incK_xi(float k_xi) {
     this.k_xi += k_xi;
   }
 
   public void incK_wl(float k_wl) {
     this.k_wl += k_wl;
   }
 
   public void incK_yao(float k_yao) {
     this.k_yao += k_yao;
   }
 
   public void incK_ss(float k_ss) {
     this.k_ss += k_ss;
   }
 
   public void incMp(int mp) {
     this.mp += mp;
   }
 
   public void incN_jl(int n_jl) {
     this.n_jl += n_jl;
   }
 
   public void incN_level(int n_level) {
     this.n_level += n_level;
   }
 
   public void incN_ll(int n_ll) {
     this.n_ll += n_ll;
   }
 
   public void incN_mj(int n_mj) {
     this.n_mj += n_mj;
   }
 
   public void incN_qx(int n_qx) {
     this.n_qx += n_qx;
   }
 
   public void incR_bj(float r_bj) {
     this.r_bj += r_bj;
   }
 
   public void incR_fj(float r_fj) {
     this.r_fj += r_fj;
   }
 
   public void incR_lj(float r_lj) {
     this.r_lj += r_lj;
   }
 
   public void incR_fz(float r_fz) {
     this.r_fz += r_fz;
   }
 
   public void incR_hb(float r_hb) {
     this.r_hb += r_hb;
   }
 
   public void incR_mf(float r_mf) {
     this.r_mf += r_mf;
   }
 
   public void incR_mz(float r_mz) {
     this.r_mz += r_mz;
   }
 
   public void incR_zm(float r_zm) {
     this.r_zm += r_zm;
   }
 
   public void incK_fa(float k_fa) {
     this.k_fa += k_fa;
   }
 
   public void incSp(int sp) {
     this.sp += sp;
   }
 
   public void incWood(int wood) {
     this.wood = wood;
   }
 
   public int getA_jl() {
     return this.a_jl;
   }
 
   public int getA_ll() {
     return this.a_ll;
   }
 
   public int getA_mj() {
     return this.a_mj;
   }
 
   public int getA_qx() {
     return this.a_qx;
   }
 
   public int getAp() {
     return this.ap;
   }
 
   public int getDf() {
     return this.df;
   }
 
   public int getHp() {
     return this.hp;
   }
 
   public float getK_du() {
     return this.k_du;
   }
 
   public float getK_fa() {
     return this.k_fa;
   }
 
   public float getK_feng() {
     return this.k_feng;
   }
 
   public float getK_luan() {
     return this.k_luan;
   }
 
   public float getK_wei() {
     return this.k_wei;
   }
 
   public float getK_wl() {
     return this.k_wl;
   }
 
   public float getK_xi() {
     return this.k_xi;
   }
 
   public float getK_yao() {
     return this.k_yao;
   }
 
   public float getK_ss() {
     return this.k_ss;
   }
 
   public int getMp() {
     return this.mp;
   }
 
   public int getN_jl() {
     return this.n_jl;
   }
 
   public int getN_level() {
     return this.n_level;
   }
 
   public int getN_ll() {
     return this.n_ll;
   }
 
   public int getN_mj() {
     return this.n_mj;
   }
 
   public int getN_qx() {
     return this.n_qx;
   }
 
   public float getR_bj() {
     return this.r_bj;
   }
 
   public float getR_fj() {
     return this.r_fj;
   }
 
   public float getR_fz() {
     return this.r_fz;
   }
 
   public float getR_hb() {
     return this.r_hb;
   }
 
   public float getR_mf() {
     return this.r_mf;
   }
 
   public float getR_mz() {
     return this.r_mz;
   }
 
   public float getR_zm() {
     return this.r_zm;
   }
 
   public int getSp() {
     return this.sp;
   }
 
   public float getK_ll() {
     return this.k_ll;
   }
 
   public float getR_lj() {
     return this.r_lj;
   }
 
   public int getLj_count() {
     return this.lj_count;
   }
 
   public int getWood() {
     return this.wood;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ArmingIncAttValueTemp
 * JD-Core Version:    0.6.2
 */