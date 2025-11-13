 package com.game.xiyou.action;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AllyBean;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 import org.apache.struts.action.Action;
 import org.apache.struts.action.ActionForm;
 import org.apache.struts.action.ActionForward;
 import org.apache.struts.action.ActionMapping;
 
 public class UserLogonAction extends Action
 {
   String formatString(String str)
   {
     if (str == null) {
       str = "";
     }
     return str;
   }
 
   public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
     String forward = "logon";
     String para = "";
     int cid = Util.getIntParameter(request, "cid");
     String id = formatString(Util.getStringParameter(request, "id"));
     String pass = formatString(request.getParameter("pass"));
     String act = Util.getStringParameter(request, "act");
     String content = Util.getStringParameter(request, "content");
     String message = "";
     boolean logon = true;
     id = id.trim();
     pass = pass.trim();
 
     if ((act != null) && (act.equals("tempregister"))) {
       AllyBean allyBean = null;
       if (cid > 0) {
         allyBean = SanGuoLogic.getAllyBean(cid);
       }
       if ((allyBean != null) && (allyBean.getLogin_type() == 1)) {
         pass = SanGuoUtil.getRandDigit(4);
         id = SanGuoUtil.TEAMPIDWORD + SanGuoLogic.getTempRegisterIndex();
         message = "您的临时帐号是" + id + "密码" + pass;
         SanGuoLogic.insertUser(id, pass, request.getRemoteAddr(), cid, 2);
       } else if ((id.length() > 0) && (pass.length() > 0)) {
         forward = "goreg";
         logon = false;
         if (id.length() > 20) {
           message = "帐号不能超过20位数,请重新输入.";
         } else if (pass.length() > 20) {
           message = "密码不能超过20位,请重新输入密码";
         } else if (SanGuoDAO.getUidByPhone(id) > 0) {
           message = "该帐户已存在,请重新输入.";
         } else if (!SanGuoUtil.isNumericWord(id)) {
           message = "请输入数字或英文字母.";
         } else {
           SanGuoLogic.insertUser(id, pass, request.getRemoteAddr(), cid, 2);
           logon = true;
         }
       } else {
         message = "请输入帐号和密码.";
         forward = "goreg";
         logon = false;
       }
     }
 
     if (logon) {
       if (id.length() == 0) {
         request.setAttribute("type", Integer.valueOf(6));
       } else if (pass.length() == 0) {
         request.setAttribute("type", Integer.valueOf(7));
       }
       else if (SanGuoDAO.getUidByPhone(id) > 0) {
         UserBean ub = RoleDAO.userLogic(id, pass);
         if (ub != null) {
           Session ses = new Session(ub);
           if (ses != null) {
             ses.setIp(request.getRemoteAddr());
 
             ses.setUa(request.getHeader("user-agent"));
 
             if (((ub.getLast_action() == null) || (ub.getLast_action().indexOf("2007-01-01") >= 0)) && 
               (cid > 0)) {
               RoleDAO.updateUserCid(ses.getUserId(), cid);
             }
 
             if ((content != null) && (content.length() > 0) && (!content.equals("null"))) {
               RoleLogic.updateUserContent(ses.getUserId(), content);
             }
             para = ses.getSid();
             forward = "selectsubarea";
           }
         } else {
           request.setAttribute("type", Integer.valueOf(5));
         }
       } else {
         request.setAttribute("type", Integer.valueOf(3));
       }
     }
 
     request.setAttribute("para", para);
     request.setAttribute("message", message);
     request.setAttribute("content", content);
     return mapping.findForward(forward);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.action.UserLogonAction
 * JD-Core Version:    0.6.2
 */