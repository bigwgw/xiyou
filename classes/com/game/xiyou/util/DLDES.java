 package com.game.xiyou.util;
 
 import com.sun.crypto.provider.SunJCE;
 import java.security.InvalidKeyException;
 import java.security.NoSuchAlgorithmException;
 import java.security.Security;
 import javax.crypto.BadPaddingException;
 import javax.crypto.Cipher;
 import javax.crypto.IllegalBlockSizeException;
 import javax.crypto.KeyGenerator;
 import javax.crypto.NoSuchPaddingException;
 import javax.crypto.SecretKey;
 import javax.crypto.SecretKeyFactory;
 import javax.crypto.spec.DESKeySpec;
 import javax.crypto.spec.IvParameterSpec;
 import sun.misc.BASE64Decoder;
 import sun.misc.BASE64Encoder;
 
 public class DLDES
 {
   private String Algorithm = "DES";
   private KeyGenerator keygen;
   private SecretKey deskey;
   private Cipher c;
   private byte[] cipherByte;
 
   public DLDES()
   {
     init();
   }
 
   public void init() {
     Security.addProvider(new SunJCE());
     try {
       this.keygen = KeyGenerator.getInstance(this.Algorithm);
       this.deskey = this.keygen.generateKey();
       this.c = Cipher.getInstance(this.Algorithm);
     } catch (NoSuchAlgorithmException ex) {
       ex.printStackTrace();
     } catch (NoSuchPaddingException ex) {
       ex.printStackTrace();
     }
   }
 
   public byte[] createEncryptor(String str)
   {
     try
     {
       this.c.init(1, this.deskey);
       this.cipherByte = this.c.doFinal(str.getBytes());
     } catch (InvalidKeyException ex) {
       ex.printStackTrace();
     } catch (BadPaddingException ex) {
       ex.printStackTrace();
     } catch (IllegalBlockSizeException ex) {
       ex.printStackTrace();
     }
     return this.cipherByte;
   }
 
   public String createDecryptor(byte[] buff)
   {
     try
     {
       this.c.init(2, this.deskey);
       this.cipherByte = this.c.doFinal(buff);
     } catch (InvalidKeyException ex) {
       ex.printStackTrace();
     } catch (BadPaddingException ex) {
       ex.printStackTrace();
     } catch (IllegalBlockSizeException ex) {
       ex.printStackTrace();
     }
     return new String(this.cipherByte);
   }
 
   public static String encode(String str, String key)
     throws Exception
   {
     byte[] rawKey = new BASE64Decoder().decodeBuffer(key);
     IvParameterSpec sr = new IvParameterSpec(rawKey);
     DESKeySpec dks = new DESKeySpec(rawKey);
     SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
     SecretKey secretKey = keyFactory.generateSecret(dks);
 
     Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
     cipher.init(1, secretKey, sr);
 
     byte[] data = str.getBytes("UTF8");
     byte[] encryptedData = cipher.doFinal(data);
     return new BASE64Encoder().encodeBuffer(encryptedData);
   }
 
   public static String decode(String str, String key)
     throws Exception
   {
     byte[] rawKey = new BASE64Decoder().decodeBuffer(key);
     IvParameterSpec sr = new IvParameterSpec(rawKey);
     DESKeySpec dks = new DESKeySpec(rawKey);
     SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
     SecretKey secretKey = keyFactory.generateSecret(dks);
     Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
     cipher.init(2, secretKey, sr);
     byte[] encryptedData = new BASE64Decoder().decodeBuffer(str);
     byte[] decryptedData = cipher.doFinal(encryptedData);
     return new String(decryptedData, "UTF8");
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.util.DLDES
 * JD-Core Version:    0.6.2
 */