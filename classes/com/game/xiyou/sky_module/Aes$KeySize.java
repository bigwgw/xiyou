 package com.game.xiyou.sky_module;
 
 public enum Aes$KeySize
 {
   Bits128(4, 10), Bits192(6, 12), Bits256(8, 14);
 
   private int nk;
   private int nr;
 
   private Aes$KeySize(int nk, int nr) { this.nk = nk;
     this.nr = nr;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Aes.KeySize
 * JD-Core Version:    0.6.2
 */