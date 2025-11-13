 package com.game.xiyou.util;
 
 import java.math.BigInteger;
 import java.net.URLDecoder;
 import java.net.URLEncoder;
 import java.util.ArrayList;
 import java.util.List;
 import java.util.Random;
 
 public class RSAUtil
 {
   public static final int NUMBIT = 64;
 
   public static BigInteger getPrimes()
   {
     return BigInteger.probablePrime(64, new Random());
   }
 
   public static BigInteger getN(BigInteger p, BigInteger q)
   {
     return p.multiply(q);
   }
 
   public static BigInteger getRan(BigInteger p, BigInteger q)
   {
     return p.subtract(BigInteger.ONE)
       .multiply(q.subtract(BigInteger.ONE));
   }
 
   public static BigInteger getPublicKey(BigInteger ran)
   {
     BigInteger temp = null;
     BigInteger e = BigInteger.ZERO;
     do {
       temp = BigInteger.probablePrime(64, new Random());
 
       if (temp.gcd(ran).equals(BigInteger.ONE))
         e = temp;
     }
     while (!
       temp.gcd(ran).equals(BigInteger.ONE));
 
     return e;
   }
 
   public static BigInteger getPrivateKey(BigInteger ran, BigInteger publicKey)
   {
     return publicKey.modInverse(ran);
   }
 
   private static BigInteger[] encodeRSA(byte[][] em, BigInteger e, BigInteger n)
   {
     BigInteger[] encodeM = new BigInteger[em.length];
     for (int i = 0; i < em.length; i++) {
       encodeM[i] = new BigInteger(em[i]);
       encodeM[i] = encodeM[i].modPow(e, n);
     }
     return encodeM;
   }
 
   private static byte[][] dencodeRSA(BigInteger[] encodeM, BigInteger d, BigInteger n)
   {
     byte[][] dencodeM = new byte[encodeM.length][];
 
     int lung = encodeM.length;
     for (int i = 0; i < lung; i++) {
       dencodeM[i] = encodeM[i].modPow(d, n).toByteArray();
     }
     return dencodeM;
   }
 
   private static byte[][] byteToEm(byte[] arrayByte, int numBytes)
   {
     int total = arrayByte.length;
     int dab = (total - 1) / numBytes + 1; int iab = 0;
     byte[][] arrayEm = new byte[dab][];
 
     for (int i = 0; i < dab; i++) {
       arrayEm[i] = new byte[numBytes];
 
       int j = 0;
       do { arrayEm[i][j] = arrayByte[iab];
 
         j++; iab++; if (j >= numBytes) break;  } while (iab < total);
 
       for (; j < numBytes; j++) {
         arrayEm[i][j] = 32;
       }
     }
     return arrayEm;
   }
 
   private static byte[] StringToByte(byte[][] arraySenS)
   {
     int dab = 0;
     for (int i = 0; i < arraySenS.length; i++) {
       if (arraySenS[i] == null) {
         return null;
       }
       dab += arraySenS[i].length;
     }
     List listByte = new ArrayList();
 
     for (i = 0; i < arraySenS.length; i++) {
       for (int j = 0; j < arraySenS[i].length; j++) {
         if (arraySenS[i][j] != 32) {
           listByte.add(Byte.valueOf(arraySenS[i][j]));
         }
       }
     }
     Byte[] arrayByte = (Byte[])listByte.toArray(new Byte[0]);
     byte[] result = new byte[arrayByte.length];
     for (int k = 0; k < arrayByte.length; k++) {
       result[k] = arrayByte[k].byteValue();
     }
     listByte = null;
     arrayByte = (Byte[])null;
     return result;
   }
 
   public static String encrypt(String source, BigInteger e, BigInteger n)
     throws Exception
   {
     return encrypt(source, e, n, 128);
   }
 
   public static String encrypt(String source, BigInteger e, BigInteger n, int numBit)
     throws Exception
   {
     String text = URLEncoder.encode(source, "UTF-8");
     if ((text == null) || ("".equals(text))) {
       throw new Exception("明文转换为UTF-8,导致转换异常!!!");
     }
     byte[] arraySendM = text.getBytes("UTF-8");
     if (arraySendM == null) {
       throw new Exception("明文转换为UTF-8,导致转换异常!!!");
     }
     if (numBit <= 1) {
       throw new Exception("随机数位数不能少于2!!!");
     }
     int numeroByte = (numBit - 1) / 8;
     byte[][] encodSendM = byteToEm(arraySendM, numeroByte);
     BigInteger[] encodingM = encodeRSA(encodSendM, e, n);
     StringBuilder encondSm = new StringBuilder();
     for (BigInteger em : encodingM) {
       encondSm.append(em.toString(16));
       encondSm.append(" ");
     }
     return encondSm.toString();
   }
 
   public static String decrypt(String cryptograph, BigInteger d, BigInteger n)
     throws Exception
   {
     return decrypt(cryptograph, d, n, 128);
   }
 
   public static String decrypt(String cryptograph, BigInteger d, BigInteger n, int numBit)
     throws Exception
   {
     String[] chs = cryptograph.split(" ");
     if ((chs == null) || (chs.length <= 0)) {
       throw new Exception("密文不符合要求!!!");
     }
     int numeroToken = chs.length;
     BigInteger[] StringToByte = new BigInteger[numeroToken];
     for (int i = 0; i < numeroToken; i++) {
       StringToByte[i] = new BigInteger(chs[i], 16);
     }
     byte[][] encodeM = dencodeRSA(StringToByte, d, n);
     byte[] sendMessage = StringToByte(encodeM);
     String message = new String(sendMessage, "UTF-8");
     String result = URLDecoder.decode(message, "UTF-8");
     return result;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.util.RSAUtil
 * JD-Core Version:    0.6.2
 */