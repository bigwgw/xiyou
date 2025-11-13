 package com.skymobi.buffer;
 
 import org.apache.mina.core.buffer.IoBuffer;
 
 public class SkymobiBuffer
 {
   public static final Charset DEFAULT_CHARSET = Charset.UTF_8;
   private final IoBuffer buffer;
 
   public static SkymobiBuffer allocate(int len)
   {
     return new SkymobiBuffer(len);
   }
 
   private SkymobiBuffer(int len) {
     this.buffer = IoBuffer.allocate(len);
     this.buffer.setAutoExpand(true);
   }
 
   public byte[] array() {
     return this.buffer.array();
   }
 
   public int position() {
     return this.buffer.position();
   }
 
   private byte[] toUnsignedShort(int paramInt) {
     return toHH(paramInt, 2);
   }
 
   private byte[] toUnsignedInt(long paramInt) {
     return toHH(paramInt, 4);
   }
 
   private byte[] toHH(long paramLong, int paramInt) {
     byte[] arrayOfByte = new byte[paramInt];
 
     for (int i = paramInt - 1; i >= 0; i--) {
       arrayOfByte[i] = ((byte)(int)(paramLong >> (paramInt - i - 1) * 8 & 0xFF));
     }
 
     return arrayOfByte;
   }
 
   private byte toUnsigned(short paramShort) {
     return toHH(paramShort, 1)[0];
   }
 
   public SkymobiBuffer putUnsignedShort(int data)
   {
     this.buffer.put(toUnsignedShort(data));
     return this;
   }
 
   public SkymobiBuffer putInt(int v)
   {
     this.buffer.putInt(v);
     return this;
   }
 
   public SkymobiBuffer putInt(int index, int v) {
     this.buffer.putInt(index, v);
     return this;
   }
 
   public SkymobiBuffer putUnsigned(short data)
   {
     this.buffer.put(toUnsigned(data));
     return this;
   }
 
   public SkymobiBuffer putUnsignedInt(long v) {
     this.buffer.put(toUnsignedInt(v));
     return this;
   }
 
   public SkymobiBuffer putUnsignedInt(int v) {
     this.buffer.put(toUnsignedInt(v));
     return this;
   }
 
   private SkymobiBuffer put(byte paramByte) {
     this.buffer.put(paramByte);
     return this;
   }
 
   private SkymobiBuffer putShort(short paramShort) {
     this.buffer.putShort(paramShort);
     return this;
   }
 
   public SkymobiBuffer put(byte[] paramArrayOfByte) {
     this.buffer.put(paramArrayOfByte);
     return this;
   }
 
   public SkymobiBuffer putPrefixedString(String text, Charset charset) {
     return putPrefixedString(text, 1, charset);
   }
 
   public SkymobiBuffer putPrefixedString(String text, int paramInt, Charset charset)
   {
     char i;
     char i;
     switch (paramInt) {
     case 1:
       i = 'ÿ';
       break;
     case 2:
       i = 65535;
       break;
     default:
       throw new IllegalArgumentException("prefixLength must be 1 or 2");
     }
     char i;
     if (text.length() > i) {
       throw new IllegalArgumentException("The specified string [" + text + "]is too long");
     }
     byte[] arrayOfByte = charset.toBytes(text);
     switch (paramInt) {
     case 1:
       put((byte)arrayOfByte.length);
       break;
     case 2:
       putShort((short)arrayOfByte.length);
     }
 
     return put(arrayOfByte);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.skymobi.buffer.SkymobiBuffer
 * JD-Core Version:    0.6.2
 */