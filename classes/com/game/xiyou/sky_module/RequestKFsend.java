package com.game.xiyou.sky_module;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.SiteBean;
import com.game.xiyou.logic.User;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.logic.MTK_Util;

public class RequestKFsend {
    public static void send_kuaqu(final SanguoRequest req, final SanguoResponse rps, final Session ses,final SiteBean site,String content,int add_type,int addid,String descr) throws UnsupportedEncodingException {
        String urlString = "http://27.151.28.108:8889/xiyou_ceshi1/gm/new_msg.jsp";
        // 将对象转化为URL参数的形式
        String district = URLEncoder.encode(String.valueOf(site.getDistrict()), "UTF-8");
        String roleid = URLEncoder.encode(String.valueOf( ses.getRoleid()), "UTF-8");
        String username=URLEncoder.encode( "["+SanGuoUtil.SUBAREA_NAME+"]"+User.getUserName(req.getSid()), "UTF-8");
        String filterstring=URLEncoder.encode( MTK_Util.filterString(content), "UTF-8");
        String add_type1=URLEncoder.encode( String.valueOf(add_type), "UTF-8");
        String addid1=URLEncoder.encode( String.valueOf(addid), "UTF-8");
        String descr1 = URLEncoder.encode(descr, "UTF-8");
        String query = "kuaqu=1&district=" + district + "&roleid=" + roleid+"&username=" + username+"&filterstring=" + filterstring+"&add_type1=" + add_type1+"&addid1=" + addid1+"&descr1=" + descr1;
        
        try {
            // 构建URL
            URL url = new URL(urlString + "?" + query);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            
            // 读取并指定JSP页面的响应
            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // 请求成功，可以执行其他操作
            	 System.out.println("OK  ");
            } else {
                // 请求失败
            	 System.out.println("NO"+query);
            }
            
            connection.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}