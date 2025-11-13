 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.sky_module.pack.Charset;
 import java.io.UnsupportedEncodingException;
 import java.nio.ByteBuffer;
 import java.nio.ByteOrder;
 import org.apache.mina.core.buffer.IoBuffer;
 
 public class SFBuffer
 {
   public static Charset DEFAULT_CHARSET = Charset.GBK;
   private static final byte END_MARK = 0;
   public IoBuffer buffer;
 
   public static SFBuffer allocate(int paramInt)
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = IoBuffer.allocate(paramInt);
     localSlymobiBuffer.buffer.setAutoExpand(true);
     return localSlymobiBuffer;
   }
 
   public static SFBuffer wrap(ByteBuffer paramByteBuffer)
   {
     return wrap(paramByteBuffer, true);
   }
 
   public static SFBuffer wrap(ByteBuffer paramByteBuffer, boolean paramBoolean)
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = IoBuffer.wrap(paramByteBuffer);
     localSlymobiBuffer.buffer.setAutoExpand(paramBoolean);
     return localSlymobiBuffer;
   }
 
   public static SFBuffer wrap(byte[] paramArrayOfByte)
   {
     return wrap(paramArrayOfByte, true);
   }
 
   public static SFBuffer wrap(byte[] paramArrayOfByte, boolean paramBoolean)
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = IoBuffer.wrap(ByteBuffer.wrap(paramArrayOfByte));
     localSlymobiBuffer.buffer.setAutoExpand(paramBoolean);
     return localSlymobiBuffer;
   }
 
   public static SFBuffer wrap(byte[] paramArrayOfByte, int paramInt1, int paramInt2)
   {
     return wrap(paramArrayOfByte, paramInt1, paramInt2, true);
   }
 
   public static SFBuffer wrap(byte[] paramArrayOfByte, int paramInt1, int paramInt2, boolean paramBoolean)
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = IoBuffer.wrap(ByteBuffer.wrap(paramArrayOfByte, paramInt1, paramInt2));
     localSlymobiBuffer.buffer.setAutoExpand(paramBoolean);
     return localSlymobiBuffer;
   }
 
   public ByteBuffer buf()
   {
     return this.buffer.buf();
   }
 
   public int capacity()
   {
     return this.buffer.capacity();
   }
 
   public int position()
   {
     return this.buffer.position();
   }
 
   public SFBuffer position(int paramInt)
   {
     this.buffer.position(paramInt);
     return this;
   }
 
   public int limit()
   {
     return this.buffer.limit();
   }
 
   public SFBuffer limit(int paramInt)
   {
     this.buffer.limit(paramInt);
     return this;
   }
 
   public SFBuffer mark()
   {
     this.buffer.mark();
     return this;
   }
 
   public int markValue()
   {
     return this.buffer.markValue();
   }
 
   public SFBuffer reset()
   {
     this.buffer.reset();
     return this;
   }
 
   public SFBuffer clear()
   {
     this.buffer.clear();
     return this;
   }
 
   public SFBuffer flip()
   {
     this.buffer.flip();
     return this;
   }
 
   public SFBuffer rewind()
   {
     this.buffer.rewind();
     return this;
   }
 
   public int remaining()
   {
     return this.buffer.remaining();
   }
 
   public boolean hasRemaining()
   {
     return this.buffer.hasRemaining();
   }
 
   public SFBuffer duplicate()
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = this.buffer.duplicate();
     return localSlymobiBuffer;
   }
 
   public SFBuffer slice()
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = this.buffer.slice();
     return localSlymobiBuffer;
   }
 
   public SFBuffer slice(int paramInt)
   {
     SFBuffer localSlymobiBuffer = new SFBuffer();
     localSlymobiBuffer.buffer = this.buffer.slice();
     localSlymobiBuffer.limit(paramInt);
     return localSlymobiBuffer;
   }
 
   public SFBuffer sliceNew()
   {
     return sliceNew(limit() - position());
   }
 
   public SFBuffer sliceNew(int paramInt)
   {
     return wrap(array(), position(), paramInt);
   }
 
   public byte[] array()
   {
     return this.buffer.array();
   }
 
   public byte[] arrayToPosition()
   {
     int i = position();
     rewind();
     return getByteArray(i);
   }
 
   public int arrayOffset()
   {
     return this.buffer.arrayOffset();
   }
 
   public byte get()
   {
     return this.buffer.get();
   }
 
   public short getUnsigned()
   {
     return this.buffer.getUnsigned();
   }
 
   public SFBuffer put(byte paramByte)
   {
     this.buffer.put(paramByte);
     return this;
   }
 
   public byte get(int paramInt)
   {
     return this.buffer.get(paramInt);
   }
 
   public short getUnsigned(int paramInt)
   {
     return this.buffer.getUnsigned(paramInt);
   }
 
   public SFBuffer put(int paramInt, byte paramByte)
   {
     this.buffer.put(paramInt, paramByte);
     return this;
   }
 
   public SFBuffer get(byte[] paramArrayOfByte, int paramInt1, int paramInt2)
   {
     this.buffer.get(paramArrayOfByte, paramInt1, paramInt2);
     return this;
   }
 
   public SFBuffer get(byte[] paramArrayOfByte)
   {
     this.buffer.get(paramArrayOfByte);
     return this;
   }
 
   public byte[] getByteArray(int paramInt)
   {
     byte[] arrayOfByte = new byte[paramInt];
     get(arrayOfByte);
     return arrayOfByte;
   }
 
   public SFBuffer put(ByteBuffer paramByteBuffer)
   {
     this.buffer.put(paramByteBuffer);
     return this;
   }
 
   public SFBuffer put(byte[] paramArrayOfByte, int paramInt1, int paramInt2)
   {
     this.buffer.put(paramArrayOfByte, paramInt1, paramInt2);
     return this;
   }
 
   public SFBuffer put(byte[] paramArrayOfByte)
   {
     this.buffer.put(paramArrayOfByte);
     return this;
   }
 
   public SFBuffer compact()
   {
     this.buffer.compact();
     return this;
   }
 
   public ByteOrder order()
   {
     return this.buffer.order();
   }
 
   public SFBuffer order(ByteOrder paramByteOrder)
   {
     this.buffer.order(paramByteOrder);
     return this;
   }
 
   public char getChar()
   {
     return this.buffer.getChar();
   }
 
   public SFBuffer putChar(char paramChar)
   {
     this.buffer.putChar(paramChar);
     return this;
   }
 
   public char getChar(int paramInt)
   {
     return this.buffer.getChar(paramInt);
   }
 
   public SFBuffer putChar(int paramInt, char paramChar)
   {
     this.buffer.putChar(paramInt, paramChar);
     return this;
   }
 
   public short getShort()
   {
     return this.buffer.getShort();
   }
 
   public int getUnsignedShort()
   {
     return this.buffer.getUnsignedShort();
   }
 
   public SFBuffer putShort(short paramShort)
   {
     this.buffer.putShort(paramShort);
     return this;
   }
 
   public SFBuffer putUnsigned(short paramShort)
   {
     this.buffer.put(toUnsigned(paramShort));
     return this;
   }
 
   public short getShort(int paramInt)
   {
     return this.buffer.getShort(paramInt);
   }
 
   public int getUnsignedShort(int paramInt)
   {
     return this.buffer.getUnsignedShort(paramInt);
   }
 
   public SFBuffer putShort(int paramInt, short paramShort)
   {
     this.buffer.putShort(paramInt, paramShort);
     return this;
   }
 
   public SFBuffer putUnsigned(int paramInt, short paramShort)
   {
     this.buffer.put(paramInt, toUnsigned(paramShort));
     return this;
   }
 
   public int getInt()
   {
     return this.buffer.getInt();
   }
 
   public long getUnsignedInt()
   {
     return this.buffer.getUnsignedInt();
   }
 
   public int getMediumInt()
   {
     return this.buffer.getMediumInt();
   }
 
   public int getUnsignedMediumInt()
   {
     return this.buffer.getUnsignedMediumInt();
   }
 
   public int getMediumInt(int paramInt)
   {
     return this.buffer.getMediumInt(paramInt);
   }
 
   public int getUnsignedMediumInt(int paramInt)
   {
     return this.buffer.getUnsignedMediumInt(paramInt);
   }
 
   public SFBuffer putMediumInt(int paramInt)
   {
     this.buffer.putMediumInt(paramInt);
     return this;
   }
 
   public SFBuffer putMediumInt(int paramInt1, int paramInt2)
   {
     this.buffer.putMediumInt(paramInt1, paramInt2);
     return this;
   }
 
   public SFBuffer putInt(int paramInt)
   {
     this.buffer.putInt(paramInt);
     return this;
   }
 
   public SFBuffer putUnsignedShort(int paramInt)
   {
     this.buffer.put(toUnsignedShort(paramInt));
     return this;
   }
 
   public int getInt(int paramInt)
   {
     return this.buffer.getInt(paramInt);
   }
 
   public long getUnsignedInt(int paramInt)
   {
     return this.buffer.getUnsignedInt(paramInt);
   }
 
   public SFBuffer putUnsignedShort(int paramInt1, int paramInt2)
   {
     byte[] arrayOfByte = toUnsignedShort(paramInt2);
     for (int i = 0; i < arrayOfByte.length; i++)
       this.buffer.put(paramInt1 + i, arrayOfByte[i]);
     return this;
   }
 
   public SFBuffer putInt(int paramInt1, int paramInt2)
   {
     this.buffer.putInt(paramInt1, paramInt2);
     return this;
   }
 
   public long getLong()
   {
     return this.buffer.getLong();
   }
 
   public SFBuffer putLong(long paramLong)
   {
     this.buffer.putLong(paramLong);
     return this;
   }
 
   public SFBuffer putUnsignedInt(long paramLong)
   {
     this.buffer.put(toUnsignedInt(paramLong));
     return this;
   }
 
   public long getLong(int paramInt)
   {
     return this.buffer.getLong(paramInt);
   }
 
   public SFBuffer putLong(int paramInt, long paramLong)
   {
     this.buffer.putLong(paramInt, paramLong);
     return this;
   }
 
   public SFBuffer putUnsignedInt(int paramInt, long paramLong)
   {
     byte[] arrayOfByte = toUnsignedInt(paramLong);
     for (int i = 0; i < arrayOfByte.length; i++)
       this.buffer.put(paramInt + i, arrayOfByte[i]);
     return this;
   }
 
   public float getFloat()
   {
     return this.buffer.getFloat();
   }
 
   public SFBuffer putFloat(float paramFloat)
   {
     this.buffer.putFloat(paramFloat);
     return this;
   }
 
   public float getFloat(int paramInt)
   {
     return this.buffer.getFloat(paramInt);
   }
 
   public SFBuffer putFloat(int paramInt, float paramFloat)
   {
     this.buffer.putFloat(paramInt, paramFloat);
     return this;
   }
 
   public double getDouble()
   {
     return this.buffer.getDouble();
   }
 
   public SFBuffer putDouble(double paramDouble)
   {
     this.buffer.putDouble(paramDouble);
     return this;
   }
 
   public double getDouble(int paramInt)
   {
     return this.buffer.getDouble(paramInt);
   }
 
   public SFBuffer putDouble(int paramInt, double paramDouble)
   {
     this.buffer.putDouble(paramInt, paramDouble);
     return this;
   }
 
   public String getPrefixedString()
   {
     return getPrefixedString(1);
   }
 
   public String getPrefixedString(int paramInt)
   {
     return getPrefixedString(paramInt, DEFAULT_CHARSET);
   }
 
   public String getPrefixedString(Charset paramCharset)
   {
     return getPrefixedString(1, paramCharset);
   }
 
   public String getPrefixedString(int paramInt, Charset paramCharset)
   {
     return bufferToPrefixedString(paramInt, paramCharset);
   }
 
   public String getFixupLengthString(int paramInt)
   {
     return getFixupLengthString(paramInt, DEFAULT_CHARSET);
   }
 
   public String getFixupLengthString(int paramInt, Charset paramCharset)
   {
     if (paramInt <= 0)
       throw new IllegalArgumentException("length must be larger than 0");
     return bufferToFixupLengthString(paramInt, paramCharset);
   }
 
   public SFBuffer putPrefixedString(String paramString)
   {
     return putPrefixedString(paramString, 1);
   }
 
   public SFBuffer putPrefixedString(String paramString, int paramInt)
   {
     return putPrefixedString(paramString, paramInt, DEFAULT_CHARSET);
   }
 
   public SFBuffer putPrefixedString(String paramString, Charset paramCharset)
   {
     return putPrefixedString(paramString, 1, paramCharset);
   }
 
   public SFBuffer putPrefixedString(String paramString, int paramInt, Charset paramCharset)
   {
     int i;
     int i;
     switch (paramInt)
     {
     case 1:
       i = 255;
       break;
     case 2:
       i = 65535;
       break;
     default:
       throw new IllegalArgumentException("prefixLength must be 1 or 2");
     }
     int i;
     if (paramString.length() > i)
       throw new IllegalArgumentException("The specified string [" + paramString + "]is too long");
     byte[] arrayOfByte = stringToByte(paramString, paramCharset);
 
     switch (paramInt)
     {
     case 1:
       put((byte)arrayOfByte.length);
       break;
     case 2:
       putShort((short)arrayOfByte.length);
     }
     return put(arrayOfByte);
   }
 
   public SFBuffer putFixupLengthString(String paramString)
   {
     return putFixupLengthString(paramString, DEFAULT_CHARSET);
   }
 
   public SFBuffer putFixupLengthString(String paramString, Charset paramCharset)
   {
     return put(stringToByte(paramString, paramCharset));
   }
 
   public SFBuffer putFixupLengthString(String paramString, int paramInt)
   {
     return putFixupLengthString(paramString, paramInt, DEFAULT_CHARSET);
   }
 
   public SFBuffer putFixupLengthString(String paramString, int paramInt, Charset paramCharset)
   {
     if (paramInt <= 0)
       throw new IllegalArgumentException("length must be larger than 0");
     byte[] arrayOfByte = stringToByte(paramString, paramCharset);
     if (arrayOfByte.length == paramInt)
       return put(arrayOfByte);
     if (arrayOfByte.length > paramInt)
       throw new IllegalArgumentException("The specified string [" + paramString + "]is too long");
     put(arrayOfByte);
     return skip(paramInt - arrayOfByte.length);
   }
 
   public String getString()
   {
     return getString(Charset.GBK);
   }
 
   public String getString(Charset paramCharset)
   {
     int i = position();
     int j = 0;
 
     while (get() != 0)
     {
       j++;
     }
     position(i);
     String str = j > 0 ? getFixupLengthString(j, paramCharset) : "";
     position(i + j + 1);
     return str;
   }
 
   public String getHexDump()
   {
     return this.buffer.getHexDump();
   }
 
   public String getHexDump(int paramInt)
   {
     return this.buffer.getHexDump(paramInt);
   }
 
   public SFBuffer skip(int paramInt)
   {
     this.buffer.skip(paramInt);
     return this;
   }
 
   private String bufferToPrefixedString(int paramInt, Charset paramCharset)
   {
     if ((paramInt < 1) || (paramInt > 2))
       throw new IllegalArgumentException("prefixLength must be 1 or 2");
     return bufferToFixupLengthString(paramInt == 1 ? getUnsigned() : getUnsignedShort(), paramCharset);
   }
 
   private String bufferToFixupLengthString(int paramInt, Charset paramCharset)
   {
     return byteArrayToString(getByteArray(paramInt), paramCharset);
   }
 
   private String byteArrayToString(byte[] paramArrayOfByte, Charset paramCharset)
   {
     try
     {
       return new String(paramArrayOfByte, paramCharset.charsetName()).trim();
     }
     catch (UnsupportedEncodingException localUnsupportedEncodingException)
     {
       localUnsupportedEncodingException.printStackTrace();
     }
     return "";
   }
 
   private byte[] stringToByte(String paramString, Charset paramCharset)
   {
     try
     {
       return paramString.getBytes("GBK");
     }
     catch (UnsupportedEncodingException localUnsupportedEncodingException)
     {
       localUnsupportedEncodingException.printStackTrace();
     }
     return new byte[0];
   }
 
   private byte toUnsigned(short paramShort)
   {
     return toHH(paramShort, 1)[0];
   }
 
   private byte[] toUnsignedShort(int paramInt)
   {
     return toHH(paramInt, 2);
   }
 
   private byte[] toUnsignedInt(long paramLong)
   {
     return toHH(paramLong, 4);
   }
 
   private byte[] toHH(long paramLong, int paramInt)
   {
     byte[] arrayOfByte = new byte[paramInt];
     for (int i = paramInt - 1; i >= 0; i--)
       arrayOfByte[i] = ((byte)(int)(paramLong >> (paramInt - i - 1) * 8 & 0xFF));
     return arrayOfByte;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.SFBuffer
 * JD-Core Version:    0.6.2
 */