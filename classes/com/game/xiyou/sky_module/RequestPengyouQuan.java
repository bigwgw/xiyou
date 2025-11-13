 package com.game.xiyou.sky_module;
 
 import com.game.android.servlet.PengyouServlet;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CityBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HeadBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PYQMsg;
 import com.game.xiyou.bean.PYQ_ChatRecord;
 import com.game.xiyou.bean.PYQ_GamePlayerInfo;
 import com.game.xiyou.bean.PYQ_MyGameQuan;
 import com.game.xiyou.bean.PYQ_OtherUserBean;
 import com.game.xiyou.bean.ProvinceBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PengyouLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.List;
 
 public class RequestPengyouQuan
 {
   private static Hashtable<Integer, ArrayList<PYQ_OtherUserBean>> nearPlayerList = new Hashtable();
 
   public static void showPengYouButton(GLN_Page_Pack gpPack, GLN_Page_Item_Bean gpibean, int type)
   {
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("聊聊天");
     if (type != 1) {
       gpibean.setType(57);
       gpibean.setAct_id(1740);
       gpibean.setP1(1);
     } else {
       gpPack.setTitle("聊聊天");
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我的好友");
     if (type != 2) {
       gpibean.setType(57);
       gpibean.setAct_id(1740);
       gpibean.setP1(2);
     } else {
       gpPack.setTitle("我的好友");
     }
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("附近玩家");
     if (type != 3) {
       gpibean.setType(57);
       gpibean.setAct_id(1740);
       gpibean.setP1(3);
       gpibean.setP4(3);
       gpibean.setP5(1);
     } else {
       gpPack.setTitle("附近玩家");
     }
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
   }
 
   public static void showMyFriendPage(GLN_Page_Pack gpPack, GLN_Page_Item_Bean gpibean, SanguoRequest req, Session ses)
   {
     int type = req.getP1();
     if (type == 2) {
       int state = req.getP2();
       if ((state < 0) || (state > 3)) {
         state = 0;
       }
       gpibean = new GLN_Page_Item_Bean();
       if (state == 0) {
         gpibean.setType(10);
       } else {
         gpibean.setType(63);
         gpibean.setAct_id(1740);
         gpibean.setP1(2);
         gpibean.setP2(0);
       }
       gpibean.setContent("我的好友");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (state == 1) {
         gpibean.setType(10);
       } else {
         gpibean.setType(63);
         gpibean.setAct_id(1740);
         gpibean.setP1(2);
         gpibean.setP2(1);
       }
       gpibean.setContent("好友申请");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (state == 2) {
         gpibean.setType(10);
       } else {
         gpibean.setType(63);
         gpibean.setAct_id(1740);
         gpibean.setP1(2);
         gpibean.setP2(2);
       }
       gpibean.setContent("黑名单");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       Long id = User.getPyId(ses.getRoleid());
       if ((id != null) && (id.longValue() > 0L));
       switch (state) {
       case 1:
         List applyList = PengyouLogic.getGameApplyFriendList(id.longValue());
         if (applyList.size() > 0)
         {
           for (int i = 0; i < applyList.size(); i++) {
             PYQMsg player = (PYQMsg)applyList.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setAct_id(1745);
             if (player.getFromId() == id.longValue()) {
               gpibean.setContent(player.getToName());
               gpibean.setP1((int)player.getToId());
             } else {
               gpibean.setContent(player.getFromName());
               gpibean.setP1((int)player.getFromId());
             }
             gpibean.setP2(2);
             gpibean.setP3(state);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setAct_id(1756);
             if (player.getFromId() == id.longValue()) {
               gpibean.setP1((int)player.getToId());
               gpibean.setP2(7);
               gpibean.setContent("撤销");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setAct_id(1756);
               gpibean.setP1((int)player.getToId());
               gpibean.setP2(8);
               gpibean.setContent("重发");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else {
               gpibean.setP1((int)player.getFromId());
               gpibean.setP2(3);
               gpibean.setContent("同意");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
 
             if (player.getFromId() != id.longValue())
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setAct_id(1756);
               gpibean.setContent("拒绝");
               gpibean.setP1((int)player.getFromId());
               gpibean.setP2(4);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("暂无好友申请请求");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         break;
       case 2:
         List List = PengyouLogic.getYXQBlackList(id.longValue());
         if (List.size() > 0) {
           for (int i = 0; i < List.size(); i++) {
             String[] ss = (String[])List.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setAct_id(1745);
             gpibean.setContent(ss[1]);
             gpibean.setP1(Integer.parseInt(ss[0]));
             gpibean.setP2(2);
             gpibean.setP3(state);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" ");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setAct_id(1756);
             if (Integer.parseInt(ss[2]) == 1)
               gpibean.setContent("恢复");
             else {
               gpibean.setContent("解黑");
             }
             gpibean.setP1(Integer.parseInt(ss[0]));
             gpibean.setP2(6);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("暂无黑名单记录");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         break;
       default:
         List list = PengyouLogic.getGameFriendList(id.longValue());
         if ((list != null) && (list.size() > 0)) {
           gpPack.setTitle("我的好友");
           int N = 0;
           if (list.size() % 20 > 0) {
             N = list.size() / 20;
             N++;
           } else {
             N = list.size() / 20;
           }
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           int pAGE_COUNT = 20;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
             PYQ_OtherUserBean player = (PYQ_OtherUserBean)list.get(i);
 
             if (id.longValue() != player.getId())
             {
               gpibean = new GLN_Page_Item_Bean();
 
               gpibean.setType(76);
 
               gpibean.setContent(player.getUserName());
               gpibean.setAct_id(1745);
               gpibean.setP1((int)player.getId());
               gpibean.setP2(2);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               String lvl = player.getRoleLvl() + "级";
 
               int roleType = player.getRoleType();
               int tLvl = User.getTransformTimes(roleType);
 
               if (tLvl > 0) {
                 lvl = lvl + "转";
               }
               switch (roleType) {
               case 1:
                 lvl = lvl + "金刚";
                 break;
               case 2:
                 lvl = lvl + "神仙";
                 break;
               default:
                 lvl = lvl + "妖魔";
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(player.getSexName() + lvl);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("     ");
               gpibean.setIs_NewLine(2);
               gpPack.list.add(gpibean);
 
               if (player.getId() != id.longValue()) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("聊天");
                 gpibean.setAct_id(1746);
                 gpibean.setP1((int)player.getId());
                 gpibean.setP2(1740);
                 gpibean.setP3(2);
                 gpibean.setP4(0);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
             }
 
           }
 
           if (N > 1)
           {
             if (pageid != 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("上一页");
               gpibean.setAct_id(1740);
               gpibean.setP1(2);
               gpibean.setP5(pageid - 1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent("下一页");
             gpibean.setAct_id(1740);
             gpibean.setP1(2);
             gpibean.setP5(pageid + 1);
             if (pageid == 0)
               gpibean.setIs_NewLine(1);
             else {
               gpibean.setIs_NewLine(0);
             }
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(pageid + 1 + "/" + N);
             gpibean.setAct_id(1160);
             gpibean.setP1(1753);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有好友哦，赶快去结识新伙伴吧！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent(" 搜索");
         gpibean.setAct_id(1753);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("个人资料");
         gpibean.setAct_id(1751);
         gpibean.setP1(0);
         gpibean.setP4(type);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean); break;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请重新登陆 ");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
   }
 
   public static int send_pengyou_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1740);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风游戏圈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (User.getLvl(ses.getRoleid()) < 35) {
       RequestProcess.sendMsgBox(rps, "拥有35级以上角色,才能创建汉风游戏圈账号.在游戏圈中，您可以和汉风旗下所有游戏中的玩家交流");
       return 1;
     }
     PYQ_GamePlayerInfo pyBean = null;
     Long pyId = User.getPyId(ses.getRoleid());
 
     if (pyId == null) {
       pyBean = PengyouServlet.rememberUserLoginInn(ses);
       pyId = User.getPyId(ses.getRoleid());
     }
     else
     {
       pyBean = User.getPyUserInfo(ses.getRoleid());
     }
 
     if ((pyBean != null) && (pyId.longValue() > 0L))
     {
       if (req.getP1() == 0) {
         if ((pyBean.getRolePfId() == SanGuoUtil.getMerId()) && (pyBean.getRoleAreaId() == SanGuoUtil.SUBAREA_ID) && (pyBean.getGameId() == req.getSkyId()) && (pyBean.getRoleId() == ses.getRoleid())) {
           ArrayList cortegeList = CortegeLogic.getPlayerFightCortege(ses.getRoleid());
           if (cortegeList.size() > 0) {
             for (int i = 0; i < 3; i++) {
               CortegeBean bean = null;
               if (i < cortegeList.size()) {
                 bean = (CortegeBean)cortegeList.get(i);
               }
 
               if (bean == null) {
                 bean = new CortegeBean();
                 bean.setId(0);
                 bean.setName("");
                 bean.setPic("");
               }
               PengyouServlet.updatePlayerCortege(bean, pyId.longValue(), i + 1);
             }
           }
         }
         List msgList = PengyouLogic.receivePYQMsg(pyBean.getId());
         List friendList = PengyouLogic.getGameFriendList(pyBean.getId());
         if ((msgList.size() <= 0) && (friendList.size() < 5)) {
           req.setP1(3);
           req.setP4(3);
         }
       }
 
       int type = req.getP1();
       if ((type <= 0) || (type > 4)) {
         type = 1;
       }
       showPengYouButton(gpPack, gpibean, type);
       String lvl;
       switch (type) {
       case 2:
         showMyFriendPage(gpPack, gpibean, req, ses);
         break;
       case 3:
         if (req.getP4() == 3) {
           if (pyBean.getSex() == 1)
             req.setP4(0);
           else {
             req.setP4(1);
           }
         }
         int sexType = req.getP4();
         req.setP4(0);
 
         gpibean = new GLN_Page_Item_Bean();
         if (sexType == 2) {
           gpibean.setType(10);
         } else {
           gpibean.setType(63);
           gpibean.setAct_id(1740);
           gpibean.setP1(3);
           gpibean.setP4(2);
           gpibean.setP5(1);
         }
         gpibean.setContent("全部");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         if (sexType == 1) {
           gpibean.setType(10);
         } else {
           gpibean.setType(63);
           gpibean.setAct_id(1740);
           gpibean.setP1(3);
           gpibean.setP4(1);
           gpibean.setP5(1);
         }
         gpibean.setContent("男");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         if (sexType == 0) {
           gpibean.setType(10);
         } else {
           gpibean.setType(63);
           gpibean.setAct_id(1740);
           gpibean.setP1(3);
           gpibean.setP4(0);
           gpibean.setP5(1);
         }
         gpibean.setContent("女");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(63);
         gpibean.setAct_id(1740);
         gpibean.setP1(3);
         gpibean.setP4(sexType);
         gpibean.setP5(1);
         gpibean.setContent("刷新");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (req.getP5() == 1) {
           nearPlayerList.remove(Integer.valueOf(ses.getRoleid()));
         }
 
         ArrayList playerlist = null;
         if (nearPlayerList.containsKey(Integer.valueOf(ses.getRoleid()))) {
           playerlist = (ArrayList)nearPlayerList.get(Integer.valueOf(ses.getRoleid()));
         } else {
           playerlist = PengyouServlet.getPengyouNearList(pyBean.getProvince(), pyBean.getCity(), sexType, pyId.longValue());
           nearPlayerList.put(Integer.valueOf(ses.getRoleid()), playerlist);
         }
 
         if ((playerlist != null) && (playerlist.size() > 0)) {
           for (int i = 0; i < playerlist.size(); i++) {
             PYQ_OtherUserBean bean = (PYQ_OtherUserBean)playerlist.get(i);
             if (pyId.longValue() != bean.getId())
             {
               lvl = bean.getRoleLvl() + "级";
               String name = bean.getUserName();
 
               int roleType = bean.getRoleType();
               int tLvl = User.getTransformTimes(roleType);
 
               if (tLvl > 0) {
                 lvl = lvl + "转";
               }
               switch (roleType) {
               case 1:
                 lvl = lvl + "金刚";
                 break;
               case 2:
                 lvl = lvl + "神仙";
                 break;
               default:
                 lvl = lvl + "妖魔";
               }
 
               if (name.length() < 5) {
                 for (int j = 0; j < 5 - bean.getUserName().length(); j++) {
                   name = name + "　";
                 }
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(name);
               gpibean.setP1((int)bean.getId());
               gpibean.setP2(3);
               gpibean.setP3(sexType);
               gpibean.setAct_id(1745);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(" " + bean.getSexName() + " " + lvl);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(PengyouLogic.getProviceName(bean.getProvince()) + " " + PengyouLogic.getCityName(bean.getProvince(), bean.getCity()));
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(" ");
               gpibean.setIs_NewLine(2);
               gpPack.list.add(gpibean);
             }
 
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("不好意思，没有搜索到附近的玩家");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("刷新");
         gpibean.setAct_id(1740);
         gpibean.setP1(3);
         gpibean.setP4(sexType);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         break;
       case 4:
         if (SanGuoUtil.GAME_YOUXIQUAN) {
           List list = PengyouLogic.getMyGameYouXiQuanList(pyId);
           if (list.size() > 0) {
             for (PYQ_MyGameQuan bean : list)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("进入");
               gpibean.setAct_id(1759);
               gpibean.setP1((int)bean.getId());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您还没有加入任何游戏圈哦");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("查询");
             gpibean.setAct_id(1757);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("  ");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("创建");
             gpibean.setAct_id(1758);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("该功能暂未开放！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         break;
       default:
         ArrayList msgs = PengyouServlet.receivePYQMsg(pyBean.getId());
 
         if ((msgs != null) && (msgs.size() > 0)) {
           for (int i = msgs.size() - 1; i >= 0; i--) {
             PYQMsg msg = (PYQMsg)msgs.get(i);
 
             if (msg.isIs_new()) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("(新)");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             String msgType = "";
             if (msg.getType() > 0) {
               switch (msg.getType()) {
               case 3:
                 msgType = "(陌)";
                 break;
               default:
                 msgType = "";
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(msg.getCreationDate() + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               if (msg.getType() == 4) {
                 int id = 0;
                 String name = "";
 
                 if (msg.getStatus() == 0) {
                   id = (int)msg.getFromId();
                   name = msg.getFromName();
                   msg.setContent("申请添加您为好友");
                 } else if (msg.getStatus() == 1) {
                   id = (int)msg.getToId();
                   name = msg.getToName();
                   msg.setContent("同意添加您为好友");
                 } else if (msg.getStatus() == 2) {
                   id = (int)msg.getToId();
                   name = msg.getToName();
                   msg.setContent("拒绝添加您为好友");
                 }
                 if (id > 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(name);
                   gpibean.setAct_id(1746);
                   gpibean.setP1(id);
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
 
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent(msgType + ":" + msg.getContent());
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
 
                   if ((msg.getStatus() == 0) && (PengyouLogic.isMyFriend(pyBean.getId(), msg.getFromId()) == 3)) {
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(62);
                     gpibean.setAct_id(1756);
                     gpibean.setContent("同意");
                     gpibean.setP1((int)msg.getFromId());
                     gpibean.setP2(3);
                     gpibean.setIs_NewLine(0);
                     gpPack.list.add(gpibean);
                   }
                 }
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(msg.getFromName());
                 gpibean.setAct_id(1746);
                 gpibean.setP1((int)msg.getFromId());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 int colour_type = 10;
 
                 if (msg.isIs_new()) {
                   colour_type = 15;
                 }
 
                 String content = msg.getContent();
                 if (content.length() > 15) {
                   content = content.substring(0, 15) + "..";
                 }
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(colour_type);
                 gpibean.setContent(msgType + ":" + content);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("欢迎来到汉风朋友圈,祝您在这里玩的开心!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("欢迎来到汉风朋友圈,祝您在这里玩的开心!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(" ");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("刷新");
         gpibean.setAct_id(1740);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if ((type != 4) && (type != 2)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("个人资料");
         gpibean.setAct_id(1751);
         gpibean.setP1(0);
         gpibean.setP4(type);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     } else {
       return send_pengyou_logon_info(req, rps, ses);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pengyou_logon_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int act = req.getP1();
     int proviceid = req.getP2();
     int cityid = req.getP3();
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
 
     gpPack.setPage_id(1741);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("朋友圈注册");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(1160);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String userName = "";
     int sex = 0;
     String userImg = "";
 
     if (act == 11)
       ses.setAttribute("PYQ_userSex", "1");
     else if (act == 12)
       ses.setAttribute("PYQ_userSex", "2");
     else if (act == 13) {
       sex = 3;
     }
 
     PYQ_GamePlayerInfo logonbean = (PYQ_GamePlayerInfo)ses.getAttribute("PYQ_logonInfo");
     int[] ipAdress = (int[])null;
     if (logonbean != null) {
       userName = logonbean.getUserName();
 
       if (proviceid > 0) {
         logonbean.setProvince(proviceid);
         ses.setAttribute("PYQ_logonInfo", logonbean);
       }
       if (cityid > 0) {
         logonbean.setCity(cityid);
         ses.setAttribute("PYQ_logonInfo", logonbean);
       }
       if (proviceid == 0) {
         proviceid = logonbean.getProvince();
       }
       if (cityid == 0) {
         cityid = logonbean.getCity();
       }
 
     }
     else
     {
       String ip = ses.getIp();
       if ((ip != null) && (ip.length() > 6)) {
         ipAdress = PengyouServlet.getIpAdress(ip);
         if (ipAdress != null) {
           proviceid = ipAdress[0];
           cityid = ipAdress[1];
         }
       }
     }
 
     String userIcon = (String)ses.getAttribute("PYQ_userIcon");
 
     if (userIcon != null) {
       userImg = userIcon;
     }
 
     String sexStr = (String)ses.getAttribute("PYQ_userSex");
     if ((sexStr != null) && (sex != 3)) {
       sex = Integer.valueOf(sexStr).intValue();
     }
     UserRole role = User.getUserRole(ses.getSid());
     if (role != null) {
       if (userName.equals("")) {
         userName = role.getName();
       }
       if (sex == 0) {
         if (role.isBoy())
           sex = 1;
         else {
           sex = 2;
         }
       }
       if (userImg.equals("")) {
         userImg = role.getHeader() + 100000;
       }
     }
 
     if (userImg.indexOf("/") > -1)
     {
       userImg = userImg.replaceAll("/", "_");
     }
     userImg = userImg.replaceAll(".jpg", ".sgp");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(80);
     gpibean.setContent(userImg);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("更改头像");
     gpibean.setAct_id(1748);
     gpibean.setP1(sex);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
 
     gpibean.setContent(userName);
     gpibean.setP1(6);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("性别:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     switch (sex) {
     case 1:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("男");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更改");
       gpibean.setAct_id(1741);
       gpibean.setP1(13);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       break;
     case 2:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("女");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更改");
       gpibean.setAct_id(1741);
       gpibean.setP1(13);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       break;
     default:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("男");
       gpibean.setAct_id(1741);
       gpibean.setP1(11);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("女");
       gpibean.setAct_id(1741);
       gpibean.setP1(12);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (proviceid > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("所在地:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(PengyouLogic.getProviceName(proviceid) + "  " + PengyouLogic.getCityName(proviceid, cityid));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("所在地更改");
       gpibean.setAct_id(1752);
       gpibean.setP1(1);
       gpibean.setP5(1741);
       gpibean.setP4(30);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("所在地每个月只能更改一次!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确认注册");
       gpibean.setAct_id(1752);
       gpibean.setP1(2);
       gpibean.setP2(proviceid);
       gpibean.setP3(cityid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("所在地：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(1752);
       gpibean.setP1(1);
       gpibean.setP4(30);
       gpibean.setP5(1741);
       gpibean.setP4(30);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_pengyou_fill_in_data(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int state = req.getP1();
     int proviceid = req.getP2();
     int cityid = req.getP3();
     int type = req.getP4();
 
     int act = req.getP5();
 
     gpPack.setPage_id(1751);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("朋友圈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     if (state == 1) {
       gpPack.setRtn_act_id(1751);
 
       gpPack.setRtn_p1(0);
     } else {
       gpPack.setRtn_act_id(1740);
 
       gpPack.setRtn_p1(type);
     }
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String userName = "";
     int sex = 0;
     String userImg = "";
 
     if (act == 11)
       ses.setAttribute("PYQ_userSex", "1");
     else if (act == 12)
       ses.setAttribute("PYQ_userSex", "0");
     else if (act == 13) {
       sex = 3;
     }
 
     PYQ_GamePlayerInfo pyBean = null;
     Long pyId = User.getPyId(ses.getRoleid());
     if (pyId == null) {
       pyBean = PengyouServlet.rememberUserLoginInn(ses);
       pyId = User.getPyId(ses.getRoleid());
     } else {
       pyBean = User.getPyUserInfo(ses.getRoleid());
     }
 
     String userIcon = (String)ses.getAttribute("PYQ_userIcon");
     if ((userIcon != null) && (state == 1)) {
       userImg = userIcon;
     } else {
       ses.removeAttribute("PYQ_userIcon");
       userImg = pyBean.getIcon();
     }
 
     if (act != 13) {
       String sexStr = (String)ses.getAttribute("PYQ_userSex");
       if ((sexStr != null) && (state == 1)) {
         sex = Integer.valueOf(sexStr).intValue();
       } else {
         ses.removeAttribute("PYQ_userSex");
         sex = pyBean.getSex();
       }
     }
 
     if (pyBean != null) {
       userName = pyBean.getUserName();
       if (userName.equals("")) {
         userName = pyBean.getUserName();
       }
       if (userImg.equals("")) {
         userImg = pyBean.getIcon();
       }
       if (userImg.indexOf("/") > -1)
       {
         userImg = userImg.replaceAll("/", "_");
       }
       userImg = userImg.replaceAll(".jpg", ".sgp");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(userImg);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (state == 1) {
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1748);
         gpibean.setP1(sex);
         gpibean.setP4(1751);
       } else {
         gpibean.setType(10);
         gpibean.setContent(" ");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("昵称:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (state == 1) {
         gpibean.setType(30);
 
         gpibean.setP1(6);
         gpibean.setContent(userName);
       } else {
         gpibean.setType(10);
         gpibean.setContent(userName);
       }
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("性别:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       switch (sex) {
       case 1:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("男");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (state == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更改");
           gpibean.setAct_id(1751);
           gpibean.setP1(1);
           gpibean.setP5(13);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         break;
       case 0:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("女");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (state == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更改");
           gpibean.setAct_id(1751);
           gpibean.setP1(1);
           gpibean.setP5(13);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         break;
       default:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("男");
         gpibean.setAct_id(1751);
         gpibean.setP1(1);
         gpibean.setP5(11);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("女");
         gpibean.setAct_id(1751);
         gpibean.setP1(1);
         gpibean.setP5(12);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (proviceid > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("所在地:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(PengyouLogic.getProviceName(proviceid) + "  " + PengyouLogic.getCityName(proviceid, cityid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("城市：");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(PengyouLogic.getProviceName(pyBean.getProvince()) + "  " + 
           PengyouLogic.getCityName(pyBean.getProvince(), pyBean.getCity()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (state == 1) {
           long time = System.currentTimeMillis() - pyBean.getUpdateAddressDate();
           if (time > 2592000000L) {
             proviceid = pyBean.getProvince();
             cityid = pyBean.getCity();
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更改所在地");
             gpibean.setP4(30);
             gpibean.setAct_id(1752);
             gpibean.setP1(1);
             gpibean.setP5(1751);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       if (state == 1) {
         gpibean.setContent("确认更改");
         gpibean.setAct_id(1752);
         gpibean.setP1(3);
         gpibean.setP2(proviceid);
         gpibean.setP3(cityid);
       } else {
         gpibean.setContent("编辑资料");
         gpibean.setAct_id(1751);
         gpibean.setP1(1);
         gpibean.setP2(proviceid);
         gpibean.setP3(cityid);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((pyBean.getRolePfId() != SanGuoUtil.getMerId()) || (pyBean.getGameId() != req.getSkyId()) || (pyBean.getRoleId() != ses.getRoleid()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改绑定角色");
 
         gpibean.setAct_id(1754);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       return -1;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_change_face0_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     int rtn = req.getP4();
     if (rtn <= 0) {
       rtn = 1741;
     }
 
     String pic = "";
     pic = id + 100000;
     if ((pic != null) && (!pic.equals(""))) {
       ses.removeAttribute("PYQ_userIcon");
       ses.setAttribute("PYQ_userIcon", pic);
     } else {
       RequestProcess.sendMsgBox(rps, "所选头像不存在");
     }
 
     if (rtn == 1751) {
       req.setP1(1);
       return send_pengyou_fill_in_data(req, rps, ses);
     }
     return send_pengyou_logon_info(req, rps, ses);
   }
 
   public static int send_save_fillIn_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
     int proviceid = req.getP2();
     int cityid = req.getP3();
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
 
     String userName = "";
     try
     {
       userName = req.getP_str1().trim();
     } catch (Exception e) {
       e.printStackTrace();
     }
     if ((type != 4) && ((userName == null) || (userName.length() == 0) || (userName.length() > 6) || (userName.indexOf(" ") == 1))) {
       RequestProcess.sendMsgBox(rps, "请输入6位以内正确的昵称");
       req.setP1(0);
       return 1;
     }
     if (type > 0) {
       if (type == 1)
       {
         int edit = req.getP4();
         req.setP4(0);
         if (edit == 30) {
           PYQ_GamePlayerInfo bean = new PYQ_GamePlayerInfo();
           bean.setUserName(userName);
           ses.setAttribute("PYQ_logonInfo", bean);
           return send_pengyou_provice_list(req, rps, ses);
         }
         RequestProcess.sendMsgBox(rps, "不好意思，所在地每个月只能修改一次！");
         req.setP1(1);
         return send_pengyou_fill_in_data(req, rps, ses);
       }
 
       if (type == 2) {
         UserRole role = null;
         String icon = (String)ses.getAttribute("PYQ_userIcon");
         if (icon == null) {
           role = User.getUserRole(ses.getSid());
           if (role != null) {
             icon = role.getHeader() + 100000;
           }
         }
 
         String sexStr = (String)ses.getAttribute("PYQ_userSex");
         int sex = 0;
         if (sexStr == null) {
           if (role == null) {
             role = User.getUserRole(ses.getSid());
           }
           if (role != null)
             sex = role.getSex();
         }
         else {
           sex = Integer.valueOf(sexStr).intValue();
         }
         String msg = "";
         try
         {
           msg = PengyouServlet.reqLogonInfo(req.getSkyId(), ses.getRoleid(), User.getLvl(ses.getSid()), proviceid, cityid, userName, sex, icon, User.getRoleType(ses.getSid()));
           ses.removeAttribute("PYQ_logonInfo");
           ses.removeAttribute("PYQ_userIcon");
           ses.removeAttribute("PYQ_userSex");
           RequestProcess.sendMsgBox(rps, msg);
           req.setP1(3);
           return send_pengyou_index(req, rps, ses);
         } catch (Exception e) {
           msg = "系统繁忙，请稍后再试！";
           e.printStackTrace();
 
           RequestProcess.sendMsgBox(rps, msg);
           req.setP1(0);
           req.setP2(proviceid);
           req.setP3(cityid);
           return send_pengyou_logon_info(req, rps, ses);
         }
       }
       if (type == 3)
       {
         PYQ_GamePlayerInfo pyBean = null;
         Long pyId = User.getPyId(ses.getRoleid());
         if (pyId == null) {
           pyBean = PengyouServlet.rememberUserLoginInn(ses);
           pyId = User.getPyId(ses.getRoleid());
         } else {
           pyBean = User.getPyUserInfo(ses.getRoleid());
         }
         if (pyBean == null) {
           RequestProcess.sendMsgBox(rps, "保存失败，请重新登录后再进行此操作！");
           return send_pengyou_index(req, rps, ses);
         }
         String userIcon = (String)ses.getAttribute("PYQ_userIcon");
         if (userIcon == null) {
           userIcon = pyBean.getIcon();
         }
         int sex = 0;
         String userSex = (String)ses.getAttribute("PYQ_userSex");
         if (userSex == null)
           sex = pyBean.getSex();
         else {
           sex = Integer.valueOf(userSex).intValue();
         }
         String msg = "";
         try {
           msg = PengyouServlet.updateUserInfo(pyId.longValue(), User.getLvl(ses.getSid()), proviceid, cityid, userName, 0, sex, userIcon, User.getRoleType(ses.getSid()));
           PengyouServlet.rememberUserLoginInn(ses);
           RequestProcess.sendMsgBox(rps, msg);
           ses.removeAttribute("PYQ_userIcon");
           ses.removeAttribute("PYQ_userSex");
           PengyouLogic.clearPengyouUserInfoCache(pyId.longValue());
           req.setP1(1);
           return send_pengyou_index(req, rps, ses);
         } catch (Exception e) {
           msg = "系统繁忙，请稍后再试！";
           e.printStackTrace();
 
           RequestProcess.sendMsgBox(rps, msg);
           req.setP1(1);
           req.setP2(proviceid);
           req.setP3(cityid);
           return send_pengyou_fill_in_data(req, rps, ses); } 
       }if (type == 4) {
         if (!userName.equals("")) {
           ses.setAttribute("PYQ_searchUserName", userName);
         }
         req.setP5(1753);
         return send_pengyou_provice_list(req, rps, ses);
       }
     }
 
     return 1;
   }
 
   public static int send_pengyou_user_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int otherId = req.getP1();
     int type = req.getP2();
     int state = req.getP3();
     int last_page = req.getP4();
     Long myId = User.getPyId(ses.getRoleid());
 
     gpPack.setPage_id(1745);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("玩家信息");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     if (last_page > 0)
       gpPack.setRtn_act_id(last_page);
     else {
       gpPack.setRtn_act_id(1740);
     }
 
     gpPack.setRtn_p1(type);
     if (type == 2)
       gpPack.setRtn_p2(state);
     else {
       gpPack.setRtn_p2(0);
     }
     gpPack.setRtn_p3(0);
     if (type == 3)
       gpPack.setRtn_p4(state);
     else {
       gpPack.setRtn_p4(0);
     }
     gpPack.setRtn_p5(0);
 
     req.setP1(0);
 
     if ((myId != null) && (myId.longValue() != otherId) && (myId.longValue() > 0L) && (otherId > 0)) {
       PYQ_OtherUserBean bean = PengyouLogic.getPengyouUserInfo(otherId);
       if (bean != null) {
         int isMyFriend = PengyouLogic.isMyFriend(myId.longValue(), otherId);
         boolean isBlack = PengyouLogic.isMyYXQBlackList(myId.longValue(), otherId);
 
         String userImg = bean.getIcon();
         if (userImg.indexOf("/") > -1)
         {
           userImg = userImg.replaceAll("/", "_");
         }
         userImg = userImg.replaceAll(".jpg", ".sgp");
 
         gpPack.setPage_type(1);
         gpPack.setImgPath(userImg);
 
         String lvl = bean.getRoleLvl() + "级";
         String typeStr = "";
         int roleType = User.getTransformTimes(bean.getRoleType());
 
         if (roleType > 0) {
           lvl = lvl + "(转)";
         }
         switch (bean.getRoleType()) {
         case 1:
           typeStr = "金刚";
           break;
         case 2:
           typeStr = "神仙";
           break;
         default:
           typeStr = "妖魔";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("昵称:" + bean.getUserName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("性别:" + bean.getSexName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("省份:" + PengyouLogic.getProviceName(bean.getProvince()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("城市:" + PengyouLogic.getCityName(bean.getProvince(), bean.getCity()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("职业:" + typeStr);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("等级:" + lvl);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("仙宠:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList fightcortegelist = PengyouLogic.getPengyouPlayerFightCorteges(otherId);
         if (fightcortegelist.size() > 0) {
           int fjname_l = 0;
           int fj_i = 0;
           for (CortegeBean cortege : fightcortegelist) {
             String str = cortege.getName() + ".";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(72);
             gpibean.setContent(str);
             if ((fjname_l >= 6) && (fj_i == 2))
               gpibean.setIs_NewLine(1);
             else {
               gpibean.setIs_NewLine(0);
             }
             gpibean.setAct_id(1763);
             gpibean.setP1(otherId);
             gpibean.setP2(cortege.getId());
             gpPack.list.add(gpibean);
             fjname_l += cortege.getName().length();
             fj_i++;
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("无");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if (!isBlack)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("私聊");
           gpibean.setAct_id(1746);
           gpibean.setP1(otherId);
           gpibean.setP2(1745);
           gpibean.setP3(type);
           gpibean.setP4(state);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           if (isMyFriend == 1) {
             gpibean.setType(62);
             gpibean.setAct_id(1756);
             gpibean.setContent("删除好友");
             gpibean.setP1(otherId);
             gpibean.setP2(2);
           } else if (isMyFriend == 2) {
             gpibean.setType(18);
             gpibean.setContent("等待对方处理请求...");
           } else if (isMyFriend == 3) {
             gpibean.setType(62);
             gpibean.setAct_id(1756);
             gpibean.setContent("同意加为好友");
             gpibean.setP1(otherId);
             gpibean.setP2(3);
           } else {
             gpibean.setType(62);
             gpibean.setAct_id(1756);
             gpibean.setContent("加为好友");
             gpibean.setP1(otherId);
             gpibean.setP2(1);
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (isMyFriend == 3)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("拒绝加为好友");
             gpibean.setAct_id(1756);
             gpibean.setP1(otherId);
             gpibean.setP2(4);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("加入黑名单");
           gpibean.setAct_id(1756);
           gpibean.setP1(otherId);
           gpibean.setP2(5);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (SanGuoUtil.GAME_YOUXIQUAN)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(18);
             gpibean.setContent("邀请加入游戏圈");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setAct_id(1756);
           gpibean.setContent("解黑");
           gpibean.setP1(otherId);
           gpibean.setP2(6);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("没有该玩家信息,请您稍后再试");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请求错误,请您稍后再试");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int otherId = req.getP1();
     int cortegeId = req.getP2();
     req.setP1(0);
     req.setP2(0);
 
     boolean flag = true;
 
     gpPack.setPage_id(1763);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1745);
 
     gpPack.setRtn_p1(otherId);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     CortegeBean cortege = PengyouLogic.getPengyouPlayerCortegeInfo(otherId, cortegeId);
 
     if (cortege != null)
     {
       gpPack.setTitle(cortege.getName());
 
       String npcImg = cortege.getPic();
 
       if (npcImg.indexOf("npc/") > -1)
       {
         npcImg = npcImg.replaceAll("npc/", "n_");
         npcImg = npcImg.replaceAll(".jpg", ".sgp");
       }
       else
       {
         npcImg = "n_1.sgp";
       }
       gpPack.setImgPath(npcImg);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("仙宠:" + cortege.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("头衔:" + NPCLogic.getNpcSort(cortege.getSort()).getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String type_str = "";
       switch (cortege.getBaseRoletype())
       {
       case 1:
         type_str = "金刚";
         break;
       case 2:
         type_str = "神仙";
         break;
       case 3:
         type_str = "妖魔";
       }
 
       String zz_tmp = "";
       if (User.getTransformTimes(cortege.getRoletype()) == 1)
       {
         zz_tmp = "(转)";
       } else if (User.getTransformTimes(cortege.getRoletype()) == 2) {
         zz_tmp = "(二转)";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("职业:" + zz_tmp + cortege.getLvl() + "级" + type_str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("战斗风格:" + cortege.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成长率:" + cortege.getCzl());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("气血初值:" + cortege.getHp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("精力初值:" + cortege.getMp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻击初值:" + cortege.getAp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速度初值:" + cortege.getSp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该仙宠");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pengyou_attention_player(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String str = "";
     int otherId = req.getP1();
 
     PYQ_GamePlayerInfo gamePlayerInfo = null;
     Long pyId = User.getPyId(ses.getRoleid());
     if (pyId == null) {
       gamePlayerInfo = PengyouServlet.rememberUserLoginInn(ses);
       pyId = User.getPyId(ses.getRoleid());
     } else {
       gamePlayerInfo = User.getPyUserInfo(ses.getRoleid());
     }
 
     req.setP1(0);
     if ((gamePlayerInfo != null) && (otherId > 0) && (gamePlayerInfo.getId() > 0L))
       try {
         str = PengyouLogic.addFriend(gamePlayerInfo.getId(), otherId);
       } catch (Exception e) {
         e.printStackTrace();
       }
     else {
       str = "操作失败，请重新进入后再进行此操作！";
     }
     RequestProcess.sendMsgBox(rps, str);
     return send_pengyou_user_info(req, rps, ses);
   }
 
   public static int send_pengyou_chat_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int toId = req.getP1();
     int pageId = req.getP2();
     int type = req.getP3();
     int state = req.getP4();
     if (pageId <= 0) {
       pageId = 1740;
     }
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
 
     gpPack.setPage_id(1746);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(pageId);
 
     if ((pageId == 1740) && (type == 2)) {
       gpPack.setRtn_p1(type);
       gpPack.setRtn_p2(state);
       gpPack.setRtn_p3(0);
     } else if (pageId == 1745) {
       gpPack.setRtn_p1(toId);
       gpPack.setRtn_p2(type);
       gpPack.setRtn_p3(state);
     } else {
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
     }
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PYQ_OtherUserBean bean = PengyouLogic.getPengyouUserInfo(toId);
 
     Long myId = User.getPyId(ses.getRoleid());
     if ((bean != null) && (myId != null)) {
       String userImg = bean.getIcon();
       if (userImg.indexOf("/") > -1)
       {
         userImg = userImg.replaceAll("/", "_");
       }
       userImg = userImg.replaceAll(".jpg", ".sgp");
 
       gpPack.setPage_type(1);
       gpPack.setImgPath(userImg);
 
       String str = bean.getUserName();
       gpPack.setTitle(str);
 
       String lvl = bean.getRoleLvl() + "级";
       String typeStr = "";
       int roleType = User.getTransformTimes(bean.getRoleType());
 
       if (roleType > 0) {
         lvl = lvl + "(转)";
       }
       switch (bean.getRoleType()) {
       case 1:
         typeStr = "金刚";
         break;
       case 2:
         typeStr = "神仙";
         break;
       default:
         typeStr = "妖魔";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("职业:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(lvl + "(" + typeStr + ")");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("性别:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(bean.getSexName());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("所在地:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(PengyouLogic.getProviceName(bean.getProvince()) + " " + PengyouLogic.getCityName(bean.getProvince(), bean.getCity()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("     ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       int isMyFriend = PengyouLogic.isMyFriend(myId.longValue(), toId);
       List applyList = PengyouLogic.getGameApplyFriendList(myId.longValue());
       boolean r = true;
       for (PYQMsg app : applyList) {
         if (app.getToId() == toId) {
           r = false;
           break;
         }
       }
       if ((isMyFriend != 1) && (isMyFriend != 2) && (isMyFriend != 3) && (r)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setAct_id(1756);
         gpibean.setContent("加好友");
         gpibean.setP1(toId);
         gpibean.setP2(1);
         gpibean.setP4(1746);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("发送");
       gpibean.setAct_id(1747);
       gpibean.setP1((int)bean.getId());
       gpibean.setP2(pageId);
       gpibean.setP3(type);
       gpibean.setP4(state);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1746);
       gpibean.setP1(toId);
       gpibean.setP2(pageId);
       gpibean.setP3(type);
       gpibean.setP4(state);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       List list = PengyouServlet.getPengYouChatList(myId.longValue(), toId);
 
       if ((list != null) && (list.size() > 0))
         for (int i = list.size() - 1; i >= 0; i--) {
           PYQMsg msg = (PYQMsg)list.get(i);
           String charContent = MTK_Logic.strFilter(msg.getContent(), "");
           String date = msg.getCreationDate();
 
           if (msg.getFromId() == myId.longValue()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(date + ")" + "我:" + charContent);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(date + ")" + msg.getFromName() + ":" + charContent);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有该玩家信息,请您稍后再试");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_searchByName(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int province = req.getP2();
     int refurbish = req.getP3();
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
 
     gpPack.setPage_id(1753);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("玩家搜索");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     if (type > 0) {
       gpPack.setRtn_act_id(1753);
 
       gpPack.setRtn_p1(0);
     } else {
       gpPack.setRtn_act_id(1740);
 
       gpPack.setRtn_p1(2);
     }
 
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String address = "全部";
 
     if (province > 0) {
       ses.removeAttribute("PYQ_searchProvince");
       address = PengyouLogic.getProviceName(province);
     }
 
     Integer searchProvince = (Integer)ses.getAttribute("PYQ_searchProvince");
     if (searchProvince != null) {
       if ((type == 1753) || (type == 2)) {
         province = searchProvince.intValue();
         address = PengyouLogic.getProviceName(searchProvince.intValue());
       } else {
         ses.removeAttribute("PYQ_searchProvince");
       }
     }
 
     String content = "";
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("所在地:" + address);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     if (province > 0)
       gpibean.setContent("更改");
     else {
       gpibean.setContent("选择");
     }
     gpibean.setAct_id(1752);
     gpibean.setP1(4);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent(content);
     gpibean.setP1(20);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("搜索");
     gpibean.setAct_id(1753);
     gpibean.setP1(1753);
     gpibean.setP2(province);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (type == 1753)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1753);
       gpibean.setP1(1753);
       gpibean.setP2(province);
       gpibean.setP3(refurbish++);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String serchName = "";
       try {
         serchName = req.getP_str1().trim();
       }
       catch (Exception localException)
       {
       }
       if (province > 0) {
         String provinceName = PengyouLogic.getProviceName(province);
         if (provinceName == null) {
           RequestProcess.sendMsgBox(rps, "请重新选择所在地");
           return send_searchByName(req, rps, ses);
         }
         ses.setAttribute("PYQ_searchProvince", Integer.valueOf(province));
       }
       if ((serchName != null) && (!serchName.equals(""))) {
         if ((serchName.length() < 2) || (serchName.length() > 6)) {
           RequestProcess.sendMsgBox(rps, "昵称不合法,请重新输入");
           return send_searchByName(req, rps, ses);
         }
         ses.removeAttribute("PYQ_searchUserName");
         ses.setAttribute("PYQ_searchUserName", serchName);
       }
 
       if ((serchName != null) && (!serchName.equals(""))) {
         gpPack.setTitle("搜索" + serchName);
       }
       if ((province <= 0) && ((serchName == null) || (serchName.equals("")) || (serchName.length() < 0))) {
         RequestProcess.sendMsgBox(rps, "请选择其中一个搜索条件");
         return send_searchByName(req, rps, ses);
       }
       ArrayList list = PengyouServlet.searchGamePlayer(province, serchName, refurbish);
       if ((list != null) && (list.size() > 0)) {
         for (int i = 0; i < list.size(); i++) {
           PYQ_OtherUserBean bean = (PYQ_OtherUserBean)list.get(i);
 
           String lvl = bean.getRoleLvl() + "级";
           String name = bean.getUserName();
 
           int roleType = bean.getRoleType();
           int tLvl = User.getTransformTimes(roleType);
 
           if (tLvl > 0) {
             lvl = lvl + "转";
           }
           switch (roleType) {
           case 1:
             lvl = lvl + "金刚";
             break;
           case 2:
             lvl = lvl + "神仙";
             break;
           default:
             lvl = lvl + "妖魔";
           }
 
           if (name.length() < 5) {
             for (int j = 0; j < 5 - bean.getUserName().length(); j++) {
               name = name + " ";
             }
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(name);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" " + bean.getSexName() + " " + lvl);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(PengyouLogic.getProviceName(bean.getProvince()) + " " + PengyouLogic.getCityName(bean.getProvince(), bean.getCity()));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setAct_id(1756);
           gpibean.setContent("加好友");
           gpibean.setP1((int)bean.getId());
           gpibean.setP2(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("聊");
           gpibean.setAct_id(1746);
           gpibean.setP1((int)bean.getId());
           gpibean.setP2(1753);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("未搜索到任何结果");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int rebindingRole(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String rtn = null;
     Long pyId = User.getPyId(ses.getRoleid());
     if ((pyId != null) && (pyId.longValue() > 0L))
     {
       int roleid = ses.getRoleid();
       int lvl = User.getLvl(roleid);
       int roleType = User.getRoleType(ses.getSid());
       rtn = PengyouLogic.rebindingRole(pyId.longValue(), roleid, lvl, roleType);
       if (rtn.indexOf("成功") != -1) {
         ChatLogic.addSystemMessage(roleid, "朋友圈角色成功更换为" + RoleDAO.getRoleName(roleid));
       }
       PengyouServlet.rememberUserLoginInn(ses);
     } else {
       rtn = "操作有误，请重新尝试！";
     }
     RequestProcess.sendMsgBox(rps, rtn);
     req.setP1(0);
     req.setP2(0);
     return send_pengyou_index(req, rps, ses);
   }
 
   public static int dealAddFriendPage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int otherId = req.getP1();
     req.setP1(0);
 
     gpPack.setPage_id(1755);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("好友请求");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1740);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PYQ_OtherUserBean bean = PengyouLogic.getPengyouUserInfo(otherId);
 
     if (bean != null) {
       String userImg = bean.getIcon();
       if (userImg.indexOf("/") > -1)
       {
         userImg = userImg.replaceAll("/", "_");
       }
       userImg = userImg.replaceAll(".jpg", ".sgp");
       gpPack.setImgPath(userImg);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("昵称:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(bean.getUserName());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("性别:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(bean.getSexName());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("省份:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(PengyouLogic.getProviceName(bean.getProvince()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("城市:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(PengyouLogic.getCityName(bean.getProvince(), bean.getCity()));
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("同意");
       gpibean.setAct_id(1756);
       gpibean.setP1(otherId);
       gpibean.setP2(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("拒绝");
       gpibean.setAct_id(1756);
       gpibean.setP1(otherId);
       gpibean.setP2(4);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("加入黑名单");
       gpibean.setAct_id(1756);
       gpibean.setP1(otherId);
       gpibean.setP2(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int dealAddFriendRequest(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Long myId = User.getPyId(ses.getRoleid());
     int otherId = req.getP1();
     int type = req.getP2();
     int status = req.getP3();
 
     int lastPageid = req.getP4();
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
 
     if (lastPageid != 1746) {
       lastPageid = 1745;
     }
 
     String rst = null;
     if ((myId != null) && (myId.longValue() > 0L) && (otherId > 0)) {
       if (type == 1)
       {
         if (PengyouLogic.isMyYXQBlackList(myId.longValue(), otherId)) {
           if (status != 1) {
             RequestProcess.sendMsgBox_Sel_Type3(rps, "此联系人已在您的黑名单,添加好友将会从黑名单中将其移除,您确定要添加他为好友吗?", "确认", 1756, otherId, 1, 1, 0, 0, "取消", lastPageid, otherId, 0, 0, 0, 0);
             return 1;
           }
           PengyouLogic.delBlackFriend(myId.longValue(), otherId);
         }
 
         List list = PengyouLogic.getGameFriendList(myId.longValue());
         if ((list != null) && (list.size() < 50))
           rst = PengyouLogic.addFriend(myId.longValue(), otherId);
         else
           rst = "您的好友人数已达到上限，不能再添加好友了！";
       }
       else if (type == 2) {
         if (status != 1) {
           RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定删除该好友吗？", "确认", 1756, otherId, 2, 1, 0, 0, "取消", 1745, otherId, 0, 0, 0, 0);
           return 1;
         }
         rst = PengyouLogic.deleteFriend(myId.longValue(), otherId);
       } else if (type == 3) {
         List list = PengyouLogic.getGameFriendList(myId.longValue());
         if ((list != null) && (list.size() < 50))
           rst = PengyouLogic.agreeAddFriend(otherId, myId.longValue());
         else {
           rst = "您的好友人数已达到上限，不能再添加好友了！";
         }
       }
       else if (type == 4) {
         rst = PengyouLogic.refuseAddFriend(otherId, myId.longValue());
       } else if (type == 5) {
         rst = PengyouLogic.addBlackFriend(myId.longValue(), otherId);
       } else if (type == 6) {
         rst = PengyouLogic.delBlackFriend(myId.longValue(), otherId);
       } else if (type == 7) {
         rst = PengyouLogic.delApplyFriend(myId.longValue(), otherId);
       } else if (type == 8)
       {
         PengyouServlet.addGameFriend(type, myId.longValue(), otherId);
         req.setP1(2);
         req.setP2(1);
         return send_pengyou_index(req, rps, ses);
       }
     }
     else rst = "操作失败，请重新进入后再进行此操作！";
 
     if ((rst != null) && (!rst.trim().equals(""))) {
       RequestProcess.sendMsgBox(rps, rst);
     }
     return send_pengyou_index(req, rps, ses);
   }
 
   public static int send_pengyou_chat_message(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String content = "";
     String result = "";
     try {
       content = req.getP_str1();
     }
     catch (Exception localException) {
     }
     int toId = req.getP1();
 
     Long fromId = User.getPyId(ses.getRoleid());
     int msgType = PengyouLogic.isMyFriend(fromId.longValue(), toId);
 
     if (msgType == 1)
       msgType = 1;
     else {
       msgType = 3;
     }
     if (fromId != null)
     {
       if ((content != null) && (content.length() > 0))
       {
         if (!RoleLogic.allowChat(ses.getRoleid())) {
           RequestProcess.sendMsgBox(rps, "您因言语不当被禁言");
           return 1;
         }
 
         if (PengyouLogic.isMyYXQBlackList(toId, fromId.longValue())) {
           RequestProcess.sendMsgBox(rps, "你已被对方加黑,不能向他发信息");
           return 1;
         }
 
         if (PengyouLogic.isMyYXQBlackList(fromId.longValue(), toId)) {
           RequestProcess.sendMsgBox(rps, "对方在你的黑名单中,不能向他发信息");
           return 1;
         }
 
         String fromName = PengyouLogic.getPengYouName(fromId.longValue());
         String toName = PengyouLogic.getPengYouName(toId);
         result = PengyouLogic.sendPYQMsg(fromId.longValue(), fromName, toId, toName, msgType, content);
         content = "";
       }
     }
     else result = "操作失败，请重新进入后再进行此操作！";
 
     if ((result != null) && (!result.trim().equals(""))) {
       RequestProcess.sendMsgBox(rps, result);
     }
     req.setP1(toId);
     return send_pengyou_chat_info(req, rps, ses);
   }
 
   public static int send_searchYXQ(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     req.setP1(0);
 
     gpPack.setPage_id(1757);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("搜索游戏圈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1740);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1757)
     {
       String userName = req.getP_str1().trim();
       List list = PengyouServlet.searchGamePlayer(0, userName, 0);
 
       if ((list != null) && (list.size() > 0)) {
         int N = 0;
         if (list.size() % 20 > 0) {
           N = list.size() / 20;
           N++;
         } else {
           N = list.size() / 20;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
 
         int pAGE_COUNT = 20;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
           PYQ_OtherUserBean player = (PYQ_OtherUserBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(player.getUserName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(9/10)");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("查看");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("加入");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if (N > 1)
         {
           if (pageid != 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent("上一页");
             gpibean.setAct_id(1757);
             gpibean.setP1(1757);
             gpibean.setP5(pageid - 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("下一页");
           gpibean.setAct_id(1757);
           gpibean.setP1(1757);
           gpibean.setP5(pageid + 1);
           if (pageid == 0)
             gpibean.setIs_NewLine(1);
           else {
             gpibean.setIs_NewLine(0);
           }
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(pageid + 1 + "/" + N);
           gpibean.setAct_id(1160);
           gpibean.setP1(1753);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("游戏圈:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setP1(20);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("搜索");
       gpibean.setAct_id(1757);
       gpibean.setP1(1757);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_createYXQPage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     req.setP1(0);
 
     gpPack.setPage_id(1758);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("创建游戏圈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1740);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Long pyId = User.getPyId(ses.getRoleid());
 
     if (pyId != null) {
       if (type == 1758) {
         String yxqName = req.getP_str1().trim();
         String result = PengyouLogic.createGameQuan(pyId, yxqName);
         RequestProcess.sendMsgBox(rps, result);
         gpPack.setRtn_p1(4);
         return send_pengyou_index(req, rps, ses);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("游戏圈的建立者，不能退出游戏圈");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如要退出,请用任命选项，将游戏圈转让给其他圈内成员，然后方可退出游戏圈");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("游戏圈名称：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("创建");
       gpibean.setAct_id(1758);
       gpibean.setP1(1758);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请重新登陆朋友圈!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_createYXQ(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     return send_pengyou_index(req, rps, ses);
   }
 
   public static int send_game_quan_chat_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     ses.setAttribute("PYQ_gameQuanChat", "PYQ_gameQuanChat");
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int q_id = req.getP1();
     int type = req.getP2();
     int pageId = req.getP5();
     boolean flag = true;
     req.setP1(0);
 
     gpPack.setPage_id(1759);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("游戏圈群聊");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1740);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(1);
     gpPack.setRtn_p5(0);
 
     PYQ_MyGameQuan gameQuan = PengyouLogic.getGameYouxiQuanInfo(q_id);
     if (gameQuan == null) {
       return 2;
     }
 
     Long pyId = User.getPyId(ses.getRoleid());
     if (pyId != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("发送");
       gpibean.setAct_id(1762);
       gpibean.setP1(q_id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1759);
       gpibean.setP1(q_id);
       gpibean.setP2(pageId);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("游戏圈信息");
       gpibean.setAct_id(1196);
       gpibean.setP1(q_id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("成员列表");
       gpibean.setAct_id(1218);
       gpibean.setP1(q_id);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       List list = PengyouServlet.getGameQuanChat(q_id, pageId, 10);
       if (list != null) {
         int N = 0;
         if (list.size() % 20 > 0) {
           N = list.size() / 20;
           N++;
         } else {
           N = list.size() / 20;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
 
         int pAGE_COUNT = 20;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
           PYQ_ChatRecord chat = (PYQ_ChatRecord)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + chat.getCreation_date() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (chat.getFromId() == pyId.longValue()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(chat.getFromName());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(chat.getFromName());
             gpibean.setAct_id(1745);
             gpibean.setP1((int)chat.getFromId());
             gpibean.setP2(req.getAct_id());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(":" + MTK_Logic.strFilter(chat.getContent(), ""));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         if (N > 1)
         {
           if (pageid != 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent("上一页");
             gpibean.setAct_id(1759);
             gpibean.setP1(1757);
             gpibean.setP5(pageid - 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("下一页");
           gpibean.setAct_id(1759);
           gpibean.setP1(1757);
           gpibean.setP5(pageid + 1);
           if (pageid == 0)
             gpibean.setIs_NewLine(1);
           else {
             gpibean.setIs_NewLine(0);
           }
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(pageid + 1 + "/" + N);
           gpibean.setAct_id(1160);
           gpibean.setP1(1753);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请重新登陆朋友圈!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_quan_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int q_id = req.getP1();
     req.setP1(0);
 
     gpPack.setPage_id(1759);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("游戏圈信息");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1740);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(1);
     gpPack.setRtn_p5(0);
 
     PYQ_MyGameQuan gameQuan = PengyouLogic.getGameYouxiQuanInfo(q_id);
     if (gameQuan == null) {
       return 2;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("游戏圈:" + gameQuan.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("创建者:" + gameQuan.getCreateId());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("成员数量:" + gameQuan.getMemberNum());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("创建时间:" + getFormatYearDate(gameQuan.getCreation_date()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     return 1;
   }
 
   public static int send_game_quan_member_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     return 1;
   }
 
   public static int send_yxq_chat_message(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String content = "";
     String result = "";
     try {
       content = req.getP_str1();
     }
     catch (Exception localException) {
     }
     int q_id = req.getP1();
 
     Long pyId = User.getPyId(ses.getRoleid());
     String name = User.getPyName(ses.getRoleid());
     if ((pyId != null) && (name != null))
       result = PengyouServlet.sendYXQMsg(q_id, pyId.longValue(), name, content);
     else {
       result = "操作失败，请重新进入后再进行此操作！";
     }
 
     if ((result != null) && (!result.trim().equals(""))) {
       RequestProcess.sendMsgBox(rps, result);
     }
     req.setP1(q_id);
     return send_game_quan_chat_index(req, rps, ses);
   }
 
   public static int send_change_face(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
     int rtn = req.getP4();
     if (rtn <= 0) {
       rtn = 1741;
     }
 
     gpPack.setPage_id(1748);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("更换头像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(rtn);
 
     gpPack.setRtn_p1(1);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int zz = 0;
     if (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)
       zz = 1;
     int sex = req.getP1();
     if (sex >= 2) {
       sex = 0;
     }
     ArrayList list = Goods_Logic.getHeadsBySexNew(sex, zz);
 
     int N = 0;
     if (list.size() % 50 > 0)
     {
       N = list.size() / 50;
       N++;
     } else {
       N = list.size() / 50;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(1748);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 50;
     int start = pAGE_COUNT * pageid;
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       HeadBean hb = (HeadBean)list.get(i);
       if ((hb.getDescr().equals("")) || (hb.getDescr().equals(null)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("图像...");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(hb.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("     ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("查看");
       gpibean.setAct_id(1749);
       gpibean.setP1(hb.getId());
       gpibean.setP4(rtn);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_face_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int rtn = req.getP4();
     if (rtn <= 0) {
       rtn = 1741;
     }
 
     int id = req.getP1();
     int type = req.getP2();
     int N = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1749);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("更换头像");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1748);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(rtn);
     gpPack.setRtn_p5(0);
 
     if (type == 1) {
       if (N == 1)
       {
         String userImg = "ws1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(1);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 2) {
         String userImg = "ws2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(2);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 3) {
         String userImg = "ws3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(3);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 4) {
         String userImg = "ws4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(4);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 5) {
         String userImg = "ws5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(5);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 6) {
         String userImg = "ws6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(6);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 7) {
         String userImg = "wr1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(1);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 8) {
         String userImg = "wr2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(2);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 9) {
         String userImg = "wr3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(3);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 10) {
         String userImg = "wr4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(4);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 11) {
         String userImg = "wr5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(5);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 12) {
         String userImg = "wr6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(6);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 13) {
         String userImg = "yr1.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(1);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 14) {
         String userImg = "yr2.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(2);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 15) {
         String userImg = "yr3.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(3);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 16) {
         String userImg = "yr4.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(4);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 17) {
         String userImg = "yr5.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认2");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(5);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (N == 18) {
         String userImg = "yr6.sgp";
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  默认3");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(6);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       HeadBean hb = Goods_Logic.getHeadsByID(id);
 
       if (hb != null)
       {
         String userImg = hb.getPic();
         if (userImg.indexOf("/") > -1)
         {
           userImg = userImg.replaceAll("/", "_");
         }
 
         userImg = userImg.replaceAll(".jpg", ".sgp");
         gpPack.setImgPath(userImg);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("介绍:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((hb.getDescr().equals("")) || (hb.getDescr().equals(null)))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" 无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(" " + hb.getDescr());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更改头像");
         gpibean.setAct_id(1750);
         gpibean.setP1(id);
         gpibean.setP4(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("所选头像不存在");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pengyou_provice_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int rtn = req.getP5();
 
     if (rtn <= 0) {
       rtn = 1741;
     }
 
     gpPack.setPage_id(1742);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("省份");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(rtn);
 
     if (rtn == 1751)
       gpPack.setRtn_p1(1);
     else if (rtn == 1753)
       gpPack.setRtn_p1(2);
     else {
       gpPack.setRtn_p1(0);
     }
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int ret = req.getP2();
     if (ret <= 0) {
       ret = 1741;
     }
 
     List citylist = PengyouLogic.getAllProvinceList();
     int N = 0;
     if (citylist.size() % 20 > 0)
     {
       N = citylist.size() / 20;
       N++;
     } else {
       N = citylist.size() / 20;
     }
 
     int pageid = req.getP4();
     if (pageid >= N) {
       pageid = 0;
     }
     int pAGE_COUNT = 20;
     int start = pAGE_COUNT * pageid;
     if (citylist.size() > 0) {
       for (int i = start; (i < start + pAGE_COUNT) && (i < citylist.size()); i++) {
         ProvinceBean bean = (ProvinceBean)citylist.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getProvName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if (rtn == 1753) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1753);
           gpibean.setP2(bean.getProvid());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1743);
           gpibean.setP1(bean.getProvid());
           gpibean.setP2(ret);
           gpibean.setP5(rtn);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     if (N > 1)
     {
       if (pageid != 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("上一页");
         gpibean.setAct_id(1742);
         gpibean.setP4(pageid - 1);
         gpibean.setP5(rtn);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1742);
       gpibean.setP2(ret);
       gpibean.setP4(pageid + 1);
       gpibean.setP5(rtn);
       if (pageid != 0)
         gpibean.setIs_NewLine(0);
       else {
         gpibean.setIs_NewLine(1);
       }
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(pageid + 1 + "/" + N);
       gpibean.setAct_id(1742);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_pengyou_city_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int provid = req.getP1();
     int ret = req.getP5();
 
     if (ret <= 0) {
       ret = 1741;
     }
 
     gpPack.setPage_id(1743);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("城市");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1742);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(ret);
 
     List citylist = PengyouLogic.getAllCityByProvid(provid);
     int N = 0;
     if (citylist.size() % 20 > 0)
     {
       N = citylist.size() / 20;
       N++;
     } else {
       N = citylist.size() / 20;
     }
 
     int pageid = req.getP3();
     if (pageid >= N) {
       pageid = 0;
     }
     int pAGE_COUNT = 20;
     int start = pAGE_COUNT * pageid;
     if (citylist.size() > 0) {
       for (int i = start; (i < start + pAGE_COUNT) && (i < citylist.size()); i++) {
         CityBean bean = (CityBean)citylist.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getCityName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(ret);
         gpibean.setP1(1);
         gpibean.setP2(provid);
         gpibean.setP3(bean.getCityid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (N > 1)
     {
       if (pageid != 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("上一页");
         gpibean.setAct_id(1743);
         gpibean.setP1(provid);
         gpibean.setP5(ret);
         gpibean.setP3(pageid - 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("下一页");
       gpibean.setAct_id(1743);
       gpibean.setP1(provid);
       gpibean.setP5(ret);
       gpibean.setP3(pageid + 1);
       if (pageid != 0)
         gpibean.setIs_NewLine(1);
       else {
         gpibean.setIs_NewLine(0);
       }
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(pageid + 1 + "/" + N);
       gpibean.setAct_id(1743);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static String getFormatDate(long msg_date)
   {
     SimpleDateFormat sdf = new SimpleDateFormat("dd日 HH:mm");
     return sdf.format(Long.valueOf(msg_date));
   }
 
   public static String getFormatYearDate(long date) {
     SimpleDateFormat sdf = new SimpleDateFormat("yy-MM-dd dd日 HH:mm");
     return sdf.format(Long.valueOf(date));
   }
 
   public static void send_pengyou_manage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1764);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("朋友圈账号管理");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1751);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PYQ_GamePlayerInfo gamePlayerInfo = null;
     Long pyId = User.getPyId(ses.getRoleid());
     if (pyId == null) {
       gamePlayerInfo = PengyouServlet.rememberUserLoginInn(ses);
       pyId = User.getPyId(ses.getRoleid());
     } else {
       gamePlayerInfo = User.getPyUserInfo(ses.getRoleid());
     }
 
     if ((gamePlayerInfo != null) && (gamePlayerInfo.getPhone().length() > 1) && (SanGuoUtil.getMerId() != 3)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("朋友圈账号:" + gamePlayerInfo.getPhone());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("朋友圈密码:" + gamePlayerInfo.getPassword());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("说明:此账号可以在支持游戏圈功能的所有汉风游戏产品中登录，通用游戏圈信息和资料。(官网地址:17hf.cn)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无任何信息,请稍后再看");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestPengyouQuan
 * JD-Core Version:    0.6.2
 */