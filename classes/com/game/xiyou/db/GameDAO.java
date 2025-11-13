package com.game.xiyou.db;

import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.DaxiaoBean;
import com.game.xiyou.bean.DaxiaoItemBean;
import com.game.xiyou.bean.DouquanBean;
import com.game.xiyou.bean.DouquanItemBean;
import com.game.xiyou.bean.FarmMessage_Bean;
import com.game.xiyou.bean.FarmType_Bean;
import com.game.xiyou.bean.FarmWarehouse_bean;
import com.game.xiyou.bean.Farm_Bean;
import com.game.xiyou.bean.Game_caiquan;
import com.game.xiyou.bean.JuemenBean;
import com.game.xiyou.bean.JuemenItemBean;
import com.game.xiyou.bean.MatchBean;
import com.game.xiyou.bean.TitleBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.logic.AccomplishmentLogic;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.FunctionSettingLogic;
import com.game.xiyou.logic.GameLogic;
import com.game.xiyou.logic.RoleLogic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.TitleLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.manager.Session;
import com.sjgo5.wapportal.util.DbConnectionManager;
import com.sjgo5.wapportal.util.Tools;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class GameDAO
{
  public static String UPDATE_GAME_DAXIAO_STATE = "update xiyou_daxiao set num1=?,num2=?,num3=?,state=1 where state=0 ";

  public static String UPDATE_MATCH_DAXIAO_STATE = "update game_match set num1=?,num2=?,num3=?,state=1 where state=0 ";

  public static String UPDATE_GAME_JUEMEN_STATE = "update game_juemen set num=?, state=1 where state=0 ";

  public static String NEW_GAME_DAXIAO = "insert into xiyou_daxiao(creation_date) values(?)";

  public static String NEW_MATCH_ROLE = "insert into match_role_log(match_id,role_id,point) values(?,?,5000)";

  public static String NEW_GAME_JUEMEN = "insert into game_juemen(totalgold,totalsliver,creation_date) values(?,?,?)";

  public static String NEW_GAME_DOUQUAN = "insert into game_douquan(creation_date) values(?)";

  public static String SELECT_GAME_DAXIAO = "select * from  xiyou_daxiao where state=0";

  public static String SELECT_MATCH_DAXIAO = "select * from  game_match where state=0";

  public static String SELECT_GAME_JUEMEN = "select * from  game_juemen where state=0";

  public static String SELECT_GAME_DAXIAO_STATE = "select * from  xiyou_daxiao where state=0 and now() > creation_date";

  public static String SELECT_MATCH_DAXIAO_STATE = "select * from  game_match where state=0 and now() > creation_date";

  public static String SELECT_GAME_JUEMEN_STATE = "select * from  game_juemen where state=0 and now() > creation_date";

  public static String SELECT_GAME_DOUQUN_STATE = "select * from  game_douquan where state=0 and now() > creation_date";

  public static String SELECT_GAME_DOUQUAN_STATE = "select * from  game_douquan where state=0 ";

  public static String SELECT_GAME_DAXIAO_PRE_STATE = "select * from  xiyou_daxiao where state=1 order by id desc limit 0,1";

  public static String SELECT_MATCH_DAXIAO_PRE_STATE = "select * from  game_match where state=1 order by match_id  desc";

  public static String SELECT_GAME_JUEMEN_PRE_STATE = "select * from  game_juemen where state=1 order by id desc  limit 0,1";

  public static String UPDATE_GAME_DAXIAO_DA_GOLD = "update xiyou_daxiao set sum_da_gold=sum_da_gold+?   where id=?";

  public static String UPDATE_MATCH_DAXIAO_DA = "update game_match set sum_da=sum_da+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_XIAO_GOLD = "update xiyou_daxiao set sum_xiao_gold=sum_xiao_gold+?   where id=?";

  public static String UPDATE_MATCH_DAXIAO_XIAO = "update game_match set sum_xiao=sum_xiao+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_DAN_GOLD = "update xiyou_daxiao set sum_dan_gold=sum_dan_gold+?   where id=?";

  public static String UPDATE_MATCH_DAXIAO_DAN = "update game_match set sum_dan=sum_dan+? where id=?";

  public static String UPDATE_GAME_DAXIAO_SHUANG_GOLD = "update xiyou_daxiao set sum_shuang_gold=sum_shuang_gold+?   where id=?";

  public static String UPDATE_MATCH_DAXIAO_SHUANG = "update game_match set sum_shuang=sum_shuang+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_DA_SLIVER = "update xiyou_daxiao set sum_da_sliver=sum_da_sliver+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_XIAO_SLIVER = "update xiyou_daxiao set sum_xiao_sliver=sum_xiao_sliver+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_DAN_SLIVER = "update xiyou_daxiao set sum_dan_sliver=sum_dan_sliver+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_SHUANG_SLIVER = "update xiyou_daxiao set sum_shuang_sliver=sum_shuang_sliver+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_BAOZI_GOLD = "update xiyou_daxiao set sum_baozi_gold=sum_baozi_gold+?   where id=?";

  public static String UPDATE_MATCH_DAXIAO_BAOZI = "update game_match set sum_baozi=sum_baozi+?   where id=?";

  public static String UPDATE_GAME_DAXIAO_BAOZI_SLIVER = "update xiyou_daxiao set sum_baozi_sliver=sum_baozi_sliver+?   where id=?";

  public static String NEW_GAME_DAXIAO_ITEM = "insert into xiyou_daxiao_item(game_id,role_id,type,sliver,gold ,creation_date) values(?,?,?,?,?,now())";

  public static String NEW_MATCH_DAXIAO_ITEM = "insert into game_match_item (match_id,game_id,role_id,type,bet) values(?,?,?,?,?)";

  public static String NEW_GAME_JUEMEN_ITEM = "insert into game_juemen_item(game_id,role_id,type,sliver,gold) values(?,?,?,?,?)";

  public static String NEW_GAME_DOUQUAN_ITEM = "insert into game_douquan_item(game_id,role_id,type,sliver,gold,creation_date) values(?,?,?,?,?,now())";

  public static String SELECT_GAME_DAXIAO_ITEM = "select * from xiyou_daxiao_item where game_id=? and role_id=? and type=?";

  public static String SELECT_MATCH_DAXIAO_ITEM = "select * from game_match_item  where match_id=? and game_id=? and role_id=? and type=?";

  public static String SELECT_GAME_JUEMEN_ITEM = "select * from game_juemen_item where game_id=? and role_id=? and type=?";

  public static String SELECT_GAME_DOUQUAN_ITEM = "select * from game_douquan_item where game_id=? and role_id=? and type=?";

  public static String UPDATE_GAME_DAXIAO_ITEM = "update xiyou_daxiao_item set sliver=sliver+?,gold=gold+? where game_id=? and role_id=? and type=?";

  public static String UPDATE_MATCH_DAXIAO_ITEM = "update game_match_item   set bet=bet+? where match_id=? and game_id=? and role_id=? and type=?";

  public static String UPDATE_JUEMEN_DAXIAO_ITEM = "update game_juemen_item set sliver=sliver+?,gold=gold+? where game_id=? and role_id=? and type=?";

  public static String UPDATE_DOUQUAN_DAXIAO_ITEM = "update game_douquan_item set sliver=sliver+?,gold=gold+? where game_id=? and role_id=? and type=?";

  public static String SELECT_GAME_DAXIAO_ITEM_BY_ID = "select * from xiyou_daxiao_item where game_id=? ";

  public static String NEW_TEMPLE_USER = " insert into xiyou_player_exp_mul(role_id,mul,maxhour,usetimes,todayuse,creation_date,temple) values(?,1,1,0,0,now(),1)";

  public static String NEW_BLESS_USER = " insert into xiyou_player_exp_mul(role_id,mul,maxhour,usetimes,todayuse,creation_date,bless) values(?,1,1,0,0,now(),1)";

  public static String SELECT_USER_DAXIAO_RECORD = " select * from xiyou_daxiao_record where user_id=?";

  public static String INSERT_USER_DAXIAO_RECORD = " insert into  xiyou_daxiao_record(user_id,record,weekrecord) values(?,?,?)";

  public static String UPDATE_USER_DAXIAO_RECORD = " update xiyou_daxiao_record set record=?,weekrecord=? where user_id=?";

  public static String SELECT_CHALLENGER_ITEM = "select * from game_shitou where state=0 ORDER BY RAND()";

  public static String SELECT_WIN_CHALLENGER_ITEM = "select * from game_shitou_log where user_id!=1000 order by wintime desc";

  public static String SELECT_WIN_FUND_CHALLENGER_ITEM = "select * from game_shitou_log where weekmoney > 0 and user_id!=1000 order by weekmoney desc";

  public static String SELECT_CHALLENGER_LOG = "select game_shitou.id,game_shitou.type,game_shitou.state,game_shitou.bet,game_shitou.answer_user_id,xiyou_user_role.name from game_shitou,xiyou_user_role where game_shitou.user_id=? and xiyou_user_role.id=game_shitou.answer_user_id order by game_shitou.id desc";

  public static String SELECT_ANSWER_LOG = "select * from game_shitou where answer_user_id=? order by id desc";

  public static String INSERT_CHALLENGER = "insert into game_shitou(user_id,bet,value,name,creation_date) values(?,?,?,(select name from xiyou_user_role where id=?),now())";

  public static String UPDATE_ANSWER = "update game_shitou set answer_user_id=?,state=? where id=?";

  public static String SELECT_CHALLENGER_INFO = "select * from game_shitou where id=?";

  public static String SELECT_ANSWER_COUNT = "select * from game_shitou_log where user_id=?";

  public static String SELECT_CHALLENGER_LOG2 = "select * from game_shitou where user_id=? and state<4 order by id desc";

  public static String getUserName(int user_id)
  {
    String username = "0";
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement("select name from xiyou_user_role where id=?");
      ps.setInt(1, user_id);
      rs = ps.executeQuery();
      while (rs.next())
        username = Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name"));
    }
    catch (Exception e) {
      e.printStackTrace();
      try
      {
        rs.close();
      }
      catch (Exception localException1) {
      }
      try {
        ps.close();
      }
      catch (Exception localException2) {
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
      }
      catch (Exception localException4) {
      }
      try {
        ps.close();
      }
      catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6) {
      }
    }
    return username;
  }

  public static void updateUserLog(int userid, int money, int type, int isWin)
  {
    Game_caiquan bean = new Game_caiquan();
    Connection con = null;
    PreparedStatement ps = null;
    PreparedStatement ps1 = null;
    PreparedStatement ps2 = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con
        .prepareStatement("select * from game_shitou_log where user_id=?");
      ps.setInt(1, userid);
      rs = ps.executeQuery();
      if (rs.next()) {
        ps1 = con
          .prepareStatement("update game_shitou_log set time=?,wintime=wintime+?,weekmoney=weekmoney+?,money=money+? where user_id=?");
        if (type == 1)
          ps1.setInt(1, 0);
        else if (type == 2) {
          ps1.setInt(1, rs.getInt("time") + 1);
        }
        ps1.setInt(2, isWin);
        ps1.setInt(3, isWin == 1 ? money : 0);
        ps1.setInt(4, money * isWin);
        ps1.setInt(5, userid);
        ps1.executeUpdate();
      } else {
        ps2 = con
          .prepareStatement("insert into game_shitou_log(time,user_id,wintime,name,weekmoney,money) values(?,?,?,(select name from xiyou_user_role where id=?),?,?)");
        ps2.setInt(1, type - 1);
        ps2.setInt(2, userid);
        ps2.setInt(3, isWin);
        ps2.setInt(4, userid);
        ps2.setInt(5, isWin == 1 ? money : 0);
        ps2.setInt(6, money * isWin);
        ps2.executeUpdate();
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
        ps1.close();
      } catch (Exception localException3) {
      }
      try {
        ps2.close();
      } catch (Exception localException4) {
      }
      try {
        con.close();
      }
      catch (Exception localException5)
      {
      }
    }
    finally
    {
      try
      {
        rs.close();
      } catch (Exception localException6) {
      }
      try {
        ps.close();
      } catch (Exception localException7) {
      }
      try {
        ps1.close();
      } catch (Exception localException8) {
      }
      try {
        ps2.close();
      } catch (Exception localException9) {
      }
      try {
        con.close();
      }
      catch (Exception localException10)
      {
      }
    }
  }

  public static int AnswerChallengerDAO(int id, int Answer_user_id, int state)
  {
    Connection con = null;
    PreparedStatement ps = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(UPDATE_ANSWER);
      ps.setInt(1, Answer_user_id);
      ps.setInt(2, state);
      ps.setInt(3, id);
      int i = ps.executeUpdate();
      return i;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        ps.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      } catch (Exception localException6) {
      }
    }
    return 0;
  }

  public static void updateChallengerState(int id, int state, int answer_user_id)
  {
    Connection con = null;
    PreparedStatement ps = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con
        .prepareStatement("update game_shitou set state=? ,answer_user_id=? where id=?");
      ps.setInt(1, state);
      ps.setInt(2, answer_user_id);
      ps.setInt(3, id);
      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        ps.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        ps.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4)
      {
      }
    }
  }

  public static Game_caiquan getAnswerCountDAO(int user_id)
  {
    Game_caiquan bean = new Game_caiquan();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_ANSWER_COUNT);
      ps.setInt(1, user_id);
      rs = ps.executeQuery();
      while (rs.next())
        bean.setCount(rs.getInt("time"));
    }
    catch (Exception e) {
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
      } catch (Exception localException6) {
      }
    }
    return bean;
  }

  public static Game_caiquan getChallenger(int id)
  {
    Game_caiquan bean = new Game_caiquan();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_CHALLENGER_INFO);
      ps.setInt(1, id);
      rs = ps.executeQuery();
      while (rs.next()) {
        bean.setId(rs.getInt("id"));
        bean.setBet(rs.getInt("bet"));
        bean.setState(rs.getInt("state"));
        bean.setType(rs.getInt("type"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setValue(rs.getInt("value"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTime(rs.getString("creation_date"));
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
      } catch (Exception localException6) {
      }
    }
    return bean;
  }

  public static ArrayList<Game_caiquan> getChallengerItem()
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_CHALLENGER_ITEM);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setType(rs.getInt("type"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setBet(rs.getInt("bet"));
        bean.setValue(rs.getInt("value"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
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
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    }
    finally
    {
      try
      {
        rs.close();
      } catch (Exception localException3) {
      }
      try {
        ps.close();
      } catch (Exception localException4) {
      }
      try {
        con.close();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    }
    return list;
  }

  public static ArrayList<Game_caiquan> getMyChallengerItemDAO(int user_id)
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_CHALLENGER_LOG);

      ps.setInt(1, user_id);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setState(rs.getInt("state"));
        bean.setType(rs.getInt("type"));
        bean.setBet(rs.getInt("bet"));
        bean.setAnswer_user_id(rs.getInt("answer_user_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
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
      } catch (Exception localException6) {
      }
    }
    return list;
  }

  public static ArrayList<Game_caiquan> getMyAnswerItemDAO(int user_id)
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_ANSWER_LOG);
      ps.setInt(1, user_id);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setBet(rs.getInt("bet"));
        bean.setType(rs.getInt("type"));
        bean.setState(rs.getInt("state"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTime(rs.getString("creation_date"));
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
      } catch (Exception localException6) {
      }
    }
    return list;
  }

  public static ArrayList<Game_caiquan> getWinUserItem()
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_WIN_CHALLENGER_ITEM);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setWintime(rs.getInt("wintime"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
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
      } catch (Exception localException6) {
      }
    }
    return list;
  }

  public static void clearBillbord()
  {
    Connection con = null;
    PreparedStatement ps = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement("update game_shitou_log set weekmoney=0");
      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        ps.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        ps.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4)
      {
      }
    }
  }

  public static ArrayList<Game_caiquan> getFundUserItem()
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_WIN_FUND_CHALLENGER_ITEM);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setMoney(rs.getInt("weekmoney"));
        bean.setWintime(rs.getInt("wintime"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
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
      } catch (Exception localException6) {
      }
    }
    return list;
  }

  public static void addChallenger(int user_id, int bet, int value)
  {
    Connection con = null;
    PreparedStatement ps = null;
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(INSERT_CHALLENGER);
      ps.setInt(1, user_id);
      ps.setInt(2, bet);
      ps.setInt(3, value);
      ps.setInt(4, user_id);
      ps.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        ps.close();
      }
      catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        ps.close();
      }
      catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
  }

  public static void emptyWeekRecord() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("update xiyou_daxiao_record set weekrecord=0");
      pstmt.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
  }

  public static TitleBean getGambleTitle(int bet) {
    TitleBean tb = new TitleBean();
    if (bet < 1000) {
      tb.setId(40);
      tb.setTitlename("赌徒");
    } else if ((bet >= 1000) && (bet < 5000)) {
      tb.setId(41);
      tb.setTitlename("赌鬼");
    } else if ((bet >= 5000) && (bet < 10000)) {
      tb.setId(42);
      tb.setTitlename("赌豪");
    } else if ((bet >= 10000) && (bet < 20000)) {
      tb.setId(43);
      tb.setTitlename("赌痴");
    } else if ((bet >= 20000) && (bet < 30000)) {
      tb.setId(44);
      tb.setTitlename("赌怪");
    } else if ((bet >= 30000) && (bet < 50000)) {
      tb.setId(45);
      tb.setTitlename("赌狂");
    } else if ((bet >= 50000) && (bet < 100000)) {
      tb.setId(46);
      tb.setTitlename("赌魔");
    } else {
      tb.setId(47);
      tb.setTitlename("赌侠");
    }

    return tb;
  }

  public static String getShitouStr(int value) {
    if (value == 1)
      return "石头";
    if (value == 2)
      return "剪刀";
    if (value == 3)
      return "布";
    return "";
  }

  public static String getShitouStrByType(int value) {
    if (value == 1)
      return "左拳石头1";
    if (value == 2)
      return "左拳石头";
    if (value == 3)
      return "左拳剪刀";
    if (value == 4)
      return "左拳剪刀";
    if (value == 5)
      return "左拳布";
    if (value == 6)
      return "左拳布";
    if (value == 7)
      return "右拳石头";
    if (value == 8)
      return "右拳石头";
    if (value == 9)
      return "右拳剪刀";
    if (value == 10)
      return "右拳剪刀";
    if (value == 11)
      return "右拳布";
    if (value == 12)
      return "右拳布";
    return "";
  }

  public static String getShitouStrByType2(int value, int bet) {
    if (value == 1)
      return "左拳石头,赢" + bet + "金";
    if (value == 2)
      return "左拳石头,赢" + bet + "银";
    if (value == 3)
      return "左拳剪刀,赢" + bet + "金";
    if (value == 4)
      return "左拳剪刀,赢" + bet + "银";
    if (value == 5)
      return "左拳布,赢" + bet + "金";
    if (value == 6)
      return "左拳布,赢" + bet + "银";
    if (value == 7)
      return "右拳石头,赢" + bet + "金";
    if (value == 8)
      return "右拳石头,赢" + bet + "银";
    if (value == 9)
      return "右拳剪刀,赢" + bet + "金";
    if (value == 10)
      return "右拳剪刀,赢" + bet + "银";
    if (value == 11)
      return "右拳布,赢" + bet + "金";
    if (value == 12)
      return "右拳布,赢" + bet + "银";
    return "";
  }

  public static String getDaxiaoStrByType(int value) {
    if (value == 1)
      return "小";
    if (value == 2)
      return "小";
    if (value == 3)
      return "大";
    if (value == 4)
      return "大";
    if (value == 5)
      return "豹子";
    if (value == 6)
      return "豹子";
    if (value == 7)
      return "单";
    if (value == 8)
      return "单";
    if (value == 9)
      return "双";
    if (value == 10)
      return "双";
    return "";
  }

  public static String getMatchDaxiaoStrByType(int value) {
    if (value == 1)
      return "小";
    if (value == 2)
      return "大";
    if (value == 3)
      return "单";
    if (value == 4)
      return "双";
    if (value == 5)
      return "豹子";
    return "";
  }

  public static String getJuemenStrByType(int value) {
    if (value == 1)
      return "1";
    if (value == 2)
      return "1";
    if (value == 3)
      return "2";
    if (value == 4)
      return "2";
    if (value == 5)
      return "3";
    if (value == 6)
      return "3";
    if (value == 7)
      return "4";
    if (value == 8)
      return "4";
    if (value == 9)
      return "5";
    if (value == 10)
      return "5";
    if (value == 11)
      return "6";
    if (value == 12)
      return "6";
    return "";
  }

  public static ArrayList<DouquanItemBean> getDouquanItem(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement("select * from game_douquan_item  where role_id=" + 
        role_id + " order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DouquanItemBean bean = new DouquanItemBean();
        bean.setId(rs.getInt("id"));
        bean.setGame_id(rs.getInt("game_id"));
        if (rs.getInt("gold") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,赢" + 
              rs.getInt("bonus") + "金砖!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,平局!");
          if (rs.getInt("state") == 3)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,输局!");
          if (rs.getInt("state") == 0)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,未开!");
        }
        if (rs.getInt("sliver") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,赢" + 
              rs.getInt("bonus") + "银两!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,平局!");
          if (rs.getInt("state") == 3)
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,输局!");
          if (rs.getInt("state") == 0) {
            bean.setDescr("压" + 
              getShitouStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,未开!");
          }
        }
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DaxiaoItemBean> getDaxiaoItem(int role_id)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement("select * from xiyou_daxiao_item  where role_id=" + 
        role_id + " order by game_id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DaxiaoItemBean bean = new DaxiaoItemBean();

        bean.setGame_id(rs.getInt("game_id"));
        bean.setCreation_date(rs.getTimestamp("creation_date"));
        if (rs.getInt("gold") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,赢" + 
              rs.getInt("bonus") + "金砖!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,输局!");
          if (rs.getInt("state") == 0)
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("gold") + "金,未开!");
        }
        if (rs.getInt("sliver") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,赢" + 
              rs.getInt("bonus") + "银两!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,输局!");
          if (rs.getInt("state") == 0) {
            bean.setDescr("压" + 
              getDaxiaoStrByType(rs.getInt("type")) + 
              rs.getInt("sliver") + "银,未开!");
          }
        }
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DaxiaoItemBean> getMatchDaxiaoItem(int match_id, int role_id)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement("select * from game_match_item  where role_id=" + 
        role_id + " and match_id=" + match_id + " order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DaxiaoItemBean bean = new DaxiaoItemBean();

        bean.setGame_id(rs.getInt("game_id"));
        if (rs.getInt("state") == 1)
          bean.setDescr("压" + 
            getMatchDaxiaoStrByType(rs.getInt("type")) + 
            rs.getInt("bet") + ",赢" + 
            rs.getInt("bonus") + "筹码!");
        if (rs.getInt("state") == 2)
          bean.setDescr("压" + 
            getMatchDaxiaoStrByType(rs.getInt("type")) + 
            rs.getInt("bet") + "筹码,输局!");
        if (rs.getInt("state") == 0)
          bean.setDescr("压" + 
            getMatchDaxiaoStrByType(rs.getInt("type")) + 
            rs.getInt("bet") + "筹码,未开!");
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<JuemenItemBean> getJuemenItem(int role_id)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement("select * from game_juemen_item  where role_id=" + 
        role_id + " order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        JuemenItemBean bean = new JuemenItemBean();

        bean.setGame_id(rs.getInt("game_id"));
        if (rs.getInt("gold") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("gold") + "金,赢" + 
              rs.getInt("bonus") + "金砖!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("gold") + "金,输局!");
          if (rs.getInt("state") == 0)
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("gold") + "金,未开!");
        }
        if (rs.getInt("sliver") > 0) {
          if (rs.getInt("state") == 1)
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("sliver") + "银,赢" + 
              rs.getInt("bonus") + "银两!");
          if (rs.getInt("state") == 2)
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("sliver") + "银,输局!");
          if (rs.getInt("state") == 0) {
            bean.setDescr("压" + 
              getJuemenStrByType(rs.getInt("type")) + "点" + 
              rs.getInt("sliver") + "银,未开!");
          }
        }
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DouquanBean> getDouquanHistoryList()
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from game_douquan where state=1 order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DouquanBean bean = new DouquanBean();
        bean.setId(rs.getInt("id"));
        bean.setPre_zuo(rs.getInt("zuo"));
        bean.setPre_you(rs.getInt("you"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DaxiaoBean> getDaxiaoHistoryList()
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from xiyou_daxiao  where state=1 order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DaxiaoBean bean = new DaxiaoBean();
        bean.setId(rs.getInt("id"));
        bean.setPrenum1(rs.getInt("num1"));
        bean.setPrenum2(rs.getInt("num2"));
        bean.setPrenum3(rs.getInt("num3"));
        bean.setTime(rs.getString("creation_date"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DaxiaoBean> getMatchHistoryList(int matchid)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from game_match   where match_id=" + matchid + " and state=1 order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DaxiaoBean bean = new DaxiaoBean();
        bean.setId(rs.getInt("id"));
        bean.setPrenum1(rs.getInt("num1"));
        bean.setPrenum2(rs.getInt("num2"));
        bean.setPrenum3(rs.getInt("num3"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<JuemenBean> getJuemenHistoryList()
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from game_juemen  where state=1 order by id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        JuemenBean bean = new JuemenBean();
        bean.setId(rs.getInt("id"));
        bean.setNum(rs.getInt("num"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static void updateDouquanState()
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    String str = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement(SELECT_GAME_DOUQUN_STATE);
      rs = pstmt.executeQuery();
      if (rs.next())
      {
        int gold_to_sliver = 0;
        pstmt = con.prepareStatement("select * from xiyou_setting");
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          gold_to_sliver = rs2.getInt("gold_to_sliver");
        else {
          gold_to_sliver = 1000;
        }

        int zuo_shitou = 0;
        int zuo_jiandao = 0;
        int zuo_bu = 0;
        int you_shitou = 0;
        int you_jiandao = 0;
        int you_bu = 0;
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (1,2) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          zuo_shitou = rs2.getInt(1);
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (3,4) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          zuo_jiandao = rs2.getInt(1);
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (5,6) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          zuo_bu = rs2.getInt(1);
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (7,8) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          you_shitou = rs2.getInt(1);
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (9,10) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          you_jiandao = rs2.getInt(1);
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_douquan_item where type in (11,12) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          you_bu = rs2.getInt(1);
        }
        int randnum = 0;
        int zuo = 0;
        int you = 0;
        if ((zuo_shitou >= zuo_jiandao) && (zuo_shitou >= zuo_bu)) {
          if (zuo_jiandao > zuo_bu) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 1;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 2;
            if ((randnum >= 60) && (randnum < 100))
              zuo = 3;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 1;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 3;
            if ((randnum >= 60) && (randnum < 100))
              zuo = 2;
          }
        }
        if ((zuo_jiandao >= zuo_shitou) && (zuo_jiandao >= zuo_bu)) {
          if (zuo_shitou > zuo_bu) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 2;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 1;
            if ((randnum >= 60) && (randnum < 100))
              zuo = 3;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 2;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 3;
            if ((randnum >= 60) && (randnum < 100)) {
              zuo = 1;
            }
          }
        }
        if ((zuo_bu >= zuo_jiandao) && (zuo_bu >= zuo_shitou)) {
          if (zuo_jiandao > zuo_shitou) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 3;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 2;
            if ((randnum >= 60) && (randnum < 100))
              zuo = 1;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              zuo = 3;
            if ((randnum >= 25) && (randnum < 60))
              zuo = 1;
            if ((randnum >= 60) && (randnum < 100))
              zuo = 2;
          }
        }
        if ((you_shitou >= you_jiandao) && (you_shitou >= you_bu)) {
          if (you_jiandao > you_bu) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 1;
            if ((randnum >= 25) && (randnum < 60))
              you = 2;
            if ((randnum >= 60) && (randnum < 100))
              you = 3;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 1;
            if ((randnum >= 25) && (randnum < 60))
              you = 3;
            if ((randnum >= 60) && (randnum < 100))
              you = 2;
          }
        }
        if ((you_jiandao >= you_shitou) && (you_jiandao >= you_bu)) {
          if (you_shitou > you_bu) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 2;
            if ((randnum >= 25) && (randnum < 60))
              you = 1;
            if ((randnum >= 60) && (randnum < 100))
              you = 3;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 2;
            if ((randnum >= 25) && (randnum < 60))
              you = 3;
            if ((randnum >= 60) && (randnum < 100))
              you = 1;
          }
        }
        if ((you_bu >= you_jiandao) && (you_bu >= you_shitou)) {
          if (you_jiandao > you_shitou) {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 3;
            if ((randnum >= 25) && (randnum < 60))
              you = 2;
            if ((randnum >= 60) && (randnum < 100))
              you = 1;
          } else {
            randnum = new Random().nextInt(100);
            if (randnum < 25)
              you = 3;
            if ((randnum >= 25) && (randnum < 60))
              you = 1;
            if ((randnum >= 60) && (randnum < 100)) {
              you = 2;
            }

          }

        }

        pstmt = con.prepareStatement("update game_douquan set zuo=" + 
          zuo + ",you=" + you + ",state=1 where id=" + 
          rs.getInt("id"));
        pstmt.executeUpdate();
        if (zuo == 1) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (1,2)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (5,6)");
          pstmt.executeUpdate();
        }
        if (zuo == 2) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (3,4)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (1,2)");
          pstmt.executeUpdate();
        }
        if (zuo == 3) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (5,6)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (3,4)");
          pstmt.executeUpdate();
        }
        if (you == 1) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (7,8)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (11,12)");
          pstmt.executeUpdate();
        }
        if (you == 2) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (9,10)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (7,8)");
          pstmt.executeUpdate();
        }
        if (you == 3) {
          pstmt = con
            .prepareStatement("update game_douquan_item set state=2,bonus=gold+sliver where game_id=" + 
            rs.getInt("id") + " and type in (11,12)");
          pstmt.executeUpdate();
          pstmt = con
            .prepareStatement("update game_douquan_item set state=1,bonus=gold*2+sliver*2 where game_id=" + 
            rs.getInt("id") + " and type in (9,10)");
          pstmt.executeUpdate();
        }
        pstmt = con
          .prepareStatement("update game_douquan_item set state=3 where game_id=" + 
          rs.getInt("id") + " and state=0");
        pstmt.executeUpdate();

        pstmt = con
          .prepareStatement("update game_douquan_item set bonus=bonus-bonus*5/200 where game_id=" + 
          rs.getInt("id") + " and state=1 ");
        pstmt.executeUpdate();

        pstmt = con
          .prepareStatement("select * from game_douquan_item where game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();

        while (rs2.next()) {
          if (rs2.getInt("state") == 1) {
            if (rs2.getInt("gold") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("gold") + 
                "金砖,恭喜您赢了!获得" + 
                rs2.getInt("bonus") + "金砖!");
              TempLogic.userAddGold(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean tb = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus"));

                    if (tb.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), tb
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        tb.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus"));
                pstmt.setInt(3, rs2.getInt("bonus"));
                pstmt.executeUpdate();
                TitleBean tb = getGambleTitle(rs2
                  .getInt("bonus"));
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), tb.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  tb.getTitlename() + "称号");
              }

            }

            if (rs2.getInt("sliver") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("sliver") + 
                "银两,恭喜您赢了!获得" + 
                rs2.getInt("bonus") + "银两!");
              TempLogic.userAddMoney(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") / 1000 > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean titleBean = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus") / 1000);

                    if (titleBean.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), titleBean
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        titleBean.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus") / 1000);
                pstmt.setInt(3, rs2.getInt("bonus") / 1000);
                pstmt.executeUpdate();
                TitleBean tb = getGambleTitle(rs2
                  .getInt("bonus") / 1000);
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), tb.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  tb.getTitlename() + "称号");
              }
            }

          }
          else if (rs2.getInt("state") == 2) {
            if (rs2.getInt("gold") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("gold") + 
                "金砖平局,您的金砖已经退回!");
              TempLogic.userAddGold(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);
            }
            if (rs2.getInt("sliver") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("sliver") + 
                "银两平局,您的银两已经退回!");
              TempLogic.userAddMoney(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);
            }
          } else {
            if (rs2.getInt("gold") > 0)
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("gold") + "金砖,很可惜您输了");
            if (rs2.getInt("sliver") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "第" + 
                rs.getInt("id") + 
                "期庄家左拳出" + 
                getShitouStr(zuo) + 
                ",右拳出" + 
                getShitouStr(you) + 
                "!,您出" + 
                getShitouStrByType(rs2
                .getInt("type")) + "压" + 
                rs2.getInt("sliver") + 
                "银两,很可惜您输了!");
            }
          }

        }

        Calendar footcal = Calendar.getInstance();
        footcal.add(12, 10);
        SimpleDateFormat footformatter = new SimpleDateFormat(
          "yyyy-MM-dd HH:mm:ss");
        String foottime = footformatter.format(footcal.getTime());
        pstmt = con.prepareStatement(NEW_GAME_DOUQUAN);
        pstmt.setString(1, foottime);
        pstmt.executeUpdate();
      }
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
  }

  public static void insert_daxiao_record(int role_id, int money, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    int gold = 0;

    label543: 
    try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      int gold_to_sliver = 0;
      pstmt = con.prepareStatement("select * from xiyou_setting");
      rs2 = pstmt.executeQuery();
      if (rs2.next())
        gold_to_sliver = rs2.getInt("gold_to_sliver");
      else {
        gold_to_sliver = 500;
      }
      if (type == 1)
        gold = money;
      else {
        gold = money / gold_to_sliver;
      }

      pstmt = con
        .prepareStatement(SELECT_USER_DAXIAO_RECORD);
      pstmt.setInt(1, role_id);
      rs3 = pstmt.executeQuery();

      if (rs3.next()) {
        if (rs3.getInt("weekrecord") + gold > rs3.getInt("record")) {
          pstmt = con.prepareStatement(UPDATE_USER_DAXIAO_RECORD);
          pstmt.setInt(1, rs3.getInt("weekrecord") + gold);
          pstmt.setInt(2, rs3.getInt("weekrecord") + gold);
          pstmt.setInt(3, role_id);
          pstmt.executeUpdate();

          TitleBean tb2 = TitleLogic.getUserTitleByCatalog(role_id, 5);
          if (tb2 != null) {
            TitleBean tb = getGambleTitle(rs3.getInt("weekrecord") + gold);

            if (tb.getId() <= tb2.getId()) break label543;
            TitleLogic.increateUserTitle(role_id, tb.getId());
            ChatLogic.addSystemMessage(role_id, 
              "恭喜您在娱乐场更进一步,获得" + 
              tb.getTitlename() + 
              "称号");

            break label543;
          }
        } else { pstmt = con.prepareStatement(UPDATE_USER_DAXIAO_RECORD);
          pstmt.setInt(1, rs3.getInt("record"));
          pstmt.setInt(2, rs3.getInt("weekrecord") + gold);
          pstmt.setInt(3, role_id);
          pstmt.executeUpdate();

          break label543; }
      } else {
        pstmt = con.prepareStatement(INSERT_USER_DAXIAO_RECORD);
        pstmt.setInt(1, role_id);
        pstmt.setInt(2, gold);
        pstmt.setInt(3, gold);
        pstmt.executeUpdate();
        TitleBean tb = getGambleTitle(gold);
        TitleLogic.increateUserTitle(role_id, tb.getId());

        ChatLogic.addSystemMessage(role_id, "恭喜您首次在娱乐场赢钱,获得" + tb.getTitlename() + "称号");
      }
    } catch (Exception e) {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
  }

  public static void updateJuemenState() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    String str = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_STATE);
      rs = pstmt.executeQuery();
      int totalgold = 0;
      int totalsliver = 0;
      int sum_totalgold = 0;
      int sum_totalsliver = 0;
      int jiangchi_totalgold = 0;
      int jiangchi_totalsliver = 0;
      int yingli_totalgold = 0;
      int yingli_totalsliver = 0;

      if (rs.next())
      {
        int aaa = 1;
        jiangchi_totalgold = rs.getInt("totalgold");
        jiangchi_totalsliver = rs.getInt("totalsliver");

        int gold_to_sliver = 0;
        pstmt = con.prepareStatement("select * from xiyou_setting");
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          gold_to_sliver = rs2.getInt("gold_to_sliver");
        else {
          gold_to_sliver = 1000;
        }
        int dian1 = 0;
        int dian2 = 0;
        int dian3 = 0;
        int dian4 = 0;
        int dian5 = 0;
        int dian6 = 0;

        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (1,2) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian1 = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (3,4) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian2 = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (5,6) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian3 = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (7,8) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian4 = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (9,10) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian5 = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(gold)*" + 
          gold_to_sliver + 
          "+sum(sliver) from game_juemen_item where type in (11,12) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          dian6 = rs2.getInt(1);
        }

        int[] aa = { dian1, dian2, dian3, dian4, dian5, dian6 };
        int[] bb = { 1, 2, 3, 4, 5, 6 };

        for (int i = 0; i < aa.length; i++) {
          for (int j = i + 1; j < aa.length; j++) {
            if (aa[i] > aa[j]) {
              int tmp = aa[i];
              aa[i] = aa[j];
              aa[j] = tmp;

              int tmp2 = bb[i];
              bb[i] = bb[j];
              bb[j] = tmp2;
            }
          }
        }
        int num = 1;
        int randnum = new Random().nextInt(100);
        if (randnum < 10)
          num = bb[5];
        if ((randnum >= 10) && (randnum < 20))
          num = bb[4];
        if ((randnum >= 20) && (randnum < 35))
          num = bb[3];
        if ((randnum >= 35) && (randnum < 60))
          num = bb[2];
        if ((randnum >= 60) && (randnum < 85))
          num = bb[1];
        if ((randnum >= 85) && (randnum < 100)) {
          num = bb[0];
        }

        pstmt = con.prepareStatement(UPDATE_GAME_JUEMEN_STATE);
        pstmt.setInt(1, num);
        pstmt.executeUpdate();

        pstmt = con
          .prepareStatement("select sum(gold)*5,sum(sliver)*5 from game_juemen_item where type in(" + (
          num * 2 - 1) + 
          "," + 
          num * 
          2 + 
          ") and game_id=" + rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          totalgold = rs2.getInt(1);
          totalsliver = rs2.getInt(2);
        }

        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          sum_totalgold = rs2.getInt(1);
          sum_totalsliver = rs2.getInt(2);
        }

        if (totalgold > sum_totalgold)
        {
          jiangchi_totalgold = jiangchi_totalgold - (
            totalgold - sum_totalgold);
          if (jiangchi_totalgold < 0)
            jiangchi_totalgold = 0;
        } else {
          yingli_totalgold = sum_totalgold - totalgold;
        }if (totalsliver > sum_totalsliver)
        {
          jiangchi_totalsliver = jiangchi_totalsliver - (
            totalsliver - sum_totalsliver);
          if (jiangchi_totalsliver < 0)
            jiangchi_totalsliver = 0;
        } else {
          yingli_totalsliver = sum_totalsliver - totalsliver;
        }

        pstmt = con
          .prepareStatement("select * from game_juemen_item where type in(" + (
          num * 2 - 1) + 
          "," + 
          num * 
          2 + 
          ")  and game_id=" + rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        while (rs2.next()) {
          if (rs2.getInt("gold") > 0) {
            long goldbonus = jiangchi_totalgold / 33L * 
              rs2.getInt("gold") / (totalgold / 5);
            if (goldbonus > rs2.getInt("gold") * 2)
              goldbonus = rs2.getInt("gold") * 2;
            pstmt = con
              .prepareStatement("update game_juemen_item set state=1,bonus=gold*5+" + 
              goldbonus + 
              " where id=" + 
              rs2.getInt("id"));
            pstmt.executeUpdate();
          }

          if (rs2.getInt("sliver") > 0) {
            long sliverbonus = jiangchi_totalsliver / 33L * 
              rs2.getInt("sliver") / (totalsliver / 5);
            if (sliverbonus > rs2.getInt("sliver") * 2)
              sliverbonus = rs2.getInt("sliver") * 2;
            pstmt = con
              .prepareStatement("update game_juemen_item set state=1,bonus=sliver*5+" + 
              sliverbonus + 
              " where id=" + 
              rs2.getInt("id"));
            pstmt.executeUpdate();
          }
        }
        pstmt = con
          .prepareStatement("update game_juemen_item set state=2 where state=0 and game_id=" + 
          rs.getInt("id"));
        pstmt.executeUpdate();
        if (totalgold > 0)
        {
          jiangchi_totalgold = jiangchi_totalgold - 
            jiangchi_totalgold / 33;
        }jiangchi_totalgold += yingli_totalgold * 70 / 
          100;
        if (totalsliver > 0)
        {
          jiangchi_totalsliver = jiangchi_totalsliver - 
            jiangchi_totalsliver / 33;
        }
        jiangchi_totalsliver = jiangchi_totalsliver + 
          yingli_totalsliver * 70 / 100;

        int wordgold = 0;
        int wordsliver = 0;

        pstmt = con
          .prepareStatement("select sum(bonus) from game_juemen_item where state=1 and gold>0 and  game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          wordgold = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from game_juemen_item where state=1 and sliver>0 and  game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          wordsliver = rs2.getInt(1);
        }
        if ((wordgold > 200) || (wordsliver > 200000) || 
          (wordgold * 1000 + wordsliver > 200000))
        {
          ChatLogic.sendWordChat("本次娱乐场绝门开" + num + ",共赔出" + wordgold + 
            "金砖" + wordsliver + "银两!");
        }

        pstmt = con
          .prepareStatement("select * from game_juemen_item where game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        while (rs2.next()) {
          if (rs2.getInt("bonus") > 0) {
            if (rs2.getInt("gold") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "本次娱乐场绝门开" + num + ",恭喜您猜对了!获得" + 
                rs2.getInt("bonus") + "金砖");

              TempLogic.userAddGold(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean titleBean1 = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus"));

                    if (titleBean1.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), titleBean1
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        titleBean1.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus"));
                pstmt.setInt(3, rs2.getInt("bonus"));
                pstmt.executeUpdate();
                TitleBean titleBean = getGambleTitle(rs2
                  .getInt("bonus"));
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), titleBean.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  titleBean.getTitlename() + "称号");
              }
            }
            else
            {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                "本次娱乐场绝门开" + num + ",恭喜您猜对了!获得" + 
                rs2.getInt("bonus") + "银两");
              TempLogic.userAddMoney(rs2.getInt("role_id"), rs2
                .getInt("bonus"), 16, 0, 0);

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") / 1000 > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean titleBean = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus") / 1000);

                    if (titleBean.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), titleBean
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        titleBean.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus") / 1000);
                pstmt.setInt(3, rs2.getInt("bonus") / 1000);
                pstmt.executeUpdate();
                TitleBean tb = getGambleTitle(rs2
                  .getInt("bonus") / 1000);
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), tb.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  tb.getTitlename() + "称号");
              }

            }

          }
          else if (rs2.getInt("gold") > 0)
            ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
              "本次娱乐场绝门开" + 
              num + 
              ",您压" + 
              getJuemenStrByType(rs2
              .getInt("type")) + 
              "点,很可惜您猜错了!赔了" + 
              rs2.getInt("gold") + "金砖!");
          else {
            ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
              "本次娱乐场绝门开" + 
              num + 
              ",您压" + 
              getJuemenStrByType(rs2
              .getInt("type")) + 
              "点,很可惜您猜错了!赔了" + 
              rs2.getInt("sliver") + "银两!");
          }

        }

        Calendar footcal = Calendar.getInstance();
        footcal.add(12, 30);
        SimpleDateFormat footformatter = new SimpleDateFormat(
          "yyyy-MM-dd HH:mm:ss");
        String foottime = footformatter.format(footcal.getTime());
        pstmt = con
          .prepareStatement("select sum(gold)-sum(bonus) from game_juemen_item where gold>0 and game_id= " + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        int leftgold = 0;
        if ((rs2.next()) && 
          (rs2.getInt(1) > 0)) {
          leftgold = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(sliver)-sum(bonus) from game_juemen_item where sliver>0 and game_id= " + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        int leftsliver = 0;
        if ((rs2.next()) && 
          (rs2.getInt(1) > 0)) {
          leftsliver = rs2.getInt(1);
        }
        pstmt = con.prepareStatement(NEW_GAME_JUEMEN);

        pstmt.setInt(1, jiangchi_totalgold);
        pstmt.setInt(2, jiangchi_totalsliver);
        pstmt.setString(3, foottime);
        pstmt.executeUpdate();
      }
    }
    catch (Exception e)
    {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
  }

  public static void updateDaxiaoState() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;

    int end = 0;
    String endstr = new String();
    String endstr2 = new String();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_STATE);
      rs = pstmt.executeQuery();
      if (rs.next())
      {
        int gold_to_sliver = 0;
        pstmt = con.prepareStatement("select * from xiyou_setting");
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          gold_to_sliver = rs2.getInt("gold_to_sliver");
        else {
          gold_to_sliver = 1000;
        }

        int sumda = 0;
        sumda = rs.getInt("sum_da_gold") * gold_to_sliver + 
          rs.getInt("sum_da_sliver");
        int sumxiao = 0;
        sumxiao = rs.getInt("sum_xiao_gold") * gold_to_sliver + 
          rs.getInt("sum_xiao_sliver");
        int daxiaoflag = 0;
        int daxiaorand = 0;
        if (sumda > sumxiao)
        {
          daxiaorand = new Random().nextInt(1000);
          if (daxiaorand < 600)
            daxiaoflag = 1;
        } else {
          daxiaorand = new Random().nextInt(1000);
          if (daxiaorand < 400) {
            daxiaoflag = 1;
          }
        }
        int sumdan = 0;
        sumdan = rs.getInt("sum_dan_gold") * gold_to_sliver + 
          rs.getInt("sum_dan_sliver");
        int sumshuang = 0;
        sumshuang = rs.getInt("sum_shuang_gold") * gold_to_sliver + 
          rs.getInt("sum_shuang_sliver");
        int danshuangflag = 0;
        int danshuangrand = 0;
        if (sumdan > sumshuang) {
          danshuangrand = new Random().nextInt(1000);
          if (danshuangrand < 600)
            danshuangflag = 1;
        } else {
          danshuangrand = new Random().nextInt(1000);
          if (danshuangrand < 400) {
            danshuangflag = 1;
          }
        }
        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int baozirand = new Random().nextInt(300) + 1;
        if (baozirand <= 10) {
          num1 = new Random().nextInt(6) + 1;
          num2 = num1;
          num3 = num1;
        } else {
          int sumnum = 0;
          if (daxiaoflag == 1) {
            if (danshuangflag == 1)
            {
              num1 = new Random().nextInt(6) + 1;
              num2 = new Random().nextInt(6) + 1;
              num3 = new Random().nextInt(6) + 1;
              do
              {
                num1 = new Random().nextInt(6) + 1;
                num2 = new Random().nextInt(6) + 1;
                num3 = new Random().nextInt(6) + 1;
                sumnum = num1 + num2 + num3;

                if ((sumnum == 4) || (sumnum == 6) || (sumnum == 8)) break; 
              }while (sumnum != 10);
            }
            else
            {
              num1 = new Random().nextInt(6) + 1;
              num2 = new Random().nextInt(6) + 1;
              num3 = new Random().nextInt(6) + 1;
              do
              {
                num1 = new Random().nextInt(6) + 1;
                num2 = new Random().nextInt(6) + 1;
                num3 = new Random().nextInt(6) + 1;
                sumnum = num1 + num2 + num3;

                if ((sumnum == 5) || (sumnum == 7)) break;  } while (sumnum != 9);
            }

          }
          else if (danshuangflag == 1)
          {
            num1 = new Random().nextInt(6) + 1;
            num2 = new Random().nextInt(6) + 1;
            num3 = new Random().nextInt(6) + 1;
            do {
              num1 = new Random().nextInt(6) + 1;
              num2 = new Random().nextInt(6) + 1;
              num3 = new Random().nextInt(6) + 1;
              sumnum = num1 + num2 + num3;

              if ((sumnum == 12) || (sumnum == 14)) break;  } while (sumnum != 16);
          }
          else
          {
            num1 = new Random().nextInt(6) + 1;
            num2 = new Random().nextInt(6) + 1;
            num3 = new Random().nextInt(6) + 1;
            while ((sumnum != 11) && (sumnum != 13) && (sumnum != 15) && 
              (sumnum != 17)) {
              num1 = new Random().nextInt(6) + 1;
              num2 = new Random().nextInt(6) + 1;
              num3 = new Random().nextInt(6) + 1;
              sumnum = num1 + num2 + num3;
            }

          }

        }
        int num11=0;
        int num22=0;
        int num33=0;
        pstmt = con.prepareStatement("select*from xiyou_daxiao_num where id=1");
        ResultSet rs11 = null;
        rs11 = pstmt.executeQuery();
        if (rs11.next())
	       {
	          num11 = rs11.getInt("num1");
	          num22 = rs11.getInt("num2");
	          num33 = rs11.getInt("num3");
	       }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_STATE);
        pstmt.setInt(1, num11);
        pstmt.setInt(2, num22);
        pstmt.setInt(3, num33);
        pstmt.executeUpdate();
        
        
        pstmt = con.prepareStatement("update xiyou_daxiao_num set num1=?,num2=?,num3=? where id=1 ");
        pstmt.setInt(1, num1);
        pstmt.setInt(2, num2);
        pstmt.setInt(3, num3);
        pstmt.executeUpdate();
        
        num1=num11;
        num2=num22;
        num3=num33;
      

        if ((num1 == num2) && (num2 == num3)) {
          end = 1;
          endstr = "本次娱乐场猜猜猜开" + num1 + "," + num2 + "," + num3 + "豹子";
          pstmt = con
            .prepareStatement("update xiyou_daxiao_item set state=1,bonus=gold*10+sliver*10 where type in(5,6) and game_id=" + 
            rs.getInt("id"));
          pstmt.executeUpdate();
        } else if (num1 + num2 + num3 < 11) {
          end = 2;
          endstr = "本次娱乐场猜猜猜开" + num1 + "," + num2 + "," + num3 + "小";
          pstmt = con
            .prepareStatement("update xiyou_daxiao_item set state=1,bonus=gold*2+sliver*2 where type in(1,2) and game_id=" + 
            rs.getInt("id"));
          pstmt.executeUpdate();
        } else {
          endstr = "本次娱乐场猜猜猜开" + num1 + "," + num2 + "," + num3 + "大";
          pstmt = con
            .prepareStatement("update xiyou_daxiao_item set state=1,bonus=gold*2+sliver*2 where type in(3,4) and game_id=" + 
            rs.getInt("id"));
          pstmt.executeUpdate();
        }

        if ((num1 == num2) && (num2 == num3)) {
          endstr2 = "";
        }
        else if ((num1 + num2 + num3) % 2 == 1) {
          endstr2 = "单";
          pstmt = con
            .prepareStatement("update xiyou_daxiao_item set state=1,bonus=gold*2+sliver*2 where type in(7,8) and game_id=" + 
            rs.getInt("id"));
          pstmt.executeUpdate();
        } else {
          endstr2 = "双";
          pstmt = con
            .prepareStatement("update xiyou_daxiao_item set state=1,bonus=gold*2+sliver*2 where type in(9,10) and game_id=" + 
            rs.getInt("id"));
          pstmt.executeUpdate();
        }

        pstmt = con
          .prepareStatement("update xiyou_daxiao_item set state=2 where state=0 and game_id=" + 
          rs.getInt("id"));
        pstmt.executeUpdate();

        int sumsliverbonus = 0;
        int sumgoldbonus = 0;
        pstmt = con
          .prepareStatement("select sum(bonus) from xiyou_daxiao_item where sliver>0 and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          sumsliverbonus = rs2.getInt(1);
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from xiyou_daxiao_item where gold>0 and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          sumgoldbonus = rs2.getInt(1);
        }
        if ((sumsliverbonus > 200000) || (sumgoldbonus > 200) || 
          (sumsliverbonus / 1000 + sumgoldbonus > 200)) {
          ChatLogic.sendWordChat(String.valueOf(endstr) + endstr2 + ",共赔出" + 
            sumgoldbonus + "金砖" + sumsliverbonus + "银两!");
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM_BY_ID);
        pstmt.setInt(1, rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        while (rs2.next()) {
          if (rs2.getInt("state") == 1) {
            if (rs2.getInt("sliver") > 0) {
              if ((rs2.getInt("bonus") > 20) && (!FunctionSettingLogic.getHDStateFromMaster(141))) {
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), String.valueOf(endstr) + endstr2 + 
                  ",恭喜您猜对了,获得" + rs2.getInt("bonus") * 
                  950 / 1000 + "银两!");
                TempLogic.userAddMoney(rs2.getInt("role_id"), 
                  rs2.getInt("bonus") * 950 / 1000, 16, 
                  0, 0);
              } else {
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), String.valueOf(endstr) + endstr2 + 
                  ",恭喜您猜对了,获得" + rs2.getInt("bonus") + 
                  "银两!");
                TempLogic.userAddMoney(rs2.getInt("role_id"), 
                  rs2.getInt("bonus"), 16, 0, 0);
              }

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") / 1000 > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean tb = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus") / 1000);

                    if (tb.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), tb
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        tb.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus") / 1000);
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus") / 1000);
                pstmt.setInt(3, rs2.getInt("bonus") / 1000);
                pstmt.executeUpdate();
                TitleBean tb = getGambleTitle(rs2
                  .getInt("bonus") / 1000);
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), tb.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  tb.getTitlename() + "称号");
              }

            }

            if (rs2.getInt("gold") > 0) {
              if ((rs2.getInt("bonus") > 20) && (!FunctionSettingLogic.getHDStateFromMaster(141))) {
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), String.valueOf(endstr) + endstr2 + 
                  ",恭喜您猜对了,获得" + rs2.getInt("bonus") * 
                  975 / 1000 + "金砖!");
                TempLogic.userAddGold(rs2.getInt("role_id"), 
                  rs2.getInt("bonus") * 975 / 1000, 16, 
                  0, 0);
              } else {
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), String.valueOf(endstr) + endstr2 + 
                  ",恭喜您猜对了,获得" + rs2.getInt("bonus") + 
                  "金砖!");
                TempLogic.userAddGold(rs2.getInt("role_id"), 
                  rs2.getInt("bonus"), 16, 0, 0);
              }

              pstmt = con
                .prepareStatement(SELECT_USER_DAXIAO_RECORD);
              pstmt.setInt(1, rs2.getInt("role_id"));
              rs3 = pstmt.executeQuery();
              if (rs3.next())
              {
                if (rs3.getInt("weekrecord") + rs2
                  .getInt("bonus") > rs3
                  .getInt("record")) {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();

                  TitleBean tb2 = 
                    TitleLogic.getUserTitleByCatalog(rs2
                    .getInt("role_id"), 5);
                  if (tb2 != null) {
                    TitleBean tb = getGambleTitle(rs3
                      .getInt("weekrecord") + 
                      rs2.getInt("bonus"));

                    if (tb.getId() > tb2.getId()) {
                      TitleLogic.increateUserTitle(rs2
                        .getInt("role_id"), tb
                        .getId());
                      ChatLogic.addSystemMessage(rs2
                        .getInt("role_id"), 
                        "恭喜您在娱乐场更进一步,获得" + 
                        tb.getTitlename() + 
                        "称号");
                    }
                  }
                } else {
                  pstmt = con
                    .prepareStatement(UPDATE_USER_DAXIAO_RECORD);
                  pstmt.setInt(1, rs3.getInt("record"));
                  pstmt.setInt(2, rs3.getInt("weekrecord") + 
                    rs2.getInt("bonus"));
                  pstmt.setInt(3, rs2.getInt("role_id"));
                  pstmt.executeUpdate();
                }
              }
              else {
                pstmt = con
                  .prepareStatement(INSERT_USER_DAXIAO_RECORD);
                pstmt.setInt(1, rs2.getInt("role_id"));
                pstmt.setInt(2, rs2.getInt("bonus"));
                pstmt.setInt(3, rs2.getInt("bonus"));
                pstmt.executeUpdate();
                TitleBean tb = getGambleTitle(rs2
                  .getInt("bonus"));
                TitleLogic.increateUserTitle(rs2
                  .getInt("role_id"), tb.getId());
                ChatLogic.addSystemMessage(rs2
                  .getInt("role_id"), "恭喜您首次在娱乐场赢钱,获得" + 
                  tb.getTitlename() + "称号");
              }

            }

            if (rs2.getInt("role_id") > 0)
              AccomplishmentLogic.updateAccomplishment(rs2.getInt("role_id"), 27, rs.getInt("id"), 1);
          }
          else {
            if (rs2.getInt("sliver") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                String.valueOf(endstr) + endstr2 + ",很可惜您猜错了,输了" + 
                rs2.getInt("sliver") + "银两!");
            }
            if (rs2.getInt("gold") > 0) {
              ChatLogic.addSystemMessage(rs2.getInt("role_id"), 
                String.valueOf(endstr) + endstr2 + ",很可惜您猜错了,输了" + 
                rs2.getInt("gold") + "金砖!");
            }
          }

        }

        Calendar footcal = Calendar.getInstance();
        footcal.add(12, 10);
        SimpleDateFormat footformatter = new SimpleDateFormat(
          "yyyy-MM-dd HH:mm:ss");
        String foottime = footformatter.format(footcal.getTime());
        pstmt = con.prepareStatement(NEW_GAME_DAXIAO);
        pstmt.setString(1, foottime);
        pstmt.executeUpdate();
      }
    }
    catch (Exception e)
    {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
  }

  public static void updateMatchDaxiaoState() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    ResultSet rs4 = null;

    MatchBean mb = null;
    int end = 0;
    String endstr = new String();
    String endstr2 = new String();
    int num1 = 0;
    int num2 = 0;
    int num3 = 0;

    label2416: 
    try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      mb = GameLogic.getMatchTime();

      if (mb != null) {
        Calendar footcal = Calendar.getInstance();
        SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String foottime = footformatter.format(footcal.getTime());
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = df.parse(foottime);
        Date now = df.parse(mb.getStarttime());
        long l = now.getTime() - date.getTime();
        long day = l / 86400000L;
        long hour = l / 3600000L - day * 24L;
        long min = l / 60000L - day * 24L * 60L - hour * 60L;
        long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
        hour += day * 24L;

        if ((hour >= 1L) || (min >= 1L) || (s >= 10L)) {
          break label2416;
        }
        pstmt = con.prepareStatement("select * from game_match where match_id=" + mb.getMatch_id() + " order by id desc");
        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement("select * from  game_match where state=0 and now() > creation_date");
          rs2 = pstmt.executeQuery();

          if (rs2.next()) {
            num1 = new Random().nextInt(6) + 1;
            num2 = new Random().nextInt(6) + 1;
            num3 = new Random().nextInt(6) + 1;
            pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_STATE);
            pstmt.setInt(1, num1);
            pstmt.setInt(2, num2);
            pstmt.setInt(3, num3);
            pstmt.executeUpdate();

            if ((num1 == num2) && (num2 == num3))
            {
              pstmt = con
                .prepareStatement("update game_match_item set state=1,bonus=bet*10-bet/2 where type=5 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
              pstmt.executeUpdate();
            } else if (num1 + num2 + num3 < 11)
            {
              pstmt = con
                .prepareStatement("update game_match_item set state=1,bonus=bet*2-bet*5/100 where type=1 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());

              pstmt.executeUpdate();
            }
            else {
              pstmt = con
                .prepareStatement("update game_match_item set state=1,bonus=bet*2-bet*5/100 where type=2 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
              pstmt.executeUpdate();
            }

            if ((num1 != num2) || (num2 != num3))
            {
              if ((num1 + num2 + num3) % 2 == 1)
              {
                pstmt = con
                  .prepareStatement("update game_match_item set state=1,bonus=bet*2-bet*5/100 where type=3 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
                pstmt.executeUpdate();
              }
              else
              {
                pstmt = con
                  .prepareStatement("update game_match_item set state=1,bonus=bet*2-bet*5/100 where type=4 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
                pstmt.executeUpdate();
              }
            }
            pstmt = con.prepareStatement("update game_match_item set state=2 where state=0 and game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
            pstmt.executeUpdate();

            pstmt = con.prepareStatement("select role_id,bonus from game_match_item where game_id=" + rs2.getInt(1) + " and match_id=" + mb.getMatch_id());
            rs3 = pstmt.executeQuery();
            while (rs3.next()) {
              pstmt = con.prepareStatement("update match_role_log set point=point+" + rs3.getInt(2) + " where role_id=" + rs3.getInt(1) + " and match_id=" + mb.getMatch_id());
              pstmt.executeUpdate();
            }

            if (rs2.getInt(1) == 30) {
              pstmt = con.prepareStatement("update game_match_main set state=1 where state=0");
              pstmt.executeUpdate();

              String ur_name = "";
              pstmt = con.prepareStatement("select * from match_role_log where time>9 and match_id=" + mb.getMatch_id() + " order by point desc");
              rs4 = pstmt.executeQuery();
              String str1 = new String("");
              str1 = "第" + mb.getMatch_id() + "届赌神大赛圆满结束,";
              if (rs4.next()) {
                ur_name = RoleLogic.getRoleName(rs4.getInt("role_id"));

                TempLogic.userAddMoney(rs4.getInt("role_id"), 800000, 117, 1, 1);
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "恭喜您在第" + mb.getMatch_id() + "届赌神大赛中获得冠军,得到800000银两奖励,您真是西游的赌坛英雄!");
                str1 = String.valueOf(str1) + "恭喜" + ur_name + "获得冠军得到800000银两奖励,";
              }
              if (rs4.next()) {
                ur_name = RoleLogic.getRoleName(rs4.getInt("role_id"));
                TempLogic.userAddMoney(rs4.getInt("role_id"), 500000, 117, 1, 1);
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "恭喜您在第" + mb.getMatch_id() + "届赌神大赛中获得亚军,得到500000银两奖励,您真是西游的赌坛强人!");
                str1 = String.valueOf(str1) + ur_name + "获得亚军得到500000银两奖励,";
              }

              if (rs4.next()) {
                ur_name = RoleLogic.getRoleName(rs4.getInt("role_id"));
                TempLogic.userAddMoney(rs4.getInt("role_id"), 300000, 117, 1, 1);
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "恭喜您在第" + mb.getMatch_id() + "届赌神大赛中获得季军,得到300000银两奖励,您真是西游的赌坛高手!");
                str1 = String.valueOf(str1) + ur_name + "获得季军得到300000银两奖励!";
              }
              pstmt = con.prepareStatement("select * from match_role_log where time>9 and match_id=" + mb.getMatch_id() + " order by point desc limit 3,10");
              rs4 = pstmt.executeQuery();
              int count = 4;
              String str2 = new String("");
              str2 = "恭喜";
              while (rs4.next()) {
                TempLogic.userAddMoney(rs4.getInt("role_id"), 100000, 117, 1, 1);
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "恭喜您在第" + mb.getMatch_id() + "届赌神大赛中获得第" + count + "名,得到100000银两奖励,请您再接再厉!");
                count++;
                ur_name = RoleLogic.getRoleName(rs4.getInt("role_id"));
                str2 = String.valueOf(str2) + ur_name + ",";
              }
              str2 = String.valueOf(str2) + "获得4到13名,分别获得100000银两!";

              pstmt = con.prepareStatement("select * from match_role_log where time>9 and match_id=" + mb.getMatch_id() + " order by point desc limit 13,20");
              rs4 = pstmt.executeQuery();
              String str3 = new String("");
              str3 = "恭喜";
              while (rs4.next()) {
                TempLogic.userAddMoney(rs4.getInt("role_id"), 50000, 117, 1, 1);
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "恭喜您在第" + mb.getMatch_id() + "届赌神大赛中获得鼓励奖,得到50000银两奖励,下次一定再来参赛哦!");
                ur_name = RoleLogic.getRoleName(rs4.getInt("role_id"));
                str3 = String.valueOf(str3) + ur_name + ",";
              }
              str3 = String.valueOf(str3) + "获得14到33名,分别获得鼓励奖50000银两!";
              ChatLogic.sendWordChat(str3);
              ChatLogic.sendWordChat(str2);
              ChatLogic.sendWordChat(str1);
              pstmt = con.prepareStatement("select * from match_role_log where time>9 and match_id=" + mb.getMatch_id() + " order by point desc limit 33,10000");
              rs4 = pstmt.executeQuery();
              while (rs4.next()) {
                User.increateRoleExp(rs4.getInt("role_id"), rs4.getInt("point"));
                Session ses = Session.getSession(rs4.getInt("role_id"));
                if (ses != null) {
                  String sid = ses.getSid();
                  User.setCacheExp(sid, User.getExp(sid) + rs4.getInt("point"));
                }
                ChatLogic.addSystemMessage(rs4.getInt("role_id"), "您在第" + mb.getMatch_id() + "届赌神大赛中参与活动达到10局,剩余筹码转换为" + rs4.getInt("point") + "经验奖励给您,下次一定再来参赛哦!");
              }

              footcal.add(10, 168);
              String nextstarttime = footformatter.format(footcal.getTime());
              String nextendtime = footformatter.format(footcal.getTime());
              nextstarttime = String.valueOf(nextstarttime.substring(0, 10)) + " 21:00:00";
              nextendtime = String.valueOf(nextendtime.substring(0, 10)) + " 22:00:00";
              pstmt = con.prepareStatement("insert into game_match_main(starttime,endtime) values('" + nextstarttime + "','" + nextendtime + "')");
              pstmt.executeUpdate();
              break label2416;
            }footcal.add(12, 2);
            String nexttime = footformatter.format(footcal.getTime());
            pstmt = con.prepareStatement("insert into game_match(id,match_id,creation_date) values(" + (rs2.getInt(1) + 1) + "," + mb.getMatch_id() + ",'" + nexttime + "')");
            pstmt.executeUpdate();

            break label2416;
          }
        } else { footcal.add(12, 2);
          String firsttime = footformatter.format(footcal.getTime());
          pstmt = con.prepareStatement("insert into game_match(id,match_id,creation_date) values(1," + mb.getMatch_id() + ",'" + firsttime + "')");
          pstmt.executeUpdate();
        }
      }

    }
    catch (Exception e)
    {
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
  }

  public static DouquanBean getDouquanState(int site_id, int user_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    DouquanBean db = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_STATE);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        db = new DouquanBean();
        db.setId(rs.getInt("id"));
        db.setTime(rs.getString("creation_date"));
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=1 or type=2) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setZuo_shitou_gold(rs2.getInt(1));
          db.setZuo_shitou_sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=3 or type=4) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setZuo_jiandao_gold(rs2.getInt(1));
          db.setZuo_jiandao_sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=5 or type=6) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setZuo_bu_gold(rs2.getInt(1));
          db.setZuo_bu_sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=7 or type=8) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setYou_shitou_gold(rs2.getInt(1));
          db.setYou_shitou_sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=9 or type=10) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setYou_jiandao_gold(rs2.getInt(1));
          db.setYou_jiandao_sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_douquan_item where (type=11 or type=12) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setYou_bu_gold(rs2.getInt(1));
          db.setYou_bu_sliver(rs2.getInt(2));
        }

        pstmt = con
          .prepareStatement("select * from game_douquan where id=" + (
          rs.getInt("id") - 1));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setPre_zuo(rs2.getInt("zuo"));
          db.setPre_you(rs2.getInt("you"));
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from game_douquan_item where gold>0  and state=1 and  game_id=" + (
          rs.getInt("id") - 1));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setPresum_gold(rs2.getInt(1));
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from game_douquan_item where sliver>0 and state=1 and game_id=" + (
          rs.getInt("id") - 1));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setPresum_sliver(rs2.getInt(1));
        }

        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =1 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(1);
          db.setRole_zuo_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =2 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(1);
          db.setRole_zuo_bet_sliver(rs2.getInt("sliver"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =3 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(2);
          db.setRole_zuo_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =4 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(2);
          db.setRole_zuo_bet_sliver(rs2.getInt("sliver"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =5 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(3);
          db.setRole_zuo_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =6 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_zuo_type(3);
          db.setRole_zuo_bet_sliver(rs2.getInt("sliver"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =7 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(1);
          db.setRole_you_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =8 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(1);
          db.setRole_you_bet_sliver(rs2.getInt("sliver"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =9 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(2);
          db.setRole_you_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =10 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(2);
          db.setRole_you_bet_sliver(rs2.getInt("sliver"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =11 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(3);
          db.setRole_you_bet_gold(rs2.getInt("gold"));
        }
        pstmt = con
          .prepareStatement("select * from game_douquan_item  where type =12 and game_id=" + 
          rs.getInt("id") + " and role_id=" + user_id);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setRole_you_type(3);
          db.setRole_you_bet_sliver(rs2.getInt("sliver"));
        }
      }
      return db;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      } catch (Exception localException6) {
      }
    }
    return null;
  }

  public static DaxiaoBean getDaxiaoState(int site_id)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;

    DaxiaoBean db = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement(SELECT_GAME_DAXIAO);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        db = new DaxiaoBean();
        db.setId(rs.getInt("id"));
        db.setTime(rs.getString("creation_date"));
        db.setState(rs.getInt("state"));
        db.setSumdasliver(rs.getInt("sum_da_sliver"));
        db.setSumdagold(rs.getInt("sum_da_gold"));
        db.setSumxiaosliver(rs.getInt("sum_xiao_sliver"));
        db.setSumxiaogold(rs.getInt("sum_xiao_gold"));
        db.setSumbaozisliver(rs.getInt("sum_baozi_sliver"));
        db.setSumbaozigold(rs.getInt("sum_baozi_gold"));
        db.setSumdangold(rs.getInt("sum_dan_gold"));
        db.setSumdansliver(rs.getInt("sum_dan_sliver"));
        db.setSumshuanggold(rs.getInt("sum_shuang_gold"));
        db.setSumshuangsliver(rs.getInt("sum_shuang_sliver"));
        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_PRE_STATE);
        rs2 = pstmt.executeQuery();
        int preid = 0;
        if (rs2.next()) {
          preid = rs2.getInt("id");
          db.setPrenum1(rs2.getInt("num1"));
          db.setPrenum2(rs2.getInt("num2"));
          db.setPrenum3(rs2.getInt("num3"));
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from xiyou_daxiao_item where gold>0 and game_id=" + 
          preid);
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          db.setPresumgold(rs2.getInt(1));
        pstmt = con
          .prepareStatement("select sum(bonus) from xiyou_daxiao_item where sliver>0 and game_id=" + 
          preid);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          db.setPresumsliver(rs2.getInt(1));
        }
        return db;
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close();
    }
    catch (Exception localException8) {
    }
    return null;
  }

  public static DaxiaoBean getMatchDaxiaoState() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;

    DaxiaoBean db = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        db = new DaxiaoBean();
        db.setId(rs.getInt("id"));
        db.setTime(rs.getString("creation_date"));
        db.setState(rs.getInt("state"));
        db.setSumdagold(rs.getInt("sum_da"));
        db.setSumxiaogold(rs.getInt("sum_xiao"));
        db.setSumbaozigold(rs.getInt("sum_baozi"));
        db.setSumdangold(rs.getInt("sum_dan"));
        db.setSumshuanggold(rs.getInt("sum_shuang"));
        db.setSumbaozisliver(rs.getInt("match_id"));
        pstmt = con.prepareStatement("select * from  game_match where state=1 and match_id=" + rs.getInt("match_id") + " order by id   desc");
        rs2 = pstmt.executeQuery();
        int preid = 0;
        if (rs2.next()) {
          preid = rs2.getInt("id");
          db.setPrenum1(rs2.getInt("num1"));
          db.setPrenum2(rs2.getInt("num2"));
          db.setPrenum3(rs2.getInt("num3"));
        }
        pstmt = con
          .prepareStatement("select sum(bonus) from game_match_item  where bet>0 and game_id= " + 
          preid + " and match_id=" + rs.getInt("match_id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          db.setPresumgold(rs2.getInt(1));
        return db;
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close();
    }
    catch (Exception localException8) {
    }
    return null;
  }

  public static MatchBean getMatchState(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    int matchid = 0;
    int point = 0;
    MatchBean mb = null;
    try {
      mb = new MatchBean();
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_match_main where state=0 order by id desc");
      rs = pstmt.executeQuery();
      if (rs.next()) {
        matchid = rs.getInt("id");
        mb.setMatch_id(rs.getInt("id"));
        mb.setStarttime(rs.getString("starttime"));
        mb.setEndtime(rs.getString("endtime"));
      }
      pstmt = con.prepareStatement("select * from match_role_log where match_id=" + matchid + " and role_id=" + role_id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        mb.setPoint(rs.getInt("point"));
        point = rs.getInt("point");
      } else {
        pstmt = con.prepareStatement(NEW_MATCH_ROLE);
        pstmt.setInt(1, matchid);
        pstmt.setInt(2, role_id);
        pstmt.executeUpdate();
        mb.setPoint(5000);
        point = 5000;
      }
      pstmt = con.prepareStatement("select count(*) from match_role_log where point>" + point + " and match_id=" + matchid);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        mb.setRate(rs.getInt(1));
      }
      return mb;
    }
    catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      } catch (Exception localException6) {
      }
    }
    return null;
  }

  public static MatchBean getMatchTime() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    MatchBean mb = null;
    try {
      mb = new MatchBean();
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_match_main where state=0 order by id desc");
      rs = pstmt.executeQuery();
      if (rs.next()) {
        mb.setMatch_id(rs.getInt("id"));
        mb.setStarttime(rs.getString("starttime"));
        mb.setEndtime(rs.getString("endtime"));
      }
      return mb;
    }
    catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      } catch (Exception localException6) {
      }
    }
    return null;
  }

  public static String getMatchTimeStr() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    Boolean flag = Boolean.valueOf(false);
    String timestr = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_match_main where state=0 order by id desc");
      rs = pstmt.executeQuery();
      if (rs.next()) {
        timestr = rs.getString("starttime");
      }

      return timestr;
    }
    catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      } catch (Exception localException6) {
      }
    }
    return null;
  }

  public static JuemenBean getJuemenState(int site_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;

    JuemenBean jb = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement(SELECT_GAME_JUEMEN);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        jb = new JuemenBean();
        jb.setId(rs.getInt("id"));
        jb.setTotalgold(rs.getInt("totalgold"));
        jb.setTotalsliver(rs.getInt("totalsliver"));
        jb.setTime(rs.getString("creation_date"));
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=1 or type=2)  and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum1gold(rs2.getInt(1));
          jb.setSum1sliver(rs2.getInt(2));
        }

        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=3 or type=4) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum2gold(rs2.getInt(1));
          jb.setSum2sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=5 or type=6) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum3gold(rs2.getInt(1));
          jb.setSum3sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=7 or type=8) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum4gold(rs2.getInt(1));
          jb.setSum4sliver(rs2.getInt(2));
        }
        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=9 or type=10) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum5gold(rs2.getInt(1));
          jb.setSum5sliver(rs2.getInt(2));
        }

        pstmt = con
          .prepareStatement("select sum(gold),sum(sliver) from game_juemen_item where (type=11 or type=12) and game_id=" + 
          rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setSum6gold(rs2.getInt(1));
          jb.setSum6sliver(rs2.getInt(2));
        }

        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_PRE_STATE);
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          jb.setPrenum(rs2.getInt("num"));
          pstmt = con
            .prepareStatement("select sum(bonus) from game_juemen_item where gold>0 and  game_id=" + 
            rs2.getInt("id"));
          rs3 = pstmt.executeQuery();
          if (rs3.next())
            jb.setPresumgold(rs3.getInt(1));
          pstmt = con
            .prepareStatement("select sum(bonus) from game_juemen_item where sliver>0 and  game_id=" + 
            rs2.getInt("id"));
          rs3 = pstmt.executeQuery();
          if (rs3.next()) {
            jb.setPresumsliver(rs3.getInt(1));
          }
        }
        return jb;
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close();
    }
    catch (Exception localException8) {
    }
    return null;
  }

  public static int getTempleState(int user_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from xiyou_player_exp_mul where role_id=" + 
        user_id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        if (rs.getInt("temple") == 1) {
          return 1;
        }
        pstmt = con
          .prepareStatement("update xiyou_player_exp_mul set temple=1 where role_id=" + 
          user_id);
        pstmt.executeUpdate();
      }
      else
      {
        pstmt = con.prepareStatement(NEW_TEMPLE_USER);
        pstmt.setInt(1, user_id);
        pstmt.executeUpdate();
      }

      return 0;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException7) {
      }
      try {
        con.close();
      } catch (Exception localException8) {
      }
    }
    return 1;
  }

  public static int getTempleBlessState(int user_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from xiyou_player_exp_mul where role_id=" + 
        user_id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        if (rs.getInt("bless") == 1) {
          return 1;
        }
        pstmt = con
          .prepareStatement("update xiyou_player_exp_mul set bless=1 where role_id=" + 
          user_id);
        pstmt.executeUpdate();
      }
      else
      {
        pstmt = con.prepareStatement(NEW_BLESS_USER);
        pstmt.setInt(1, user_id);
        pstmt.executeUpdate();
      }

      return 0;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException7) {
      }
      try {
        con.close();
      } catch (Exception localException8) {
      }
    }
    return 1;
  }

  public static String buyDaxiao(int user_id, int site_id, int type, int bet) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    String retstr = new String();
    DaxiaoBean db = getDaxiaoState(site_id);
    if (db == null) {
      return "压注错误!";
    }
    if (bet < 1) {
      return "压注错误!";
    }

    Session ses = Session.getSession(user_id);
    if (ses == null) {
      return "压注错误!";
    }
    if (ses.getAttribute("LAST_BUY_DAXIAO") != null) {
      long time = ((Long)ses.getAttribute("LAST_BUY_DAXIAO")).longValue();
      if (System.currentTimeMillis() - time < 3000L) {
        return "操作太快!";
      }
    }
    ses.setAttribute("LAST_BUY_DAXIAO", Long.valueOf(System.currentTimeMillis()));
    try
    {
      int betlimit = 100;

      if (SanGuoUtil.isTK())
      {
        betlimit = 1000;
      }
      boolean had_bet = false;
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      String str1;
      if (type == 1) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买小不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买小不能超过" + betlimit + "金砖!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_XIAO_GOLD);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压小" + bet + "金砖成功,祝您好运!";
      }

      if (type == 2) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买小不能超过100000银两!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买小不能超过100000银两!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的银两不够压注了!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_XIAO_SLIVER);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压小" + bet + "银两成功,祝您好运!";
      }

      if (type == 3) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买大不能超过" + betlimit + "金砖!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买大不能超过" + betlimit + "金砖!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_DA_GOLD);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压大" + bet + "金砖成功,祝您好运!";
      }

      if (type == 4) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买大不能超过100000银两!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买大不能超过100000银两!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的银两不够压注了!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_DA_SLIVER);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压大" + bet + "银两成功,祝您好运!";
      }

      if (type == 5) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买豹子不能超过" + betlimit + "金砖!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买豹子不能超过" + betlimit + "金砖!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_BAOZI_GOLD);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压豹子" + bet + "金砖成功,祝您好运!";
      }

      if (type == 6) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买豹子不能超过100000银两!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买大不能超过100000银两!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的银两不够压注了!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_BAOZI_SLIVER);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();

        retstr = "您压豹子" + bet + "银两成功,祝您好运!";
      }

      if (type == 7) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买单不能超过" + betlimit + "金砖!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买单不能超过" + betlimit + "金砖!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_DAN_GOLD);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压单" + bet + "金砖成功,祝您好运!";
      }

      if (type == 8) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买单不能超过100000银两!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买单不能超过100000银两!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的银两不够压注了!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_DAN_SLIVER);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压单" + bet + "银两成功,祝您好运!";
      }

      if (type == 9) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买双不能超过" + betlimit + "金砖!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买双不能超过" + betlimit + "金砖!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_SHUANG_GOLD);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压双" + bet + "金砖成功,祝您好运!";
      }

      if (type == 10) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买双不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买双不能超过100000银两!";
          }
          had_bet = true;
        }
        if (TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0) != 1) {
          return "您的银两不够压注了!";
        }
        if (had_bet) {
          pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DAXIAO_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_GAME_DAXIAO_SHUANG_SLIVER);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        retstr = "您压双" + bet + "银两成功,祝您好运!";
      }

      return retstr;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException85) {
      }
      try {
        con.close();
      } catch (Exception localException86) {
      }
    }
    return retstr;
  }

  public static String buyMatchDaxiao(int user_id, int type, int bet) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    String retstr = new String();
    DaxiaoBean db = getMatchDaxiaoState();
    int match_id = 0;
    int point = 0;
    int game_id = 0;
    if (db == null)
      return "压注错误!";
    if (bet < 1) {
      return "压注错误!";
    }
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from match_role_log where role_id=" + user_id + " and match_id=" + db.getSumbaozisliver());
      rs = pstmt.executeQuery();
      if (rs.next())
        point = rs.getInt("point");
      else {
        return "您没有筹码压注错误!";
      }
      if (bet > point) {
        return "您没有这么多筹码可以压注!";
      }
      if (bet < 500) {
        return "您最少压注500筹码!";
      }

      if (type == 1)
      {
        pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO_ITEM);
        pstmt.setInt(1, db.getSumbaozisliver());
        pstmt.setInt(2, db.getId());
        pstmt.setInt(3, user_id);
        pstmt.setInt(4, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, db.getSumbaozisliver());
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, db.getSumbaozisliver());
          pstmt.setInt(2, db.getId());
          pstmt.setInt(3, user_id);
          pstmt.setInt(4, type);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_XIAO);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update match_role_log set time=time+1,point=point-" + bet + " where match_id=" + db.getSumbaozisliver() + " and role_id=" + user_id);
        pstmt.executeUpdate();

        retstr = "您压小" + bet + "筹码成功,祝您好运!";
      }

      if (type == 2) {
        pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO_ITEM);
        pstmt.setInt(1, db.getSumbaozisliver());
        pstmt.setInt(2, db.getId());
        pstmt.setInt(3, user_id);
        pstmt.setInt(4, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, db.getSumbaozisliver());
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, db.getSumbaozisliver());
          pstmt.setInt(2, db.getId());
          pstmt.setInt(3, user_id);
          pstmt.setInt(4, type);
          pstmt.setInt(5, bet);

          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_DA);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update match_role_log set time=time+1,point=point-" + bet + " where match_id=" + db.getSumbaozisliver() + " and role_id=" + user_id);
        pstmt.executeUpdate();
        retstr = "您压大" + bet + "筹码成功,祝您好运!";
      }
      if (type == 5) {
        pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO_ITEM);
        pstmt.setInt(1, db.getSumbaozisliver());
        pstmt.setInt(2, db.getId());
        pstmt.setInt(3, user_id);
        pstmt.setInt(4, type);

        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, db.getSumbaozisliver());
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, db.getSumbaozisliver());
          pstmt.setInt(2, db.getId());
          pstmt.setInt(3, user_id);
          pstmt.setInt(4, type);
          pstmt.setInt(5, bet);

          pstmt.executeUpdate();
        }

        pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_BAOZI);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update match_role_log set time=time+1,point=point-" + bet + " where match_id=" + db.getSumbaozisliver() + " and role_id=" + user_id);
        pstmt.executeUpdate();
        retstr = "您压豹子" + bet + "筹码成功,祝您好运!";
      }

      if (type == 3) {
        pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO_ITEM);
        pstmt.setInt(1, db.getSumbaozisliver());
        pstmt.setInt(2, db.getId());
        pstmt.setInt(3, user_id);
        pstmt.setInt(4, type);

        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, db.getSumbaozisliver());
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, db.getSumbaozisliver());
          pstmt.setInt(2, db.getId());
          pstmt.setInt(3, user_id);
          pstmt.setInt(4, type);
          pstmt.setInt(5, bet);

          pstmt.executeUpdate();
        }
        pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_DAN);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update match_role_log set time=time+1,point=point-" + bet + " where match_id=" + db.getSumbaozisliver() + " and role_id=" + user_id);
        pstmt.executeUpdate();
        retstr = "您压单" + bet + "筹码成功,祝您好运!";
      }
      if (type == 4) {
        pstmt = con.prepareStatement(SELECT_MATCH_DAXIAO_ITEM);
        pstmt.setInt(1, db.getSumbaozisliver());
        pstmt.setInt(2, db.getId());
        pstmt.setInt(3, user_id);
        pstmt.setInt(4, type);

        rs = pstmt.executeQuery();
        if (rs.next()) {
          pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, db.getSumbaozisliver());
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_MATCH_DAXIAO_ITEM);
          pstmt.setInt(1, db.getSumbaozisliver());
          pstmt.setInt(2, db.getId());
          pstmt.setInt(3, user_id);
          pstmt.setInt(4, type);
          pstmt.setInt(5, bet);

          pstmt.executeUpdate();
        }

        pstmt = con.prepareStatement(UPDATE_MATCH_DAXIAO_SHUANG);
        pstmt.setInt(1, bet);
        pstmt.setInt(2, db.getId());
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update match_role_log set time=time+1,point=point-" + bet + " where match_id=" + db.getSumbaozisliver() + " and role_id=" + user_id);
        pstmt.executeUpdate();
        retstr = "您压双" + bet + "筹码成功,祝您好运!";
      }

      return retstr;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException11) {
      }
      try {
        con.close();
      } catch (Exception localException12) {
      }
    }
    return retstr;
  }

  public static String buyJuemen(int user_id, int site_id, int type, int bet) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    String retstr = new String();
    JuemenBean jb = getJuemenState(site_id);
    if (jb == null) {
      return "压注错误!";
    }
    if (bet < 1) {
      return "压注错误!";
    }
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      int betlimit = 100;

      if (SanGuoUtil.isTK())
        betlimit = 1000;
      String str1;
      if (type == 1) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买1点不能超过" + betlimit + "金砖!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买1点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压1点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 2) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买1点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买1点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压1点" + bet + "银两成功,祝您好运!";
      }

      if (type == 3) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买2点不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买2点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压2点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 4) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买2点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买2点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压2点" + bet + "银两成功,祝您好运!";
      }

      if (type == 5) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买3点不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买3点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压3点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 6) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买3点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买3点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压3点" + bet + "银两成功,祝您好运!";
      }

      if (type == 7) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买4点不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买4点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压4点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 8) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买4点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买4点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压4点" + bet + "银两成功,祝您好运!";
      }

      if (type == 9) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买5点不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买5点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压5点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 10) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买5点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买5点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压5点" + bet + "银两成功,祝您好运!";
      }

      if (type == 11) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > betlimit) {
          return "您在一局中买6点不能超过" + betlimit + "金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > betlimit) {
            return "您在一局中买6点不能超过" + betlimit + "金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }

        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压6点" + bet + "金砖成功,祝您好运!";
      }

      if (type == 12) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中买6点不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_JUEMEN_ITEM);
        pstmt.setInt(1, jb.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中买6点不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_JUEMEN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, jb.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_JUEMEN_ITEM);
          pstmt.setInt(1, jb.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压6点" + bet + "银两成功,祝您好运!";
      }

      return retstr;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException77) {
      }
      try {
        con.close();
      } catch (Exception localException78) {
      }
    }
    return retstr;
  }

  public static String buyDouquan(int user_id, int site_id, int type, int bet) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    String retstr = new String();
    DouquanBean db = getDouquanState(site_id, user_id);
    if (db == null)
      return "压注错误!";
    String str1 = new String();
    String str2 = new String();

    if (db.getRole_zuo_type() == 1)
      str1 = "石头";
    if (db.getRole_zuo_type() == 2)
      str1 = "剪刀";
    if (db.getRole_zuo_type() == 3)
      str1 = "布";
    if (db.getRole_you_type() == 1)
      str2 = "石头";
    if (db.getRole_you_type() == 2)
      str2 = "剪刀";
    if (db.getRole_you_type() == 3)
      str2 = "布";
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
    
      if (type == 1) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if ((db.getRole_zuo_type() != 1) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压石头了!";
        }
        if (bet > 100) {
          return "您在一局中压左拳石头不能超过100金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压左拳石头不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳石头" + bet + "金砖成功,祝您好运!";
      }

      if (type == 2) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if ((db.getRole_zuo_type() != 1) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压石头了!";
        }

        if (bet > 100000) {
          return "您在一局中压左拳石头不能超过100000银两!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压左拳石头不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳石头" + bet + "银两成功,祝您好运!";
      }

      if (type == 3) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > 100) {
          return "您在一局中压左拳剪刀不能超过100金砖!";
        }
        if ((db.getRole_zuo_type() != 2) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压剪刀了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压左拳剪刀不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳剪刀" + bet + "金砖成功,祝您好运!";
      }

      if (type == 4) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中压左拳剪刀不能超过100000银两!";
        }
        if ((db.getRole_zuo_type() != 2) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压剪刀了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压左拳剪刀不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳剪刀" + bet + "银两成功,祝您好运!";
      }

      if (type == 5) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > 100) {
          return "您在一局中压左拳布不能超过100金砖!";
        }
        if ((db.getRole_zuo_type() != 3) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压布了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压左拳布不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳布" + bet + "金砖成功,祝您好运!";
      }

      if (type == 6) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中压左拳布不能超过100000银两!";
        }
        if ((db.getRole_zuo_type() != 3) && (db.getRole_zuo_type() != 0)) {
          return "您在这局中压左拳已经压" + str1 + "了,不能再压布了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压左拳布不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压左拳布" + bet + "银两成功,祝您好运!";
      }

      if (type == 7) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > 100) {
          return "您在一局中压右拳石头不能超过100金砖!";
        }
        if ((db.getRole_you_type() != 1) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压石头了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压右拳石头不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳石头" + bet + "金砖成功,祝您好运!";
      }

      if (type == 8) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中压右拳石头不能超过100000银两!";
        }
        if ((db.getRole_you_type() != 1) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压石头了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压右拳石头不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳石头" + bet + "银两成功,祝您好运!";
      }

      if (type == 9) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if (bet > 100) {
          return "您在一局中压右拳剪刀不能超过100金砖!";
        }
        if ((db.getRole_you_type() != 2) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压剪刀了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压右拳剪刀不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳剪刀" + bet + "金砖成功,祝您好运!";
      }

      if (type == 10) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中压右拳剪刀不能超过100000银两!";
        }
        if ((db.getRole_you_type() != 2) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压剪刀了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压右拳剪刀不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳剪刀" + bet + "银两成功,祝您好运!";
      }

      if (type == 11) {
        if (TempLogic.getUserGold(user_id) < bet) {
          return "您的金砖不够压注了,您可以在各地钱庄充值换取金砖!";
        }
        if ((db.getRole_you_type() != 3) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压布了!";
        }

        if (bet > 100) {
          return "您在一局中压右拳布不能超过100金砖!";
        }
        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("gold") + bet > 100) {
            return "您在一局中压右拳布不能超过100金砖!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, 0);
          pstmt.setInt(2, bet);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, 0);
          pstmt.setInt(5, bet);
          pstmt.executeUpdate();
        }
        TempLogic.userAddGold(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳布" + bet + "金砖成功,祝您好运!";
      }

      if (type == 12) {
        if (TempLogic.getUserMoney(user_id) < bet) {
          return "您的银两不够压注了!";
        }
        if (bet > 100000) {
          return "您在一局中压右拳布不能超过100000银两!";
        }
        if ((db.getRole_you_type() != 3) && (db.getRole_you_type() != 0)) {
          return "您在这局中压右拳已经压" + str2 + "了,不能再压布了!";
        }

        pstmt = con.prepareStatement(SELECT_GAME_DOUQUAN_ITEM);
        pstmt.setInt(1, db.getId());
        pstmt.setInt(2, user_id);
        pstmt.setInt(3, type);
        rs = pstmt.executeQuery();
        if (rs.next()) {
          if (rs.getInt("sliver") + bet > 100000) {
            return "您在一局中压右拳布不能超过100000银两!";
          }
          pstmt = con.prepareStatement(UPDATE_DOUQUAN_DAXIAO_ITEM);
          pstmt.setInt(1, bet);
          pstmt.setInt(2, 0);
          pstmt.setInt(3, db.getId());
          pstmt.setInt(4, user_id);
          pstmt.setInt(5, type);
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement(NEW_GAME_DOUQUAN_ITEM);
          pstmt.setInt(1, db.getId());
          pstmt.setInt(2, user_id);
          pstmt.setInt(3, type);
          pstmt.setInt(4, bet);
          pstmt.setInt(5, 0);
          pstmt.executeUpdate();
        }
        TempLogic.userAddMoney(user_id, 0 - bet, 15, 0, 0);
        retstr = "您压右拳布" + bet + "银两成功,祝您好运!";
      }

      return retstr;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException101) {
      }
      try {
        con.close();
      } catch (Exception localException102) {
      }
    }
    return retstr;
  }

  public static ArrayList<UserRole> getDaXiaoWinnerList(int game_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement(
        "select xiyou_daxiao_item.*,xiyou_user_role.name from xiyou_daxiao_item,xiyou_user_role where xiyou_daxiao_item.role_id=xiyou_user_role.id and xiyou_daxiao_item.bonus>0 and game_id=" + 
        game_id + 
        " order by xiyou_daxiao_item.gold+xiyou_daxiao_item.sliver/1000 desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        UserRole bean = new UserRole();
        bean.setId(rs.getInt("role_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTitle(rs.getInt("type"));
        bean.setGold(rs.getInt("bonus"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<UserRole> getMatchWinnerList(int match_id, int game_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement(
        "select game_match_item.*,xiyou_user_role.name from game_match_item ,xiyou_user_role where game_match_item.role_id=xiyou_user_role.id and game_match_item.bonus>0 and game_match_item.game_id=" + 
        game_id + " and game_match_item.match_id=" + match_id + " order by game_match_item.bonus desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        UserRole bean = new UserRole();
        bean.setId(rs.getInt("role_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTitle(rs.getInt("type"));
        bean.setGold(rs.getInt("bonus"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<DouquanItemBean> getDouquanWinnerList(int game_id)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement(
        "select game_douquan_item.*,xiyou_user_role.name from game_douquan_item,xiyou_user_role where game_douquan_item.role_id=xiyou_user_role.id and game_douquan_item.state=1 and game_id=" + 
        game_id + 
        " order by game_douquan_item.gold+game_douquan_item.sliver/1000 desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        DouquanItemBean bean = new DouquanItemBean();
        bean.setRole_id(rs.getInt("role_id"));
        bean.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setDescr("压" + 
          getShitouStrByType2(rs.getInt("type"), rs
          .getInt("bonus")));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<UserRole> getJuemenWinnerList(int game_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con
        .prepareStatement(
        "select game_juemen_item.*,xiyou_user_role.name from game_juemen_item,xiyou_user_role where game_juemen_item.role_id=xiyou_user_role.id and game_juemen_item.bonus>0 and game_id=" + 
        game_id + 
        " order by game_juemen_item.gold+game_juemen_item.sliver/1000 desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        UserRole bean = new UserRole();
        bean.setId(rs.getInt("role_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTitle(rs.getInt("type"));
        bean.setGold(rs.getInt("bonus"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<UserRole> getMatchRateList(int match_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement(
        "select match_role_log.*,xiyou_user_role.name from match_role_log,xiyou_user_role where match_role_log.role_id=xiyou_user_role.id and match_role_log.time>9 and match_role_log.match_id=" + 
        match_id + " order by point desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        UserRole bean = new UserRole();
        bean.setId(rs.getInt("role_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setGold(rs.getInt("point"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<UserRole> getMatchRateListExt(int match_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ArrayList list = new ArrayList();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement(
        "select match_role_log.*,xiyou_user_role.name from match_role_log,xiyou_user_role where match_role_log.role_id=xiyou_user_role.id and match_role_log.match_id=" + match_id + 
        " order by point desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        UserRole bean = new UserRole();
        bean.setId(rs.getInt("role_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setGold(rs.getInt("point"));
        list.add(bean);
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static Farm_Bean getFarmItem(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm where role_id=" + role_id);
      rs = pstmt.executeQuery();
      if (!rs.next()) {
        pstmt = con.prepareStatement("insert into game_farm(role_id,silver,creation_date) values(" + role_id + ",2000,now())");
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("select LAST_INSERT_ID()");
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          pstmt = con.prepareStatement("insert into game_farm_item(farm_id,status) values(" + rs2.getInt(1) + ",1)");
          pstmt.executeUpdate();
          pstmt = con.prepareStatement("insert into game_farm_item(farm_id,status) values(" + rs2.getInt(1) + ",1)");
          pstmt.executeUpdate();
          pstmt = con.prepareStatement("insert into game_farm_item(farm_id,status) values(" + rs2.getInt(1) + ",1)");
          pstmt.executeUpdate();
          pstmt = con.prepareStatement("insert into game_farm_item(farm_id,status) values(" + rs2.getInt(1) + ",1)");
          pstmt.executeUpdate();

          pstmt = con.prepareStatement("insert into game_farm_warehouse(farm_id,type,num) values(" + rs2.getInt(1) + ",101,1)");
          pstmt.executeUpdate();
          pstmt = con.prepareStatement("insert into game_farm_warehouse(farm_id,type,num) values(" + rs2.getInt(1) + ",102,1)");
          pstmt.executeUpdate();
          pstmt = con.prepareStatement("insert into game_farm_warehouse(farm_id,type,num) values(" + rs2.getInt(1) + ",201,2)");
          pstmt.executeUpdate();
        }
      }
      pstmt = con.prepareStatement("select * from game_farm where role_id=" + role_id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        fb = new Farm_Bean();
        fb.setId(rs.getInt("id"));
        fb.setExp(rs.getInt("exp"));
        fb.setSilver(rs.getInt("silver"));
        fb.setLevel(rs.getInt("level"));
        fb.setWarehouse_level(rs.getInt("warehouse_level"));
        fb.setShop_level(rs.getInt("shop_level"));
        fb.setGuard_level(rs.getInt("guard_level"));
        fb.setDelay_time(rs.getInt("delay_time"));
        fb.setGuard_time(rs.getString("guard_time"));
        fb.setGuard_id(rs.getInt("guard_id"));
        pstmt = con.prepareStatement("select sum(num) from game_farm_warehouse where type<100 and farm_id=" + rs.getInt("id"));
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          fb.setWarehouse_num(rs2.getInt(1));
        }
        pstmt = con.prepareStatement("select count(*) from game_farm_message where role_id=" + role_id + " and type=1 and state=0");
        rs2 = pstmt.executeQuery();
        if (rs2.next()) {
          fb.setNewactionnum(rs2.getInt(1));
        }
        pstmt = con.prepareStatement("select count(*) from game_farm_message where role_id=" + role_id + " and type=2 and state=0");
        rs2 = pstmt.executeQuery();
        if (rs2.next())
          fb.setNewmessagenum(rs2.getInt(1));
      }
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return fb;
  }
  public static Farm_Bean getFarmItemById(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select game_farm.*,xiyou_user_role.name from game_farm,xiyou_user_role where game_farm.role_id=xiyou_user_role.id and game_farm.role_id=" + role_id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        fb = new Farm_Bean();
        fb.setId(rs.getInt("id"));
        fb.setExp(rs.getInt("exp"));
        fb.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
        fb.setSilver(rs.getInt("silver"));
        fb.setLevel(rs.getInt("level"));
        fb.setWarehouse_level(rs.getInt("warehouse_level"));
        fb.setShop_level(rs.getInt("shop_level"));
        fb.setGuard_level(rs.getInt("guard_level"));
        fb.setDelay_time(rs.getInt("delay_time"));
        fb.setGuard_time(rs.getString("guard_time"));
        fb.setGuard_id(rs.getInt("guard_id"));
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return fb;
  }
  public static ArrayList<Farm_Bean> getFarmItemList(int farm_id, int status, int ext_status) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status=" + status + " and ext_status=" + ext_status);
      rs = pstmt.executeQuery();
      while (rs.next()) {
        Farm_Bean bean = new Farm_Bean();
        bean.setId(rs.getInt("id"));
        bean.setStatus(rs.getInt("status"));
        bean.setExt_status(rs.getInt("ext_status"));
        bean.setType(rs.getInt("type"));
        bean.setStart_time(rs.getString("start_time"));
        bean.setEnd_time(rs.getString("end_time"));
        bean.setLeft_num(rs.getInt("left_num"));
        bean.setSum_num(rs.getInt("sum_num"));
        bean.setFarm_id(rs.getInt("farm_id"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<Farm_Bean> getFarmItemListById(int farm_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id);
      rs = pstmt.executeQuery();
      while (rs.next()) {
        Farm_Bean bean = new Farm_Bean();
        bean.setId(rs.getInt("id"));
        bean.setStatus(rs.getInt("status"));
        bean.setExt_status(rs.getInt("ext_status"));
        bean.setType(rs.getInt("type"));
        bean.setStart_time(rs.getString("start_time"));
        bean.setEnd_time(rs.getString("end_time"));
        bean.setLeft_num(rs.getInt("left_num"));
        bean.setSum_num(rs.getInt("sum_num"));
        bean.setFarm_id(rs.getInt("farm_id"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<FarmWarehouse_bean> getFarmWarehouseList(int farm_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_warehouse where  farm_id=" + farm_id + " order by type");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        FarmWarehouse_bean bean = new FarmWarehouse_bean();
        bean.setId(rs.getInt("id"));
        bean.setFarm_id(rs.getInt("farm_id"));
        bean.setType(rs.getInt("type"));
        bean.setNum(rs.getInt("num"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<FarmWarehouse_bean> getFarmWarehouseZhongZiList(int farm_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_warehouse where  farm_id=" + farm_id + " and type>100 and type<200 and num>0 order by type");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        FarmWarehouse_bean bean = new FarmWarehouse_bean();
        bean.setId(rs.getInt("id"));
        bean.setFarm_id(rs.getInt("farm_id"));
        bean.setType(rs.getInt("type"));
        bean.setNum(rs.getInt("num"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<FarmMessage_Bean> getFarmMessageList(int role_id, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select game_farm_message.*,xiyou_user_role.name from game_farm_message,xiyou_user_role  where game_farm_message.friend_id=xiyou_user_role.id and game_farm_message.role_id=" + role_id + " and game_farm_message.type=" + type + " order by game_farm_message.id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        FarmMessage_Bean bean = new FarmMessage_Bean();
        bean.setId(rs.getInt("id"));
        bean.setRole_id(rs.getInt("role_id"));
        bean.setFriend_id(rs.getInt("friend_id"));
        bean.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("msg")));
        bean.setFriend_name(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setType(rs.getInt("type"));
        bean.setCreation_date(rs
          .getString("creation_date"));
        list.add(bean);
      }
      pstmt = con.prepareStatement("update  game_farm_message set state=1 where role_id=" + role_id + " and type=" + type);
      pstmt.executeUpdate();
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<FarmMessage_Bean> getFarmFriendMessageList(int role_id, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select game_farm_message.*,xiyou_user_role.name from game_farm_message,xiyou_user_role  where game_farm_message.friend_id=xiyou_user_role.id and game_farm_message.role_id=" + role_id + " and game_farm_message.type=" + type + " order by game_farm_message.id desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        FarmMessage_Bean bean = new FarmMessage_Bean();
        bean.setId(rs.getInt("id"));
        bean.setRole_id(rs.getInt("role_id"));
        bean.setFriend_id(rs.getInt("friend_id"));
        bean.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("msg")));
        bean.setFriend_name(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setType(rs.getInt("type"));
        bean.setCreation_date(rs
          .getString("creation_date"));
        list.add(bean);
      }
    }
    catch (Exception e)
    {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<Farm_Bean> getFarmItemAllList(int farm_id, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      if (type == 0) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id);
      }
      if (type == 1) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status=1 and ext_status=0");
      }
      if (type == 2) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status>1 and status<6 and ext_status=0");
      }
      if (type == 3) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status>1 and status<6 and ext_status=2");
      }
      if (type == 4) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status>1 and status<6 and ext_status=1");
      }
      if (type == 5) {
        pstmt = con.prepareStatement("select * from game_farm_item where farm_id=" + farm_id + " and status=7 and ext_status=0");
      }

      rs = pstmt.executeQuery();
      while (rs.next()) {
        Farm_Bean bean = new Farm_Bean();
        bean.setId(rs.getInt("id"));
        bean.setStatus(rs.getInt("status"));
        bean.setExt_status(rs.getInt("ext_status"));
        bean.setType(rs.getInt("type"));
        bean.setStart_time(rs.getString("start_time"));
        bean.setEnd_time(rs.getString("end_time"));
        bean.setLeft_num(rs.getInt("left_num"));
        bean.setSum_num(rs.getInt("sum_num"));
        bean.setFarm_id(rs.getInt("farm_id"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static ArrayList<Farm_Bean> getFarmRateList() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select game_farm.*,xiyou_user_role.name from game_farm,xiyou_user_role where game_farm.role_id=xiyou_user_role.id order by game_farm.silver desc");

      rs = pstmt.executeQuery();
      while (rs.next()) {
        Farm_Bean bean = new Farm_Bean();
        bean.setId(rs.getInt("id"));
        bean.setLevel(rs.getInt("level"));
        bean.setRole_id(rs.getInt("role_id"));
        bean.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setSilver(rs.getInt("silver"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }

  public static ArrayList<Farm_Bean> getFarmFriendList(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();

    Farm_Bean fb = null;
    String sql = new String();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select xiyou_user_role.id,xiyou_user_role.name,game_farm.level from xiyou_user_role ,xiyou_user_friend,game_farm where xiyou_user_friend.friend_id=xiyou_user_role.id and xiyou_user_role.id=game_farm.role_id  and xiyou_user_friend.state=1 and  xiyou_user_friend.user_id=" + role_id + " order by game_farm.level desc");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        Farm_Bean bean = new Farm_Bean();
        bean.setId(rs.getInt("id"));
        bean.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
        bean.setLevel(rs.getInt("level"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return list;
  }
  public static String FarmBoZhong(int role_id, int itemid, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能播种！";
      }
      ftb = getFarmTypeBean(type);
      String str1;
      if (fb.getLevel() < ftb.getLevel()) {
        return "您现在的农场级别还不能播种" + ftb.getName() + "哦！";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_farm_warehouse where type=" + (type + 100) + "  and num>0 and farm_id=" + fb.getId());
      rs = pstmt.executeQuery();
      if (!rs.next())
      {
        return "您的仓库里没有" + ftb.getName() + "的种子,你可以去店铺里面购买!";
      }

      Calendar footcal = Calendar.getInstance();
      footcal.add(12, ftb.getTime());
      SimpleDateFormat footformatter = new SimpleDateFormat(
        "yyyy-MM-dd HH:mm:ss");
      String end_time = footformatter.format(footcal.getTime());

      pstmt = con.prepareStatement("select * from game_farm_item where id=" + itemid + " and farm_id=" + fb.getId());
      rs = pstmt.executeQuery();
      if (rs.next()) {
        if (rs.getInt("status") != 1)
          return "您的这块田地现在不能播种" + ftb.getName() + "!";
      }
      else {
        return "您没有这块田地！";
      }
      pstmt = con.prepareStatement("update game_farm_item set type=" + type + ",status=2,start_time=now(),end_time='" + end_time + "' where id=" + itemid);

      pstmt.executeUpdate();
      pstmt = con.prepareStatement("update game_farm_warehouse set num=num-1 where farm_id=" + fb.getId() + " and type=" + (type + 100));
    }
    catch (Exception e)
    {
      ret = "播种没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException13) {
      }
      try {
        con.close();
      }
      catch (Exception localException14)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException15) {
    }
    try {
      con.close(); } catch (Exception localException16) {
    }try { pstmt.close(); } catch (Exception localException17) {  } try { con.close();
    } catch (Exception localException18)
    {
    }
    return ret;
  }
  public static String FarmNewMsg(int role_id, int friend_id, String msg) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    String sql = new String();
    try {
      if (msg.equals("")) return "留言不能为空!";

      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能给好友留言！";
      }
      fb = GameLogic.getFarmItem(friend_id);
      if (fb == null) {
        return "您的好友没有农场还不能留言！";
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("insert into game_farm_message(role_id,friend_id,msg,type,creation_date) values(" + friend_id + "," + role_id + ",'" + Tools.getString_gbk_to_iso(msg) + "',2,now())");
    }
    catch (Exception e)
    {
      ret = "留言没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException9) {
      }
      try {
        con.close();
      }
      catch (Exception localException10)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException11) {
    }
    try {
      con.close(); } catch (Exception localException12) {
    }try { pstmt.close(); } catch (Exception localException13) {  } try { con.close();
    } catch (Exception localException14)
    {
    }
    return ret;
  }
  public static String FarmChuShou(int role_id, int itemid, int type) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;
    ftb = getFarmTypeBean(type);

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能出售！";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_warehouse where id=" + itemid + " and type=" + type);
    }
    catch (Exception e)
    {
      ret = "出售没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }

  public static String FarmShiFei(int role_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能施肥!";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_farm_warehouse where type=201  and num>0 and farm_id=" + fb.getId());
      rs = pstmt.executeQuery();
      if (!rs.next())
      {
        return "您的仓库里没有化肥,你可以去店铺里面购买!";
      }

      pstmt = con.prepareStatement("select * from game_farm_item where id=" + itemid + " and farm_id=" + fb.getId());
      rs = pstmt.executeQuery();
      if (rs.next()) {
        if (rs.getInt("ext_status") != 0) {
          return "您的这块田地现在有灾害发生,不能施肥了!";
        }
        if ((rs.getInt("status") < 2) || (rs.getInt("status") > 5))
          return "您的这块田地现在不能施肥了!";
      }
      else
      {
        return "您没有这块田地！";
      }

      pstmt = con.prepareStatement("update game_farm_warehouse set num=num-1 where farm_id=" + fb.getId() + " and type=201");
      pstmt.executeUpdate();

      pstmt = con.prepareStatement("update game_farm_item set end_time=DATE_ADD(end_time,INTERVAL -60  MINUTE) where id=" + itemid);
      pstmt.executeUpdate();

      pstmt = con.prepareStatement("select * from  game_farm_item  where now()>end_time and  id=" + itemid);
    }
    catch (Exception e)
    {
      ret = "播种没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException13) {
      }
      try {
        con.close();
      }
      catch (Exception localException14)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException15) {
    }
    try {
      con.close(); } catch (Exception localException16) {
    }try { pstmt.close(); } catch (Exception localException17) {  } try { con.close();
    } catch (Exception localException18)
    {
    }
    return ret;
  }

  public static String FarmShouHuo(int role_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能收获!";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where left_num>0 and id=" + itemid + " and farm_id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "收获没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmTiQu(int role_id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能提取银两!";
      }
      if (fb.getSilver() <= 2000) {
        return "您的农场资金必须保留2000两,以上的才可以提取!";
      }
      if (fb.getSilver() <= 100000) {
        return "您的农场资金必须达到10万两,才可以提取!";
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select sum(rmb) from xiyou_pay where state=1 and userid= " + role_id);
    }
    catch (Exception e)
    {
      ret = "提取银两没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException9) {
      }
      try {
        con.close();
      }
      catch (Exception localException10)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException11) {
    }
    try {
      con.close(); } catch (Exception localException12) {
    }try { pstmt.close(); } catch (Exception localException13) {  } try { con.close();
    } catch (Exception localException14)
    {
    }
    return ret;
  }
  public static String FarmTou(int role_id, int friend_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    String msg = new String();
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能偷哦!";
      }
      int farm_id = fb.getId();
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from xiyou_user_friend where state=1 and user_id= " + role_id + " and friend_id=" + friend_id);
    }
    catch (Exception e)
    {
      ret = "提取银两没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmFriendSha(int role_id, int friend_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    String msg = new String();
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能帮好友杀虫哦!";
      }
      int farm_id = fb.getId();
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from xiyou_user_friend where state=1 and user_id= " + role_id + " and friend_id=" + friend_id);
    }
    catch (Exception e)
    {
      ret = "提取银两没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmFriendJiao(int role_id, int friend_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ResultSet rs3 = null;
    String msg = new String();
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能帮好友浇水哦!";
      }
      int farm_id = fb.getId();
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from xiyou_user_friend where state=1 and user_id= " + role_id + " and friend_id=" + friend_id);
    }
    catch (Exception e)
    {
      ret = "浇水没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmGengDi(int role_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能耕地!";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where id=" + itemid + " and farm_id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "耕地没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmShaChong(int role_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能杀虫!";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where  id=" + itemid + " and farm_id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "杀虫没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }
  public static String FarmJiaoShui(int role_id, int itemid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能浇水!";
      }

      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where  id=" + itemid + " and farm_id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "浇水没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException5) {
      }
      try {
        con.close();
      }
      catch (Exception localException6)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException7) {
    }
    try {
      con.close(); } catch (Exception localException8) {
    }try { pstmt.close(); } catch (Exception localException9) {  } try { con.close();
    } catch (Exception localException10)
    {
    }
    return ret;
  }

  public static void FarmThread() {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_item where now()>end_time and ext_status=0 and status>1 and status<6");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        if (rs.getInt("status") == 5) {
          pstmt = con.prepareStatement("update game_farm_item  set  left_num=30,sum_num=30,status=status+1,end_time=DATE_ADD(now(),INTERVAL " + getTypeNextStatusTime(rs.getInt("type")) + 
            "  MINUTE)   where id=" + rs.getInt("id"));
          pstmt.executeUpdate();

          pstmt = con.prepareStatement("delete from game_farm_tou where item_id=" + rs.getInt("id"));
          pstmt.executeUpdate();
        } else {
          pstmt = con.prepareStatement("update game_farm_item  set  status=status+1,end_time=DATE_ADD(now(),INTERVAL " + getTypeNextStatusTime(rs.getInt("type")) + 
            "  MINUTE)   where id=" + rs.getInt("id"));
          pstmt.executeUpdate();
        }

      }

      pstmt = con.prepareStatement("select * from game_farm_item where ext_status=0 and status>1 and status<6");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        Calendar footcal = Calendar.getInstance();
        SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String foottime = footformatter.format(footcal.getTime());
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = df.parse(foottime);
        Date endtime = df.parse(rs.getString("end_time"));
        long l = endtime.getTime() - date.getTime();
        long day = l / 86400000L;
        long hour = l / 3600000L - day * 24L;
        long min = l / 60000L - day * 24L * 60L - hour * 60L;
        long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
        hour += day * 24L;
        min += hour * 60L;
        if (min < 0L) min = 1L;

        int rand_num = new Random().nextInt(5000);
        if (rand_num == 0)
        {
          pstmt = con.prepareStatement("update game_farm_item set ext_status=1,delay_time=" + min + " where id=" + rs.getInt("id"));
          pstmt.executeUpdate();
        }
        if (rand_num == 4999)
        {
          pstmt = con.prepareStatement("update game_farm_item set ext_status=2,delay_time=" + min + " where id=" + rs.getInt("id"));
          pstmt.executeUpdate();
        }

      }

      pstmt = con.prepareStatement("select * from game_farm  where guard_id>0 and now()>guard_time ");
      rs = pstmt.executeQuery();
      while (rs.next()) {
        pstmt = con.prepareStatement("update game_farm set guard_id=0 where id=" + rs.getInt("id"));
        pstmt.executeUpdate();
      }
    }
    catch (Exception e)
    {
      ret = "耕地没有成功!";
      e.printStackTrace();
      try
      {
        pstmt.close();
      } catch (Exception localException1) {
      }
      try {
        con.close();
      }
      catch (Exception localException2)
      {
      }
    }
    finally
    {
      try
      {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
  }

  public static int getTypeNextStatusTime(int id) {
    int time = 0;
    if (id == 1)
      time = 60;
    if (id == 2)
      time = 70;
    if (id == 3)
      time = 80;
    if (id == 4)
      time = 100;
    if (id == 5)
      time = 120;
    if (id == 6)
      time = 140;
    if (id == 7)
      time = 160;
    if (id == 8)
      time = 180;
    if (id == 9)
      time = 210;
    if (id == 10) {
      time = 240;
    }
    return time;
  }
  public static String FarmBuyZhongzi(int role_id, int type, int num) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能购买种子!";
      }
      ftb = getFarmTypeBean(type);
      if (fb.getSilver() < ftb.getBet() * num) {
        return "您的农场资金不够买" + num + "个" + ftb.getName() + "种子";
      }
      if (num < 1) {
        return "购买种子数量错误!";
      }
      if (ftb.getId() == 11) {
        num = 1;
        if (!check_buy_rose(role_id)) {
          return "您在本次活动中只能购买20个玫瑰种子哦!";
        }
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      int zhongzi = 100 + type;
      int sumnum = 0;
      pstmt = con.prepareStatement("select * from game_farm_warehouse where farm_id=" + fb.getId() + " and type=" + zhongzi);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        pstmt = con.prepareStatement("update game_farm_warehouse  set num=num+" + num + " where farm_id=" + fb.getId() + " and type=" + zhongzi);
        pstmt.executeUpdate();
        sumnum = rs.getInt("num") + num;
      } else {
        pstmt = con.prepareStatement("insert into game_farm_warehouse(farm_id,type,num) values(" + fb.getId() + "," + zhongzi + "," + num + ")");
        pstmt.executeUpdate();
        sumnum = num;
      }

      pstmt = con.prepareStatement("update game_farm  set silver=silver-" + ftb.getBet() * num + " where id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "购买种子没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException11) {
      }
      try {
        con.close();
      }
      catch (Exception localException12)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException13) {
    }
    try {
      con.close(); } catch (Exception localException14) {
    }try { pstmt.close(); } catch (Exception localException15) {  } try { con.close();
    } catch (Exception localException16)
    {
    }
    return ret;
  }

  public static String FarmHireGuard(int role_id, int guardid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能雇佣护卫!";
      }
      if ((guardid < 1) || (guardid > 4))
        return "没有这个护卫!";
      String str1;
      if (fb.getSilver() < fb.getGuardBet(guardid)) {
        return "您的银两不够雇佣" + fb.getGuardName(guardid) + "!";
      }
      if (fb.getGuard_level() < guardid) {
        return "您的级别还不能雇佣" + fb.getGuardName(guardid) + "!";
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_farm  where guard_id>0 and id= " + fb.getId());
      rs = pstmt.executeQuery();
      if (rs.next()) {
        return "您现在已经雇佣了" + fb.getGuardName(rs.getInt("guard_id")) + "哦!";
      }
      pstmt = con.prepareStatement("update game_farm set guard_id=" + guardid + ",guard_time=DATE_ADD(now(),INTERVAL 1440  MINUTE) where id=" + fb.getId());
      pstmt.executeUpdate();
      pstmt = con.prepareStatement("update game_farm  set silver=silver-" + fb.getGuardBet(guardid) + " where id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "雇佣护卫没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException13) {
      }
      try {
        con.close();
      }
      catch (Exception localException14)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException15) {
    }
    try {
      con.close(); } catch (Exception localException16) {
    }try { pstmt.close(); } catch (Exception localException17) {  } try { con.close();
    } catch (Exception localException18)
    {
    }
    return ret;
  }

  public static String FarmUpgrade(int role_id, int action) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能雇佣护卫!";
      }
      if ((action < 1) || (action > 5)) {
        return "没有这个升级操作!";
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      String str1;
      if (action == 1) {
        if (fb.getLevel() >= 9)
          return "您的农场已经升到顶级了！";
        if (fb.getExp() < fb.getFarmUpgradeExp(fb.getLevel() + 1)) {
          return "您的农场经验不够" + fb.getFarmUpgradeExp(fb.getLevel() + 1) + ",还不能升级到" + (fb.getLevel() + 1) + "级农场!";
        }
        pstmt = con.prepareStatement("update game_farm set level=level+1,exp=0 where id=" + fb.getId());
        pstmt.executeUpdate();
        ret = "恭喜您升级到" + (fb.getLevel() + 1) + "级农场";
      }

      if (action == 2) {
        pstmt = con.prepareStatement("select count(*) from game_farm_item where farm_id=" + fb.getId());
        rs = pstmt.executeQuery();
        rs.next();
        if (rs.getInt(1) >= fb.getFarmNum(fb.getLevel())) {
          return "您" + fb.getLevel() + "级农场的田地已经满了,不能再扩建田地了!";
        }
        if (fb.getSilver() < 5000) {
          return "您的农场资金不够5000两扩建田地!";
        }
        pstmt = con.prepareStatement("insert into game_farm_item(farm_id,status) values(" + fb.getId() + ",1)");
        pstmt.executeUpdate();
        pstmt = con.prepareStatement("update game_farm  set silver=silver-5000 where id=" + fb.getId());
        pstmt.executeUpdate();
        ret = "恭喜您扩建了一块田地,您现在一共有" + (rs.getInt(1) + 1) + "块田地";
      }

      if (action == 3) {
        if (fb.getWarehouse_level() >= 5) {
          return "您的农场仓库已经扩建到顶级了！";
        }

        if (fb.getLevel() < fb.getWarehouseUpgradeNeedLevel(fb.getWarehouse_level() + 1)) {
          return "您只有升级到" + fb.getWarehouseUpgradeNeedLevel(fb.getWarehouse_level() + 1) + "农场,才可以扩建" + (fb.getWarehouse_level() + 1) + "级仓库!";
        }
        if (fb.getSilver() < fb.getWarehouseUpgradeNeedSilver(fb.getWarehouse_level() + 1)) {
          return "您的农场资金不够" + fb.getWarehouseUpgradeNeedSilver(fb.getWarehouse_level() + 1) + "两扩建仓库!";
        }
        pstmt = con.prepareStatement("update game_farm  set warehouse_level=warehouse_level+1, silver=silver-" + fb.getWarehouseUpgradeNeedSilver(fb.getWarehouse_level() + 1) + " where id=" + 
          fb.getId());
        pstmt.executeUpdate();
        ret = "恭喜您扩建仓库成功!您现在是" + (fb.getWarehouse_level() + 1) + "级仓库,总容量是" + fb.getWarehouseSum(fb.getWarehouse_level() + 1);
      }

    }
    catch (Exception e)
    {
      ret = "升级没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException21) {
      }
      try {
        con.close();
      }
      catch (Exception localException22)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException23) {
    }
    try {
      con.close(); } catch (Exception localException24) {
    }try { pstmt.close(); } catch (Exception localException25) {  } try { con.close();
    } catch (Exception localException26)
    {
    }
    return ret;
  }

  public static String FarmBuyHuaFei(int role_id, int num) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    String ret = new String();

    Farm_Bean fb = null;
    FarmType_Bean ftb = null;

    String sql = new String();
    try {
      fb = GameLogic.getFarmItem(role_id);
      if (fb == null) {
        return "您没有农场还不能购买化肥!";
      }

      if (fb.getSilver() < 100 * num) {
        return "您的银两不够买" + num + "个化肥!";
      }
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from game_farm_warehouse where farm_id=" + fb.getId() + " and type=201");
      rs = pstmt.executeQuery();
      if (rs.next()) {
        pstmt = con.prepareStatement("update game_farm_warehouse  set num=num+" + num + " where farm_id=" + fb.getId() + " and type=201");
        pstmt.executeUpdate();
      } else {
        pstmt = con.prepareStatement("insert into game_farm_warehouse(farm_id,type,num) values(" + fb.getId() + ",201," + num + ")");
        pstmt.executeUpdate();
      }

      pstmt = con.prepareStatement("update game_farm  set silver=silver-" + 100 * num + " where id=" + fb.getId());
    }
    catch (Exception e)
    {
      ret = "购买化肥没有成功!";
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException7) {
      }
      try {
        con.close();
      }
      catch (Exception localException8)
      {
      }
    }
    try
    {
      pstmt.close();
    } catch (Exception localException9) {
    }
    try {
      con.close(); } catch (Exception localException10) {
    }try { pstmt.close(); } catch (Exception localException11) {  } try { con.close();
    } catch (Exception localException12)
    {
    }
    return ret;
  }

  public static ArrayList<FarmType_Bean> getFarmTypeList(int level) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    ArrayList list = new ArrayList();
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_farm_type where level<=" + level);
      rs = pstmt.executeQuery();
      while (rs.next()) {
        FarmType_Bean bean = new FarmType_Bean();
        bean.setId(rs.getInt("id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTime(rs.getInt("time"));
        bean.setLevel(rs.getInt("level"));
        bean.setExp(rs.getInt("exp"));
        bean.setBet(rs.getInt("bet"));
        bean.setBonus(rs.getInt("bonus"));
        list.add(bean);
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
    return list;
  }

  public static FarmType_Bean getFarmTypeBean(int id) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    ResultSet rs2 = null;
    FarmType_Bean bean = new FarmType_Bean();
    String sql = new String();
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con.prepareStatement("select * from game_farm_type where id=" + id);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        bean.setId(rs.getInt("id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTime(rs.getInt("time"));
        bean.setLevel(rs.getInt("level"));
        bean.setExp(rs.getInt("exp"));
        bean.setBet(rs.getInt("bet"));
        bean.setBonus(rs.getInt("bonus"));
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      } catch (Exception localException4) {
      }
    }
    return bean;
  }

  public static boolean check_buy_rose(int userid)
  {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);

      pstmt = con.prepareStatement("select * from xiyou_check_time where role_id= " + userid);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        if (rs.getInt("time2") < 20) {
          pstmt = con.prepareStatement("update xiyou_check_time set time2=time2+1 where role_id=" + userid);
          pstmt.executeUpdate();
        }
        else
        {
          return false;
        }
      }
      else {
        pstmt = con.prepareStatement("insert into xiyou_check_time(role_id) values(" + userid + ")");
        pstmt.executeUpdate();
      }

      return true;
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        rs.close();
      } catch (Exception localException10) {
      }
      try {
        pstmt.close();
      } catch (Exception localException11) {
      }
      try {
        con.close();
      }
      catch (Exception localException12) {
      }
    }
    return false;
  }

  public static ArrayList<Game_caiquan> getMyChallengerItemDAO2(int user_id)
  {
    ArrayList list = new ArrayList();
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    try {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      ps = con.prepareStatement(SELECT_CHALLENGER_LOG2);

      ps.setInt(1, user_id);
      rs = ps.executeQuery();
      while (rs.next()) {
        Game_caiquan bean = new Game_caiquan();
        bean.setId(rs.getInt("id"));
        bean.setUser_id(rs.getInt("user_id"));
        bean.setState(rs.getInt("state"));
        bean.setType(rs.getInt("type"));
        bean.setBet(rs.getInt("bet"));
        bean.setAnswer_user_id(rs.getInt("answer_user_id"));
        bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
          .getString("name")));
        bean.setTime(rs.getString("creation_date"));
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
      } catch (Exception localException6) {
      }
    }
    return list;
  }

  public static DaxiaoBean getDaxiaoHistory(int gameid) {
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    DaxiaoBean bean = new DaxiaoBean();
    try
    {
      con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
      pstmt = con
        .prepareStatement("select * from xiyou_daxiao  where state=1 and id = " + gameid);
      rs = pstmt.executeQuery();
      if (rs.next()) {
        bean.setId(rs.getInt("id"));
        bean.setPrenum1(rs.getInt("num1"));
        bean.setPrenum2(rs.getInt("num2"));
        bean.setPrenum3(rs.getInt("num3"));
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      try {
        pstmt.close();
      } catch (Exception localException3) {
      }
      try {
        con.close();
      }
      catch (Exception localException4) {
      }
    }
    return bean;
  }
}