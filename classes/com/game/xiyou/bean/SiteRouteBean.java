 package com.game.xiyou.bean;
 
 import java.util.ArrayList;
 
 public class SiteRouteBean
 {
   private int status;
   private ArrayList<SiteBean> routelist = new ArrayList();
   private ArrayList<Integer> exceptlist = new ArrayList();
   private ArrayList<routebean> newroutelist = new ArrayList();
   private int x;
   private int y;
   private int needfight;
   private int target_site_id;
 
   public int getNeedfight()
   {
     return this.needfight;
   }
 
   public void setNeedfight(int needfight) {
     this.needfight = needfight;
   }
 
   public int getStatus()
   {
     return this.status;
   }
 
   public int getX() {
     return this.x;
   }
 
   public int getY() {
     return this.y;
   }
 
   public void setStatus(int status) {
     this.status = status;
   }
 
   public void setX(int x) {
     this.x = x;
   }
 
   public void setY(int y) {
     this.y = y;
   }
 
   public void addSiteRout(SiteBean sb) {
     this.routelist.add(sb);
   }
 
   public void addExceptSiteList(int siteid) {
     Integer siteobj = new Integer(siteid);
     this.exceptlist.add(siteobj);
   }
 
   public ArrayList<SiteBean> getSiteRout() {
     return this.routelist;
   }
 
   public ArrayList<routebean> getNewroutelist() {
     return this.newroutelist;
   }
 
   public ArrayList<Integer> getExceptSiteList() {
     return this.exceptlist;
   }
 
   public void remoteLastSite() {
     int size = this.routelist.size();
     if (size > 0)
       this.routelist.remove(size - 1);
   }
 
   public int getTarget_site_id()
   {
     return this.target_site_id;
   }
 
   public void setTarget_site_id(int target_site_id) {
     this.target_site_id = target_site_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SiteRouteBean
 * JD-Core Version:    0.6.2
 */