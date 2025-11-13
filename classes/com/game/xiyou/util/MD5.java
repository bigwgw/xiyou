 package com.game.xiyou.util;
 
 import java.io.UnsupportedEncodingException;
 import sun.misc.BASE64Encoder;
 
 public class MD5
 {
   private static final int S11 = 7;
   private static final int S12 = 12;
   private static final int S13 = 17;
   private static final int S14 = 22;
   private static final int S21 = 5;
   private static final int S22 = 9;
   private static final int S23 = 14;
   private static final int S24 = 20;
   private static final int S31 = 4;
   private static final int S32 = 11;
   private static final int S33 = 16;
   private static final int S34 = 23;
   private static final int S41 = 6;
   private static final int S42 = 10;
   private static final int S43 = 15;
   private static final int S44 = 21;
   private static final byte[] PADDING = { -128 };
 
   private static long[] state = new long[4];
   private static long[] count = new long[2];
 
   private static byte[] buffer = new byte[64];
 
   private static byte[] digest = new byte[16];
 
   public static String decode(String s)
   {
     String result = "";
     int[] Xbox1 = { 75, 99, 200, 24, 64, 10, 23, 52 };
     int[] Xbox2 = { 12, 28, 21, 100, 29, 44, 87, 23 };
     int[] Xbox3 = { 23, 11, 33, 134, 123, 29, 12, 12 };
     int[] Xbox4 = { 39, 22, 19, 103, 145, 199, 20, 77 };
     StringBuffer s1 = new StringBuffer(s);
     byte[] k = new byte[s1.length()];
 
     for (int i = 0; i < s1.length(); i++)
     {
       int index = i % 8;
       k[i] = ((byte)(s.charAt(i) ^ Xbox1[index] ^ Xbox2[index] ^ Xbox3[index] ^ Xbox4[index]));
     }
     for (int i = 0; i < k.length; i++)
     {
       if (k[i] == 0)
       {
         k[i] = ((byte)s.charAt(i));
       }
     }
     BASE64Encoder b = new BASE64Encoder();
     result = b.encode(k);
     StringBuilder strb = new StringBuilder(); for (int i = 0; i < result.length(); i++) if ((result.charAt(i) != '\n') && (result.charAt(i) != '\r')) strb.append(result.charAt(i)); 
     result = strb.toString();
     return result;
   }
 
   public static String bytesToHexString(byte[] bytes) {
     StringBuffer sbuf = new StringBuffer();
     String stemp = null;
     for (int i = 0; i < bytes.length; i++) {
       stemp = Integer.toHexString(bytes[i] & 0xFF);
       if (stemp.length() == 2)
         sbuf.append(stemp);
       else if (stemp.length() < 2)
         sbuf.append("0" + stemp);
       else if (stemp.length() > 2)
         sbuf.append(stemp.substring(stemp.length() - 2));
     }
     String s = sbuf.toString();
     sbuf = null;
     stemp = null;
     return s;
   }
 
   public static String hexMD5(String s) throws Exception {
     try {
       byte[] bytes = (byte[])null;
       try {
         bytes = s.getBytes("utf-8");
       } catch (UnsupportedEncodingException e) {
         bytes = s.getBytes();
       }
       if (bytes == null) {
         return "";
       }
       md5Init();
       md5Update(bytes, bytes.length);
       md5Final();
 
       return bytesToHexString(digest);
     }
     catch (Exception ex) {
       ex.printStackTrace();
       throw ex;
     }
   }
 
   private static void md5Init()
   {
     count[0] = 0L;
     count[1] = 0L;
 
     state[0] = 1732584193L;
     state[1] = 4023233417L;
     state[2] = 2562383102L;
     state[3] = 271733878L;
   }
 
   private static long F(long x, long y, long z)
   {
     return x & y | (x ^ 0xFFFFFFFF) & z;
   }
   private static long G(long x, long y, long z) {
     return x & z | y & (z ^ 0xFFFFFFFF);
   }
   private static long H(long x, long y, long z) {
     return x ^ y ^ z;
   }
   private static long I(long x, long y, long z) {
     return y ^ (x | z ^ 0xFFFFFFFF);
   }
 
   private static long FF(long a, long b, long c, long d, long x, long s, long ac)
   {
     a += F(b, c, d) + x + ac;
     a = (int)a << (int)s | (int)a >>> (int)(32L - s);
     a += b;
     return a;
   }
 
   private static long GG(long a, long b, long c, long d, long x, long s, long ac) {
     a += G(b, c, d) + x + ac;
     a = (int)a << (int)s | (int)a >>> (int)(32L - s);
     a += b;
     return a;
   }
 
   private static long HH(long a, long b, long c, long d, long x, long s, long ac) {
     a += H(b, c, d) + x + ac;
     a = (int)a << (int)s | (int)a >>> (int)(32L - s);
     a += b;
     return a;
   }
 
   private static long II(long a, long b, long c, long d, long x, long s, long ac) {
     a += I(b, c, d) + x + ac;
     a = (int)a << (int)s | (int)a >>> (int)(32L - s);
     a += b;
     return a;
   }
 
   private static void md5Update(byte[] inbuf, int inputLen)
   {
     byte[] block = new byte[64];
     int index = (int)(count[0] >>> 3) & 0x3F;
 
     if (count[0] += (inputLen << 3) < inputLen << 3)
       count[1] += 1L;
     count[1] += (inputLen >>> 29);
     int partLen = 64 - index;
     int i;
     if (inputLen >= partLen) {
       md5Memcpy(buffer, inbuf, index, 0, partLen);
       md5Transform(buffer);
       for (int i = partLen; i + 63 < inputLen; i += 64) {
         md5Memcpy(block, inbuf, 0, i, 64);
         md5Transform(block);
       }
       index = 0;
     } else {
       i = 0;
     }
     md5Memcpy(buffer, inbuf, index, i, inputLen - i);
   }
 
   private static void md5Final()
   {
     byte[] bits = new byte[8];
 
     Encode(bits, count, 8);
 
     int index = (int)(count[0] >>> 3) & 0x3F;
     int padLen = index < 56 ? 56 - index : 120 - index;
     md5Update(PADDING, padLen);
 
     md5Update(bits, 8);
 
     Encode(digest, state, 16);
   }
 
   private static void md5Memcpy(byte[] output, byte[] input, int outpos, int inpos, int len)
   {
     for (int i = 0; i < len; i++)
       output[(outpos + i)] = input[(inpos + i)];
   }
 
   private static void md5Transform(byte[] block)
   {
     long a = state[0]; long b = state[1]; long c = state[2]; long d = state[3];
     long[] x = new long[16];
     Decode(x, block, 64);
 
     a = FF(a, b, c, d, x[0], 7L, 3614090360L);
     d = FF(d, a, b, c, x[1], 12L, 3905402710L);
     c = FF(c, d, a, b, x[2], 17L, 606105819L);
     b = FF(b, c, d, a, x[3], 22L, 3250441966L);
     a = FF(a, b, c, d, x[4], 7L, 4118548399L);
     d = FF(d, a, b, c, x[5], 12L, 1200080426L);
     c = FF(c, d, a, b, x[6], 17L, 2821735955L);
     b = FF(b, c, d, a, x[7], 22L, 4249261313L);
     a = FF(a, b, c, d, x[8], 7L, 1770035416L);
     d = FF(d, a, b, c, x[9], 12L, 2336552879L);
     c = FF(c, d, a, b, x[10], 17L, 4294925233L);
     b = FF(b, c, d, a, x[11], 22L, 2304563134L);
     a = FF(a, b, c, d, x[12], 7L, 1804603682L);
     d = FF(d, a, b, c, x[13], 12L, 4254626195L);
     c = FF(c, d, a, b, x[14], 17L, 2792965006L);
     b = FF(b, c, d, a, x[15], 22L, 1236535329L);
 
     a = GG(a, b, c, d, x[1], 5L, 4129170786L);
     d = GG(d, a, b, c, x[6], 9L, 3225465664L);
     c = GG(c, d, a, b, x[11], 14L, 643717713L);
     b = GG(b, c, d, a, x[0], 20L, 3921069994L);
     a = GG(a, b, c, d, x[5], 5L, 3593408605L);
     d = GG(d, a, b, c, x[10], 9L, 38016083L);
     c = GG(c, d, a, b, x[15], 14L, 3634488961L);
     b = GG(b, c, d, a, x[4], 20L, 3889429448L);
     a = GG(a, b, c, d, x[9], 5L, 568446438L);
     d = GG(d, a, b, c, x[14], 9L, 3275163606L);
     c = GG(c, d, a, b, x[3], 14L, 4107603335L);
     b = GG(b, c, d, a, x[8], 20L, 1163531501L);
     a = GG(a, b, c, d, x[13], 5L, 2850285829L);
     d = GG(d, a, b, c, x[2], 9L, 4243563512L);
     c = GG(c, d, a, b, x[7], 14L, 1735328473L);
     b = GG(b, c, d, a, x[12], 20L, 2368359562L);
 
     a = HH(a, b, c, d, x[5], 4L, 4294588738L);
     d = HH(d, a, b, c, x[8], 11L, 2272392833L);
     c = HH(c, d, a, b, x[11], 16L, 1839030562L);
     b = HH(b, c, d, a, x[14], 23L, 4259657740L);
     a = HH(a, b, c, d, x[1], 4L, 2763975236L);
     d = HH(d, a, b, c, x[4], 11L, 1272893353L);
     c = HH(c, d, a, b, x[7], 16L, 4139469664L);
     b = HH(b, c, d, a, x[10], 23L, 3200236656L);
     a = HH(a, b, c, d, x[13], 4L, 681279174L);
     d = HH(d, a, b, c, x[0], 11L, 3936430074L);
     c = HH(c, d, a, b, x[3], 16L, 3572445317L);
     b = HH(b, c, d, a, x[6], 23L, 76029189L);
     a = HH(a, b, c, d, x[9], 4L, 3654602809L);
     d = HH(d, a, b, c, x[12], 11L, 3873151461L);
     c = HH(c, d, a, b, x[15], 16L, 530742520L);
     b = HH(b, c, d, a, x[2], 23L, 3299628645L);
 
     a = II(a, b, c, d, x[0], 6L, 4096336452L);
     d = II(d, a, b, c, x[7], 10L, 1126891415L);
     c = II(c, d, a, b, x[14], 15L, 2878612391L);
     b = II(b, c, d, a, x[5], 21L, 4237533241L);
     a = II(a, b, c, d, x[12], 6L, 1700485571L);
     d = II(d, a, b, c, x[3], 10L, 2399980690L);
     c = II(c, d, a, b, x[10], 15L, 4293915773L);
     b = II(b, c, d, a, x[1], 21L, 2240044497L);
     a = II(a, b, c, d, x[8], 6L, 1873313359L);
     d = II(d, a, b, c, x[15], 10L, 4264355552L);
     c = II(c, d, a, b, x[6], 15L, 2734768916L);
     b = II(b, c, d, a, x[13], 21L, 1309151649L);
     a = II(a, b, c, d, x[4], 6L, 4149444226L);
     d = II(d, a, b, c, x[11], 10L, 3174756917L);
     c = II(c, d, a, b, x[2], 15L, 718787259L);
     b = II(b, c, d, a, x[9], 21L, 3951481745L);
     state[0] += a;
     state[1] += b;
     state[2] += c;
     state[3] += d;
   }
 
   private static void Encode(byte[] output, long[] input, int len)
   {
     int i = 0; for (int j = 0; j < len; j += 4) {
       output[j] = ((byte)(int)(input[i] & 0xFF));
       output[(j + 1)] = ((byte)(int)(input[i] >>> 8 & 0xFF));
       output[(j + 2)] = ((byte)(int)(input[i] >>> 16 & 0xFF));
       output[(j + 3)] = ((byte)(int)(input[i] >>> 24 & 0xFF));
 
       i++;
     }
   }
 
   private static void Decode(long[] output, byte[] input, int len)
   {
     int i = 0; for (int j = 0; j < len; j += 4) {
       output[i] = 
         (b2iu(input[j]) | 
         b2iu(input[(j + 1)]) << 8 | 
         b2iu(input[(j + 2)]) << 16 | 
         b2iu(input[(j + 3)]) << 24);
 
       i++;
     }
   }
 
   private static long b2iu(byte b)
   {
     return b < 0 ? b & 0xFF : b;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.util.MD5
 * JD-Core Version:    0.6.2
 */