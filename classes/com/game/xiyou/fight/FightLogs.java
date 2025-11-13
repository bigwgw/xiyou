 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BoutLogs;
 import com.game.xiyou.bean.FightBoutLogs;
 import com.game.xiyou.manager.Session;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class FightLogs
 {
   public static void addLogs(FightAtt att, FightAtt rec, ArrayList<int[]> changAtt, int act_type, int act_att, String act_att_name, String content, int type)
   {
     if ((content != null) && (content.length() > 0) && (att != null))
     {
       boolean newTemp = false;
       int otherdeshp = 0;
       int huti = 0;
       FightAtt rec_base = null;
       FightAtt rec_huti = null;
       if (content.indexOf("血") > 0) {
         int[] aa = new int[2];
         int[] temp = (int[])null;
         if ((changAtt != null) && (changAtt.size() > 0)) {
           for (int i = 0; i < changAtt.size(); i++) {
             temp = (int[])changAtt.get(i);
             FightAtt cfact = null;
             Hashtable corteges = null;
             if (rec != null)
               corteges = rec.getFightManager().getCorteges();
             else if (att != null) {
               corteges = att.getFightManager().getCorteges();
             }
             if (corteges != null) {
               for (Enumeration e = corteges.elements(); e.hasMoreElements(); ) {
                 FightAtt cortege = null;
                 cortege = (FightAtt)e.nextElement();
                 if (cortege.getIndexID() == temp[0]) {
                   cfact = cortege;
                 }
               }
             }
             if ((temp != null) && (cfact != null)) {
               if ((temp.length == 3) && (temp[1] < 0) && (temp[1] < -1)) {
                 if (cfact.getHuti() > 0.0F) {
                   aa = cfact.getHutides(-temp[1]);
                   temp[1] = (-aa[0]);
                   huti = -aa[1];
                   rec_huti = cfact;
                 } else if (cfact.getTransfer_hurt() > 0.0F) {
                   otherdeshp = SanGuoUtil.floatToint(-temp[1] * cfact.getTransfer_hurt());
                   rec_base = cfact;
                   temp[1] = (-(-temp[1] - otherdeshp));
                   newTemp = true;
                 }
               } else if ((temp.length == 4) && (temp[2] < 0) && (temp[2] < -1)) {
                 if (cfact.getHuti() > 0.0F) {
                   aa = cfact.getHutides(-temp[2]);
                   temp[2] = (-aa[0]);
                   huti = -aa[1];
                   rec_huti = cfact;
                 } else if (cfact.getTransfer_hurt() > 0.0F) {
                   otherdeshp = SanGuoUtil.floatToint(-temp[2] * cfact.getTransfer_hurt());
                   rec_base = cfact;
                   temp[2] = (-(-temp[2] - otherdeshp));
                   newTemp = true;
                 }
               }
             }
           }
         }
       }
 
       FightBoutLogs boutlog = null;
       BoutLogs log = new BoutLogs(content, type);
 
       float transfer = 0.0F;
       try {
         if (((act_type == 1) || (act_type == 2) || (act_type == 9) || (act_type == 10) || (act_type == 11) || (act_type == 12) || 
           (act_type == 13) || (act_type == 14) || (act_type == 20) || (act_type == 21) || (act_type == 100)) && 
           (att != null) && (rec != null)) {
           float hurt = FightLogic.getWoodAttack(att, rec);
           if (hurt > 0.0F)
             log.setWood(1);
           else if (hurt < 0.0F) {
             log.setWood(2);
           }
 
           if (rec.getHuti() > 0.0F) {
             log.setTalent(2);
             log.setTalent_name("护体");
           }
           if (rec.getTransfer_hurt() > 0.0F) {
             log.setTalent(2);
             log.setTalent_name("伤害转移");
             transfer = rec.getTransfer_hurt();
           }
           if (att.getDisabled_ap() > 0.0F) {
             log.setTalent(2);
             log.setTalent_name("残废");
           }
           if (att.getIgnore_df() > 0.0F) {
             log.setTalent(1);
             log.setTalent_name("偷袭");
           }
           if ((att.getUp_attack() > 0.0F) && (act_type == 1)) {
             log.setTalent(1);
             log.setTalent_name("攻击强化");
           }
 
           if ((att.getUp_skill8() > 0.0F) && (act_type == 2) && (act_att == 8)) {
             log.setTalent(1);
             log.setTalent_name("火行");
           }
           if ((att.getUp_skill3() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("风行");
           }
           if ((att.getAttack_fengyin() > 0.0F) && (act_type == 1) && (rec.getSmcgLockBout() > 0)) {
             log.setTalent(1);
             log.setTalent_name("封印");
           }
           if ((att.getXuanyun() > 0.0F) && (act_type == 1) && (rec.isStop_one_bout_xuanyun())) {
             log.setTalent(1);
             log.setTalent_name("眩晕");
           }
           if ((att.getXuanmu() > 0.0F) && ((act_type == 2) || (act_type == 20)) && (rec.isStop_one_bout_xuanmu())) {
             log.setTalent(1);
             log.setTalent_name("眩目");
           }
           if ((att.getJinfa() > 0.0F) && (act_type == 1) && (rec.isNo_caster())) {
             log.setTalent(1);
             log.setTalent_name("禁法");
           }
           if ((att.getFanzhen() > 0.0F) && (act_type == 14)) {
             log.setTalent(1);
             log.setTalent_name("反震");
           }
           if ((att.getFashubaoji() > 0.0F) && (act_type == 2) && (att.isCaster_baoji())) {
             log.setTalent(1);
             log.setTalent_name("法暴");
             att.setCaster_baoji(false);
           }
           if ((att.getBleed() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11))) {
             log.setTalent(1);
             log.setTalent_name("流血");
           }
           if ((att.getUp_skill14() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("蝎毒");
           }
           if ((att.getXiankong() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("仙控");
           }
           if (((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11)) && 
             (att.isCaster_heji())) {
             log.setTalent(1);
             log.setTalent_name("合击");
             att.setCaster_heji(false);
           }
           if ((att.getShuangji() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11)) && 
             (att.isCaster_shuangji())) {
             log.setTalent(1);
             log.setTalent_name("双击");
             att.setCaster_shuangji(false);
           }
           if (((att.getUp_skill10() > 0.0F) || (att.getUp_skill9() > 0.0F)) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("玄击");
           }
           if ((att.getAttack_hunluan() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11)) && 
             (rec.getLuanedBoutCount() > 0) && (att.isCaster_attack_hunluan())) {
             log.setTalent(1);
             log.setTalent_name("混乱");
             att.setCaster_attack_hunluan(false);
           }
           if ((att.getMoshang() > 0.0F) && (act_type == 2)) {
             log.setTalent(1);
             log.setTalent_name("魔伤");
           }
           if ((att.getXianshang() > 0.0F) && (act_type == 2)) {
             log.setTalent(1);
             log.setTalent_name("仙伤");
           }
           if ((att.getLijie() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11))) {
             log.setTalent(1);
             log.setTalent_name("力竭");
           }
           if ((att.getXuanshang() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11))) {
             log.setTalent(1);
             log.setTalent_name("玄伤");
           }
           if ((att.getWu_du() > 0.0F) && ((act_type == 1) || (act_type == 21) || (act_type == 12) || (act_type == 11))) {
             log.setTalent(1);
             log.setTalent_name("五毒");
           }
           if ((att.getDu_feng() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("毒封");
           }
           if ((att.getUp_skill13() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("爆雷");
           }
           if ((att.getUp_skill1() > 0.0F) && (act_type == 2) && (act_att == 3)) {
             log.setTalent(1);
             log.setTalent_name("舍生");
           }
         }
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
 
       if (att != null) {
         log.setAttId(att.getRoleid());
         log.setAttName(att.getName());
         log.setAttObjectType(att.getObjectType());
         if (att.getObjectType() == 2) {
           log.setAttMasterId(att.getMasterId());
           log.setAttMasterName(att.getMasterName());
         }
       }
       if (rec != null) {
         log.setRecId(rec.getRoleid());
         log.setRecName(rec.getName());
         log.setRecObjectType(rec.getObjectType());
         if (rec.getObjectType() == 2) {
           log.setRecMasterId(rec.getMasterId());
           log.setRecMasterName(rec.getMasterName());
         }
 
       }
 
       if (att != null)
       {
         log.setAttIndexID(att.getIndexID());
         if (act_type == 7) {
           log.setAttobjectside(att.getObjectSide());
         }
       }
       else
       {
         log.setAttIndexID(0);
       }
 
       if (rec != null)
       {
         log.setRecIndexID(rec.getIndexID());
         if (act_type == 7) {
           log.setAttobjectside(att.getObjectSide());
         }
       }
       else
       {
         log.setRecIndexID(0);
       }
 
       log.setRoleAttChang(changAtt);
       log.setAct_type(act_type);
       log.setAct_att(act_att);
       log.setAct_att_name(act_att_name);
 
       Hashtable players = att.getFightManager().getPlayers();
       for (Enumeration e = players.elements(); e.hasMoreElements(); ) {
         Session session = null;
         FightAtt player = null;
 
         player = (FightAtt)e.nextElement();
 
         if ((player != null) && ((session = Session.getSessionBySid(player.getSid())) != null))
         {
           if (session.getAttribute("fightlogs") != null)
           {
             boutlog = (FightBoutLogs)session.getAttribute("fightlogs");
           } else {
             boutlog = new FightBoutLogs(att.getFightManager().getBout());
 
             session.setAttribute("fightlogs", boutlog);
           }
 
           boutlog.appContent(log);
         }
 
       }
 
       if (newTemp) {
         FightAtt fatt = rec_base.getOther();
         if (fatt != null) {
           ArrayList tempA = new ArrayList();
           int[] temp = { fatt.getIndexID(), -otherdeshp };
           tempA.add(temp);
           addLogs(rec_base, fatt, tempA, 100, 0, "伤害转移", "attobject转移伤害recobject" + otherdeshp, 1);
           rec_base.setOther(null);
           if (!fatt.isAlive()) {
             addLogs(rec_base, fatt, null, 30, rec.getIndexID(), "", "recobject被打败", 1);
           }
         }
       }
       if (huti != 0) {
         ArrayList tempA = new ArrayList();
         int[] temp = { rec_huti.getIndexID(), 0, huti };
         tempA.add(temp);
         addLogs(rec, rec, tempA, 100, 0, "护体", "attobject护体recobject" + -huti, 1);
       }
     }
   }
 
   public static String getFightLogs(String sid, FightBoutLogs logs) {
     StringBuffer sb = new StringBuffer();
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       ArrayList list = logs.getContent();
 
       for (BoutLogs bout : list) {
         String temp = null;
         if (bout.getType() == 1) {
           temp = bout.getContent();
           if ((bout.getAttObjectType() == 1) && (bout.getAttId() == ses.getRoleid()))
             temp = temp.replaceAll("attobject", "您");
           else if (bout.getAttObjectType() == 2) {
             if (bout.getAttMasterId() == ses.getRoleid())
               temp = temp.replaceAll("attobject", "您(仙宠)" + bout.getAttName());
             else
               temp = temp.replaceAll("attobject", bout.getAttMasterName() + "(仙宠)" + bout.getAttName());
           }
           else {
             temp = temp.replaceAll("attobject", bout.getAttName());
           }
           if ((bout.getRecObjectType() == 1) && (bout.getRecId() == ses.getRoleid()))
             temp = temp.replaceAll("recobject", "您");
           else if (bout.getRecObjectType() == 2) {
             if (bout.getRecMasterId() == ses.getRoleid())
               temp = temp.replaceAll("recobject", "您(仙宠)" + bout.getRecName());
             else
               temp = temp.replaceAll("recobject", bout.getRecMasterName() + "(仙宠)" + bout.getRecName());
           }
           else
             temp = temp.replaceAll("recobject", bout.getRecName());
         }
         else if (bout.getAttId() == ses.getRoleid()) {
           temp = bout.getContent();
           temp = temp.replaceAll("attobject", "您");
         }
         if (temp != null) {
           sb.append(temp + "<br/>");
         }
       }
     }
     return SanGuoUtil.formatUrl(sb.toString(), sid);
   }
 
   public static String getFightLogs1(int roleid, FightBoutLogs logs) {
     StringBuffer sb = new StringBuffer();
     ArrayList list = logs.getContent();
 
     for (BoutLogs bout : list) {
       String temp = null;
       if (bout.getType() == 1) {
         temp = bout.getContent();
         if ((bout.getAttObjectType() == 1) && (bout.getAttId() == roleid))
           temp = temp.replaceAll("attobject", "我");
         else if (bout.getAttObjectType() == 2) {
           if (bout.getAttMasterId() == roleid)
             temp = temp.replaceAll("attobject", "我" + bout.getAttName());
           else
             temp = temp.replaceAll("attobject", "敌" + bout.getAttName());
         }
         else {
           temp = temp.replaceAll("attobject", bout.getAttName());
         }
         if ((bout.getRecObjectType() == 1) && (bout.getRecId() == roleid))
           temp = temp.replaceAll("recobject", "我");
         else if (bout.getRecObjectType() == 2) {
           if (bout.getRecMasterId() == roleid)
             temp = temp.replaceAll("recobject", "我" + bout.getRecName());
           else
             temp = temp.replaceAll("recobject", "敌" + bout.getRecName());
         }
         else
           temp = temp.replaceAll("recobject", bout.getRecName());
       }
       else if (bout.getAttId() == roleid) {
         temp = bout.getContent();
         temp = temp.replaceAll("attobject", "我");
       }
       if (temp != null) {
         sb.append(temp + "<br/>");
       }
     }
     return sb.toString();
   }
 
   public static void remove(Hashtable players, String key)
   {
     Session session = null;
     for (Enumeration e = players.elements(); e.hasMoreElements(); ) {
       FightAtt player = (FightAtt)e.nextElement();
       if ((player != null) && ((session = Session.getSessionBySid(player.getSid())) != null))
       {
         session.removeAttribute("fightlogs");
       }
     }
   }

public static void addLogs(FightAtt cortege, Object rec, Object changAtt, int act_type, int exp, String act_att_name,
		int qizi, int type) {
	// TODO Auto-generated method stub
	
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FightLogs
 * JD-Core Version:    0.6.2
 */