 package com.game.xiyou.action;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.Util;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import javax.servlet.http.HttpServletResponse;
 import org.apache.struts.action.Action;
 import org.apache.struts.action.ActionForm;
 import org.apache.struts.action.ActionForward;
 import org.apache.struts.action.ActionMapping;
 
 public class CreateUserAction extends Action
 {
   public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
   {
     try
     {
       request.setCharacterEncoding("UTF-8"); } catch (Exception localException) {
     }
     String forward = "success";
     int roletype = Util.getIntParameter(request, "roletype");
     int sex = Util.getIntParameter(request, "sex");
     int icon = Util.getIntParameter(request, "icon");
     String name = Util.getStringParameter(request, "name");
     String para = Util.getStringParameter(request, "para");
     Map p = Util.getParameters(para);
     String sid = (String)p.get("sid");
     Session ses = Session.getSessionBySid(sid);
     if (ses != null) {
       String message = "";
       if ((sex < 0) || (sex > 1)) {
         message = "请重新选择性别!";
         forward = "error";
       } else if ((roletype < 0) || (roletype > 3)) {
         message = "请重新选择职业!";
         forward = "error";
       } else if ((name == null) || (name.length() > 5) || (name.trim().length() == 0)) {
         message = "请填写昵称，不能大于5个字符!";
         forward = "error";
       } else {
         name = Util.getFormatString(name);
         if (!SanGuoLogic.allowName(name)) {
           message = "不允许使用该昵称!";
           forward = "error";
         } else if (SanGuoLogic.existUserName(name)) {
           message = "该角色昵称已被使用,请用其它昵称!";
           forward = "error";
         }
         else {
           int iconStr = 0;
 
           int roleid = 0;
 
           int home_site = SanGuoUtil.HOMEPLACE_SITEID[2];
           if (SanGuoUtil.AREA_THREAD_ID.equals("3"))
           {
             home_site = SanGuoUtil.HOMEPLACE_SITEID[3];
           }
 
           if ((roleid = User.createUserRole(ses.getUserId(), name, roletype, sex, home_site, iconStr)) > 0) {
             if (User.getUserManagerCache(ses.getSid(), roleid) == null) {
               message = "创建角色出错，请重新操作！";
               forward = "error";
             } else {
               User.setUserFirstLogon(sid, true);
               forward = "help";
             }
           } else {
             message = "你已经创建过3个角色，不能再创建了！";
             forward = "error";
           }
         }
       }
       request.setAttribute("message", message);
     } else {
       forward = "logon";
     }
     request.setAttribute("para", para);
     return mapping.findForward(forward);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.action.CreateUserAction
 * JD-Core Version:    0.6.2
 */