 package com.game.xiyou.mtk.logic;
 
 import com.game.xiyou.mtk.bean.YXHD_infobean;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.DriverManager;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class YXHD_Logic
 {
   static String[] conndb = { "sanguo_chibi", "lwsg", "sg_guandu", "sanguo_jiange", "sanguo_changbanpo", "sanguo_dingjunshan", "sanguo_chencang", "sanguo_hanguguan", "sanguo_huarongdao", "sanguo_yiling", "sanguo_bowangpo", "sanguo_wuzhangyuan", "sanguo_pengcheng", "sanguo_longzhong", "sanguo_yangpingguan", "sanguo_mianzhuguan", "sanguo_hefei", "sanguo_julu", "sanguo_wuguan", "sanguo_baima", "sanguo_jiulishan", "sanguo_xiaoyaojin", "sanguo_taishan", "sanguo_tongguan", "sanguo_jieting", "sanguo_luoyang", "sanguo_changan", "sanguo_xuchang", "sanguo_jianye", "sanguo_jianan", "sanguo_chaisang", "sanguo_xinye", "sanguo_changsha", "sanguo_jiangling", "sanguo_guiyang", "sanguo_nanhai", "sanguo_beiping", "sanguo_xiangyang", "sanguo_jiangxia", "sanguo_pingyuan", "sanguo_jinyang", "sanguo_xiliang", "sanguo_wudu", "sanguo_huashan", "sanguo_chengdu", "sanguo_bailangshan", "sanguo_hanzhong", "sanguo_qishan", "sanguo_yunnan" };
   static String[] connip = { "192.168.166.49:3306", "192.168.166.50:3306", "192.168.166.50:3306", "192.168.166.51:3306", "192.168.166.52:3306", "192.168.166.52:3306", "192.168.166.53:3306", "192.168.166.54:3306", "192.168.166.54:3306", "192.168.166.51:3306", "192.168.166.53:3306", "192.168.166.55:3306", "192.168.166.56:3306", "192.168.166.56:3306", "192.168.166.34:3306", "192.168.166.55:3306", "192.168.166.57:3306", "192.168.166.57:3306", "192.168.166.58:3306", "192.168.166.58:3306", "192.168.166.59:3306", "192.168.166.59:3306", "192.168.166.60:3306", "192.168.166.60:3306", "192.168.166.33:3306", "192.168.166.37:3306", "192.168.166.37:3306", "192.168.166.38:3306", "192.168.166.38:3306", "192.168.166.39:3306", "192.168.166.39:3306", "192.168.166.41:3306", "192.168.166.41:3306", "192.168.166.42:3306", "192.168.166.42:3306", "192.168.166.43:3306", "192.168.166.43:3306", "192.168.166.40:3306", "192.168.166.40:3306", "192.168.166.44:3306", "192.168.166.44:3306", "192.168.166.45:3306", "192.168.166.46:3306", "192.168.166.80:3306", "192.168.166.83:3306", "192.168.166.47:3306", "192.168.166.35:3306", "192.168.166.79:3306", "192.168.166.76:3306" };
   static String[] urlip = { "60.12.234.215:28102", "60.12.234.215:28103", "60.12.234.215:28103", "60.12.234.215:28104", "60.12.234.215:28105", "60.12.234.215:28105", "60.12.234.215:28106", "60.12.234.215:28107", "60.12.234.215:28107", "60.12.234.215:28104", "60.12.234.215:28106", "60.12.234.215:28109", "60.12.234.215:28110", "60.12.234.215:28110", "60.12.234.215:28116", "60.12.234.215:28109", "60.12.234.215:28111", "60.12.234.215:28111", "60.12.234.215:28112", "60.12.234.215:28112", "60.12.234.215:28113", "60.12.234.215:28113", "60.12.234.215:28114", "60.12.234.215:28114", "60.12.234.215:28115", "60.12.234.215:28119", "60.12.234.215:28119", "60.12.234.215:28120", "60.12.234.215:28120", "60.12.234.215:28121", "60.12.234.215:28121", "60.12.234.215:28123", "60.12.234.215:28123", "60.12.234.215:28124", "60.12.234.215:28124", "60.12.234.215:28125", "60.12.234.215:28125", "60.12.234.215:28122", "60.12.234.215:28122", "60.12.234.215:28126", "60.12.234.215:28126", "60.12.234.215:28127", "60.12.234.215:28128", "60.12.234.215:28089", "60.12.234.215:28088", "60.12.234.215:28108", "60.12.234.215:28117", "60.12.234.215:28087", "60.12.234.215:28086" };
   static String[] areaname = { "1MTK赤壁", "2MTK虎牢关", "3MTK官渡", "5MTK剑阁", "6MTK长坂坡", "7MTK定军山", "8MTK陈仓", "9MTK函谷关", "10MTK华容道", "11MTK夷陵", "12MTK博望坡", "15MTK五丈原", "16MTK彭城", "17MTK隆中", "18MTK阳平关", "19MTK绵竹关", "20MTK合肥", "21MTK巨鹿", "23武关", "25白马", "26九里山", "27逍遥津", "29泰山", "30潼关", "31街亭", "51洛阳", "52长安", "53许昌", "55建业", "56建安", "57柴桑", "60新野", "61长沙", "62江陵", "63桂阳", "65南海", "66北平", "58襄阳", "59江夏", "67平原", "68晋阳", "69西凉", "70武都", "33华山", "71成都", "32白狼山", "72汉中", "35祁山", "73云南" };
 
   public static ArrayList<YXHD_infobean> getyxhdlist(int skyid)
   {
     ArrayList list = null;
     String key = "getyxhdinfo|" + skyid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = getyxhdinfo(skyid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<YXHD_infobean> getyxhdinfo(int skyid) {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     list = new ArrayList();
     for (int i = 0; i < conndb.length; i++)
       try {
         Class.forName("org.gjt.mm.mysql.Driver");
         con = DriverManager.getConnection("jdbc:mysql://" + connip[i] + "/" + conndb[i] + "?user=hxsg&password=hxsg");
         ps = con.prepareStatement("select a.phone as phone ,a.creation_date as creation_date,  b.id as id,b.name,b.lvl,b.last_logon, b.hyd from user  as a ,xiyou_user_role as b  where  a.merchant_user=" + skyid + " and a.id=b.user_id");
 
         rs = ps.executeQuery();
         while (rs.next()) {
           YXHD_infobean bean = new YXHD_infobean();
           bean.setAreaname(areaname[i]);
           bean.setCreation_date(rs.getString("creation_date"));
           bean.setUserid(rs.getInt("id"));
           bean.setIndex(i);
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           bean.setLvl(rs.getInt("lvl"));
           bean.setLast_logon(rs.getString("last_logon"));
           bean.setHyd(rs.getInt("hyd"));
           list.add(bean);
         }
       } catch (Exception e) {
         e.printStackTrace();
         try
         {
           rs.close();
         } catch (Exception localException1) {
         }
         try {
           ps.close();
         } catch (Exception localException2) {
         }
         try {
           con.close();
         }
         catch (Exception localException3)
         {
         }
       }
       finally
       {
         try
         {
           rs.close();
         } catch (Exception localException4) {
         }
         try {
           ps.close();
         } catch (Exception localException5) {
         }
         try {
           con.close();
         }
         catch (Exception localException6)
         {
         }
       }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.logic.YXHD_Logic
 * JD-Core Version:    0.6.2
 */