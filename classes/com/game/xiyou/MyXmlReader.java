 package com.game.xiyou;
 
 import java.io.File;
 import java.util.Iterator;
 import org.dom4j.Document;
 import org.dom4j.DocumentHelper;
 import org.dom4j.Element;
 import org.dom4j.io.SAXReader;
 
 public class MyXmlReader
 {
   public static Element parseText(String content)
   {
     Element root = null;
     try {
       Document doc = DocumentHelper.parseText(content);
       root = doc.getRootElement();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return root;
   }
 
   public static void parseXmlFile(String file) {
     try {
       File f = new File(file);
       SAXReader reader = new SAXReader();
       Document doc = reader.read(f);
       Element root = doc.getRootElement();
 
       for (Iterator i = root.elementIterator("VALUE"); i.hasNext(); ) {
         Element localElement1 = (Element)i.next();
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.MyXmlReader
 * JD-Core Version:    0.6.2
 */