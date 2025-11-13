 package com.yeepay.szf;
 
 import com.sun.crypto.provider.SunJCE;
 import java.io.PrintStream;
 import java.security.InvalidKeyException;
 import java.security.NoSuchAlgorithmException;
 import java.security.SecureRandom;
 import java.security.Security;
 import javax.crypto.BadPaddingException;
 import javax.crypto.Cipher;
 import javax.crypto.IllegalBlockSizeException;
 import javax.crypto.KeyGenerator;
 import javax.crypto.NoSuchPaddingException;
 import javax.crypto.SecretKey;
 import javax.crypto.SecretKeyFactory;
 import javax.crypto.spec.DESKeySpec;
 
 public class DES
 {
   private String Algorithm = "DES";
   private KeyGenerator keygen;
   private SecretKey deskey;
   private Cipher c;
   private byte[] cipherByte;
 
   public DES()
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
     SecureRandom sr = new SecureRandom();
     byte[] rawKey = Base64.decode(key);
 
     DESKeySpec dks = new DESKeySpec(rawKey);
     SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
     SecretKey secretKey = keyFactory.generateSecret(dks);
 
     Cipher cipher = Cipher.getInstance("DES");
     cipher.init(1, secretKey, sr);
 
     byte[] data = str.getBytes("UTF8");
     byte[] encryptedData = cipher.doFinal(data);
     return new String(Base64.encode(encryptedData));
   }
 
   public static String decode(String str, String key)
     throws Exception
   {
     SecureRandom sr = new SecureRandom();
     byte[] rawKey = Base64.decode(key);
     DESKeySpec dks = new DESKeySpec(rawKey);
     SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
     SecretKey secretKey = keyFactory.generateSecret(dks);
     Cipher cipher = Cipher.getInstance("DES");
     cipher.init(2, secretKey, sr);
     byte[] encryptedData = Base64.decode(str);
     byte[] decryptedData = cipher.doFinal(encryptedData);
     return new String(decryptedData, "UTF8");
   }
 
   public static String generatorDESKey()
     throws NoSuchAlgorithmException
   {
     KeyGenerator keygen = KeyGenerator.getInstance("DES");
     SecretKey DESKey = keygen.generateKey();
     return new String(DESKey.getEncoded());
   }
 
   public static void main(String[] args)
   {
     String result = null;
     try {
       result = generatorDESKey();
     } catch (NoSuchAlgorithmException e) {
       e.printStackTrace();
     }
     System.out.println("result = " + result);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.szf.DES
 * JD-Core Version:    0.6.2
 */