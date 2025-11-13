 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Tongguanwendie_Pack extends BasePack
 {
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putPrefixedString("收集全部通关文牒奖励一个[救命毫毛]", 1, getChar(isutf8));
     out.putPrefixedString("30级可领[救命毫毛]", 1, getChar(isutf8));
     out.putUnsigned((short)44);
 
     out.putUnsignedShort(3);
     out.putPrefixedString("蟠桃园", 1, getChar(isutf8));
 
     out.putUnsignedShort(4);
     out.putPrefixedString("瑶池", 1, getChar(isutf8));
 
     out.putUnsignedShort(5);
     out.putPrefixedString("刘家村", 1, getChar(isutf8));
 
     out.putUnsignedShort(6);
     out.putPrefixedString("五行山", 1, getChar(isutf8));
 
     out.putUnsignedShort(19);
     out.putPrefixedString("陈塘关", 1, getChar(isutf8));
 
     out.putUnsignedShort(20);
     out.putPrefixedString("东海", 1, getChar(isutf8));
 
     out.putUnsignedShort(21);
     out.putPrefixedString("东海龙宫", 1, getChar(isutf8));
 
     out.putUnsignedShort(22);
     out.putPrefixedString("龙宫宝库", 1, getChar(isutf8));
 
     out.putUnsignedShort(23);
     out.putPrefixedString("花果山前山", 1, getChar(isutf8));
 
     out.putUnsignedShort(24);
     out.putPrefixedString("水帘洞", 1, getChar(isutf8));
 
     out.putUnsignedShort(29);
     out.putPrefixedString("南天门", 1, getChar(isutf8));
 
     out.putUnsignedShort(30);
     out.putPrefixedString("长安城", 1, getChar(isutf8));
 
     out.putUnsignedShort(8);
     out.putPrefixedString("观音禅院", 1, getChar(isutf8));
 
     out.putUnsignedShort(10);
     out.putPrefixedString("高老庄", 1, getChar(isutf8));
 
     out.putUnsignedShort(11);
     out.putPrefixedString("浮屠山", 1, getChar(isutf8));
 
     out.putUnsignedShort(12);
     out.putPrefixedString("流沙河", 1, getChar(isutf8));
 
     out.putUnsignedShort(13);
     out.putPrefixedString("五庄观", 1, getChar(isutf8));
 
     out.putUnsignedShort(14);
     out.putPrefixedString("白骨洞", 1, getChar(isutf8));
 
     out.putUnsignedShort(15);
     out.putPrefixedString("黑松林", 1, getChar(isutf8));
 
     out.putUnsignedShort(2016);
     out.putPrefixedString("宝象国", 1, getChar(isutf8));
 
     out.putUnsignedShort(17);
     out.putPrefixedString("平顶山", 1, getChar(isutf8));
 
     out.putUnsignedShort(18);
     out.putPrefixedString("乌鸡国", 1, getChar(isutf8));
 
     out.putUnsignedShort(31);
     out.putPrefixedString("鹰愁涧", 1, getChar(isutf8));
 
     out.putUnsignedShort(32);
     out.putPrefixedString("黑熊洞", 1, getChar(isutf8));
 
     out.putUnsignedShort(33);
     out.putPrefixedString("黄风岭", 1, getChar(isutf8));
 
     out.putUnsignedShort(34);
     out.putPrefixedString("地府", 1, getChar(isutf8));
 
     out.putUnsignedShort(35);
     out.putPrefixedString("珞珈山", 1, getChar(isutf8));
 
     out.putUnsignedShort(2036);
     out.putPrefixedString("方寸山", 1, getChar(isutf8));
 
     out.putUnsignedShort(37);
     out.putPrefixedString("白虎岭", 1, getChar(isutf8));
 
     out.putUnsignedShort(38);
     out.putPrefixedString("练功一场", 1, getChar(isutf8));
 
     out.putUnsignedShort(39);
     out.putPrefixedString("练功二场", 1, getChar(isutf8));
 
     out.putUnsignedShort(40);
     out.putPrefixedString("练功三场", 1, getChar(isutf8));
 
     out.putUnsignedShort(41);
     out.putPrefixedString("教派预选赛", 1, getChar(isutf8));
 
     out.putUnsignedShort(42);
     out.putPrefixedString("武神台", 1, getChar(isutf8));
 
     out.putUnsignedShort(43);
     out.putPrefixedString("蟠桃园", 1, getChar(isutf8));
 
     out.putUnsignedShort(44);
     out.putPrefixedString("花果山后山", 1, getChar(isutf8));
 
     out.putUnsignedShort(45);
     out.putPrefixedString("离恨天", 1, getChar(isutf8));
 
     out.putUnsignedShort(46);
     out.putPrefixedString("教派决赛", 1, getChar(isutf8));
 
     out.putUnsignedShort(59);
     out.putPrefixedString("阴阳界", 1, getChar(isutf8));
 
     out.putUnsignedShort(60);
     out.putPrefixedString("奈何桥", 1, getChar(isutf8));
 
     out.putUnsignedShort(61);
     out.putPrefixedString("阎罗殿", 1, getChar(isutf8));
 
     out.putUnsignedShort(85);
     out.putPrefixedString("宝象国库", 1, getChar(isutf8));
 
     out.putUnsignedShort(25);
     out.putPrefixedString("火云洞", 1, getChar(isutf8));
 
     out.putUnsignedShort(9);
     out.putPrefixedString("枯松涧", 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Tongguanwendie_Pack
 * JD-Core Version:    0.6.2
 */