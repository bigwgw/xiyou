 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class ZFBKey_Pack extends BasePack
 {
   public static final String PARTNER0 = "2021002129677400";
   public static final String PARTNER1 = "2021002129677400";
   public static final String RSA_PRIVATE0 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwXocEt+7yIzyayvcUjjh3zfmWiDigfYR3CEb337uJBgdM1vgTaSF/ud9lX9H45j+CbofYHFNHXtRafJNswD+zLuN7hWzFcFgsoHPZmMGjz6U82uzNM2cc1rKOHCTLFXp+QwVFn9FXtC5oqaSvZwGiK0j20VhXNYfa/Trs2SG4sFwzotqBzLyb1dNEO+P8yErjhB5gTfAlRQJBh8o7V/NH2QzRzdrKLCXNd6sWyJjwpneWxX+SmXJFO7fQp3j4WVcdbb+z+4fOIcR6fByx43cJqUQRJc6e/MR0lmYXPdcx+Yg8TuSg2T+rvSJNx949fYu81KKOET0Io+SazA83WbVOQIDAQAB";
   public static final String RSA_PRIVATE1 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwXocEt+7yIzyayvcUjjh3zfmWiDigfYR3CEb337uJBgdM1vgTaSF/ud9lX9H45j+CbofYHFNHXtRafJNswD+zLuN7hWzFcFgsoHPZmMGjz6U82uzNM2cc1rKOHCTLFXp+QwVFn9FXtC5oqaSvZwGiK0j20VhXNYfa/Trs2SG4sFwzotqBzLyb1dNEO+P8yErjhB5gTfAlRQJBh8o7V/NH2QzRzdrKLCXNd6sWyJjwpneWxX+SmXJFO7fQp3j4WVcdbb+z+4fOIcR6fByx43cJqUQRJc6e/MR0lmYXPdcx+Yg8TuSg2T+rvSJNx949fYu81KKOET0Io+SazA83WbVOQIDAQAB";
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     if (SanGuoUtil.getZFBKey() == 0) {
       out.putPrefixedString("2021002129677400", 1, getChar(isutf8));
       out.putPrefixedString("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwXocEt+7yIzyayvcUjjh3zfmWiDigfYR3CEb337uJBgdM1vgTaSF/ud9lX9H45j+CbofYHFNHXtRafJNswD+zLuN7hWzFcFgsoHPZmMGjz6U82uzNM2cc1rKOHCTLFXp+QwVFn9FXtC5oqaSvZwGiK0j20VhXNYfa/Trs2SG4sFwzotqBzLyb1dNEO+P8yErjhB5gTfAlRQJBh8o7V/NH2QzRzdrKLCXNd6sWyJjwpneWxX+SmXJFO7fQp3j4WVcdbb+z+4fOIcR6fByx43cJqUQRJc6e/MR0lmYXPdcx+Yg8TuSg2T+rvSJNx949fYu81KKOET0Io+SazA83WbVOQIDAQAB", 2, getChar(isutf8));
     } else {
       out.putPrefixedString("2021002129677400", 1, getChar(isutf8));
       out.putPrefixedString("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwXocEt+7yIzyayvcUjjh3zfmWiDigfYR3CEb337uJBgdM1vgTaSF/ud9lX9H45j+CbofYHFNHXtRafJNswD+zLuN7hWzFcFgsoHPZmMGjz6U82uzNM2cc1rKOHCTLFXp+QwVFn9FXtC5oqaSvZwGiK0j20VhXNYfa/Trs2SG4sFwzotqBzLyb1dNEO+P8yErjhB5gTfAlRQJBh8o7V/NH2QzRzdrKLCXNd6sWyJjwpneWxX+SmXJFO7fQp3j4WVcdbb+z+4fOIcR6fByx43cJqUQRJc6e/MR0lmYXPdcx+Yg8TuSg2T+rvSJNx949fYu81KKOET0Io+SazA83WbVOQIDAQAB", 2, getChar(isutf8));
     }
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.ZFBKey_Pack
 * JD-Core Version:    0.6.2
 */