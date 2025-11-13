 package com.game.xiyou.util;
 
 import java.util.HashMap;
 import org.codehaus.jackson.map.ObjectMapper;
 import org.codehaus.jackson.type.TypeReference;
 
 public class JacksonJsonUtil
 {
   private static ObjectMapper mapper;
 
   public static synchronized ObjectMapper getMapperInstance(boolean createNew)
   {
     if (createNew)
       return new ObjectMapper();
     if (mapper == null) {
       mapper = new ObjectMapper();
     }
     return mapper;
   }
 
   public static String beanToJson(Object obj)
     throws Exception
   {
     return beanToJson(obj, Boolean.valueOf(false));
   }
 
   public static String beanToJson(Object obj, Boolean createNew)
     throws Exception
   {
     try
     {
       ObjectMapper objectMapper = getMapperInstance(createNew.booleanValue());
       return objectMapper.writeValueAsString(obj);
     }
     catch (Exception e) {
       throw new Exception(e.getMessage());
     }
   }
 
   public static Object jsonToBean(String json, Class<?> cls)
     throws Exception
   {
     return jsonToBean(json, cls, Boolean.valueOf(false));
   }
 
   public static Object jsonToBean(String json, Class<?> cls, Boolean createNew)
     throws Exception
   {
     try
     {
       ObjectMapper objectMapper = getMapperInstance(createNew.booleanValue());
       return objectMapper.readValue(json, cls);
     }
     catch (Exception e) {
       throw new Exception(e.getMessage());
     }
   }
 
   public static Object jsonToBean(String json, TypeReference<?> type) throws Exception {
     return jsonToBean(json, type, Boolean.valueOf(false));
   }
 
   public static Object jsonToBean(String json, TypeReference<?> type, Boolean createNew) throws Exception {
     try {
       ObjectMapper objectMapper = getMapperInstance(createNew.booleanValue());
       return objectMapper.readValue(json, type);
     }
     catch (Exception e) {
       throw new Exception(e.getMessage());
     }
   }
 
   public static HashMap<String, String> jsonToHashMap(String content) throws Exception {
     return jsonToHashMap(content, Boolean.valueOf(false));
   }
 
   public static HashMap<String, String> jsonToHashMap(String content, Boolean createNew) throws Exception {
     try {
       ObjectMapper objectMapper = getMapperInstance(createNew.booleanValue());
       return (HashMap)objectMapper.readValue(content, new JacksonJsonUtil.1());
     }
     catch (Exception e)
     {
       throw new Exception(e.getMessage());
     }
   }
 
   public static HashMap<String, String> prePaserAppleReceipt(String receipt)
   {
     try
     {
       receipt = receipt.replaceAll("\"\\s*=\\s*\"", "\":\"").replaceAll(";\\s*}", "}").replaceAll(";", ",");
       return jsonToHashMap(receipt); } catch (Exception e) {
     }
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.util.JacksonJsonUtil
 * JD-Core Version:    0.6.2
 */