 package com.game.xiyou.sky_module;
 
 public class Aes
 {
   private char[][] rcon = { 
     new char[4], 
     { '\001' }, 
     { '\002' }, 
     { '\004' }, 
     { '\b' }, 
     { '\020' }, 
     { ' ' }, 
     { '@' }, 
     { '' }, 
     { '\033' }, 
     { '6' } };
 
   char[] sbox = { 
     'c', '|', 'w', '{', 'ò', 'k', 'o', 'Å', '0', '\001', 'g', '+', 'þ', '×', '«', 'v', 
     'Ê', '', 'É', '}', 'ú', 'Y', 'G', 'ð', '­', 'Ô', '¢', '¯', '', '¤', 'r', 'À', 
     '·', 'ý', '', '&', '6', '?', '÷', 'Ì', '4', '¥', 'å', 'ñ', 'q', 'Ø', '1', '\025', 
     '\004', 'Ç', '#', 'Ã', '\030', '', '\005', '', '\007', '\022', '', 'â', 'ë', '\'', '²', 'u', 
     '\t', '', ',', '\032', '\033', 'n', 'Z', ' ', 'R', ';', 'Ö', '³', ')', 'ã', '/', '', 
     'S', 'Ñ', '\000', 'í', ' ', 'ü', '±', '[', 'j', 'Ë', '¾', '9', 'J', 'L', 'X', 'Ï', 
     'Ð', 'ï', 'ª', 'û', 'C', 'M', '3', '', 'E', 'ù', '\002', '', 'P', '<', '', '¨', 
     'Q', '£', '@', '', '', '', '8', 'õ', '¼', '¶', 'Ú', '!', '\020', 'ÿ', 'ó', 'Ò', 
     'Í', '\f', '\023', 'ì', '_', '', 'D', '\027', 'Ä', '§', '~', '=', 'd', ']', '\031', 's', 
     '`', '', 'O', 'Ü', '"', '*', '', '', 'F', 'î', '¸', '\024', 'Þ', '^', '\013', 'Û', 
     'à', '2', ':', '\n', 'I', '\006', '$', '\\', 'Â', 'Ó', '¬', 'b', '', '', 'ä', 'y', 
     'ç', 'È', '7', 'm', '', 'Õ', 'N', '©', 'l', 'V', 'ô', 'ê', 'e', 'z', '®', '\b', 
     'º', 'x', '%', '.', '\034', '¦', '´', 'Æ', 'è', 'Ý', 't', '\037', 'K', '½', '', '', 
     'p', '>', 'µ', 'f', 'H', '\003', 'ö', '\016', 'a', '5', 'W', '¹', '', 'Á', '\035', '', 
     'á', 'ø', '', '\021', 'i', 'Ù', '', '', '', '\036', '', 'é', 'Î', 'U', '(', 'ß', 
     '', '¡', '', '\r', '¿', 'æ', 'B', 'h', 'A', '', '-', '\017', '°', 'T', '»', '\026' };
 
   char[] isbox = { 
     'R', '\t', 'j', 'Õ', '0', '6', '¥', '8', '¿', '@', '£', '', '', 'ó', '×', 'û', 
     '|', 'ã', '9', '', '', '/', 'ÿ', '', '4', '', 'C', 'D', 'Ä', 'Þ', 'é', 'Ë', 
     'T', '{', '', '2', '¦', 'Â', '#', '=', 'î', 'L', '', '\013', 'B', 'ú', 'Ã', 'N', 
     '\b', '.', '¡', 'f', '(', 'Ù', '$', '²', 'v', '[', '¢', 'I', 'm', '', 'Ñ', '%', 
     'r', 'ø', 'ö', 'd', '', 'h', '', '\026', 'Ô', '¤', '\\', 'Ì', ']', 'e', '¶', '', 
     'l', 'p', 'H', 'P', 'ý', 'í', '¹', 'Ú', '^', '\025', 'F', 'W', '§', '', '', '', 
     '', 'Ø', '«', '\000', '', '¼', 'Ó', '\n', '÷', 'ä', 'X', '\005', '¸', '³', 'E', '\006', 
     'Ð', ',', '\036', '', 'Ê', '?', '\017', '\002', 'Á', '¯', '½', '\003', '\001', '\023', '', 'k', 
     ':', '', '\021', 'A', 'O', 'g', 'Ü', 'ê', '', 'ò', 'Ï', 'Î', 'ð', '´', 'æ', 's', 
     '', '¬', 't', '"', 'ç', '­', '5', '', 'â', 'ù', '7', 'è', '\034', 'u', 'ß', 'n', 
     'G', 'ñ', '\032', 'q', '\035', ')', 'Å', '', 'o', '·', 'b', '\016', 'ª', '\030', '¾', '\033', 
     'ü', 'V', '>', 'K', 'Æ', 'Ò', 'y', ' ', '', 'Û', 'À', 'þ', 'x', 'Í', 'Z', 'ô', 
     '\037', 'Ý', '¨', '3', '', '\007', 'Ç', '1', '±', '\022', '\020', 'Y', '\'', '', 'ì', '_', 
     '`', 'Q', '', '©', '\031', 'µ', 'J', '\r', '-', 'å', 'z', '', '', 'É', '', 'ï', 
     ' ', 'à', ';', 'M', '®', '*', 'õ', '°', 'È', 'ë', '»', '<', '', 'S', '', 'a', 
     '\027', '+', '\004', '~', 'º', 'w', 'Ö', '&', 'á', 'i', '\024', 'c', 'U', '!', '\f', '}' };
   private int nk;
   private int nr;
   private static final int nb = 16;
   private byte[] keys;
   private byte[] data;
 
   public Aes(Aes.KeySize keySize, byte[] keys)
   {
     setNkNr(keySize);
     keyExpansion(keys);
   }
 
   private void setNkNr(Aes.KeySize keySize) {
     this.nk = Aes.KeySize.access$2(keySize);
     this.nr = Aes.KeySize.access$3(keySize);
   }
 
   private void keyExpansion(byte[] inkeys)
   {
     if ((inkeys == null) || (
       (inkeys.length != 16) && (inkeys.length != 24) && (inkeys.length != 32)))
       throw new IllegalArgumentException("keys length out of range{16,24,32}");
     this.keys = new byte[16 * (this.nr + 1)];
     System.arraycopy(inkeys, 0, this.keys, 0, inkeys.length);
     int totalRow = 16 * (this.nr + 1) / 4;
     byte[] tmp = new byte[4];
     int index = 0;
     for (int row = this.nk; row < totalRow; row++)
     {
       index = 4 * (row - 1);
       tmp[0] = this.keys[index];
       tmp[1] = this.keys[(index + 1)];
       tmp[2] = this.keys[(index + 2)];
       tmp[3] = this.keys[(index + 3)];
       if (row % this.nk == 0)
         tmp = xorRcon(row, subWord(rotWord(tmp)));
       else if ((this.nk == 8) && (row % this.nk == 4)) {
         tmp = subWord(tmp);
       }
 
       this.keys[(row * 4)] = ((byte)(this.keys[((row - this.nk) * 4)] ^ tmp[0]));
       this.keys[(row * 4 + 1)] = ((byte)(this.keys[((row - this.nk) * 4 + 1)] ^ tmp[1]));
       this.keys[(row * 4 + 2)] = ((byte)(this.keys[((row - this.nk) * 4 + 2)] ^ tmp[2]));
       this.keys[(row * 4 + 3)] = ((byte)(this.keys[((row - this.nk) * 4 + 3)] ^ tmp[3]));
     }
   }
 
   private void addRoundKey(int row)
   {
     for (int i = 0; i < 4; i++)
     {
       int tmp12_11 = (i * 4);
       byte[] tmp12_6 = this.data; tmp12_6[tmp12_11] = ((byte)(tmp12_6[tmp12_11] ^ this.keys[(row * 16 + 4 * i)]));
       int tmp39_38 = (i * 4 + 1);
       byte[] tmp39_31 = this.data; tmp39_31[tmp39_38] = ((byte)(tmp39_31[tmp39_38] ^ this.keys[(row * 16 + 4 * i + 1)]));
       int tmp68_67 = (i * 4 + 2);
       byte[] tmp68_60 = this.data; tmp68_60[tmp68_67] = ((byte)(tmp68_60[tmp68_67] ^ this.keys[(row * 16 + 4 * i + 2)]));
       int tmp97_96 = (i * 4 + 3);
       byte[] tmp97_89 = this.data; tmp97_89[tmp97_96] = ((byte)(tmp97_89[tmp97_96] ^ this.keys[(row * 16 + 4 * i + 3)]));
     }
   }
 
   private void subBytes()
   {
     for (int i = 0; i < this.data.length; i++)
       this.data[i] = ((byte)this.sbox[(this.data[i] & 0xFF)]);
   }
 
   private void invSubBytes()
   {
     for (int i = 0; i < this.data.length; i++)
       this.data[i] = ((byte)this.isbox[(this.data[i] & 0xFF)]);
   }
 
   private void shiftRows()
   {
     byte[] tmp = new byte[4];
 
     for (int i = 0; i < 4; i++) {
       int n = i * 4;
       tmp[0] = this.data[n];
       tmp[1] = this.data[(n + 1)];
       tmp[2] = this.data[(n + 2)];
       tmp[3] = this.data[(n + 3)];
 
       this.data[n] = tmp[(i % 4)];
       this.data[(n + 1)] = tmp[((1 + i) % 4)];
       this.data[(n + 2)] = tmp[((2 + i) % 4)];
       this.data[(n + 3)] = tmp[((3 + i) % 4)];
     }
   }
 
   private void invShiftRows()
   {
     byte[] tmp = new byte[4];
 
     for (int i = 0; i < 4; i++) {
       int n = i * 4;
       tmp[0] = this.data[n];
       tmp[1] = this.data[(n + 1)];
       tmp[2] = this.data[(n + 2)];
       tmp[3] = this.data[(n + 3)];
 
       this.data[(n + i % 4)] = tmp[0];
       this.data[(n + (1 + i) % 4)] = tmp[1];
       this.data[(n + (2 + i) % 4)] = tmp[2];
       this.data[(n + (3 + i) % 4)] = tmp[3];
     }
   }
 
   private void mixColumns()
   {
     byte[] tmp = new byte[4];
     for (int i = 0; i < 4; i++) {
       tmp[0] = this.data[i];
       tmp[1] = this.data[(i + 4)];
       tmp[2] = this.data[(i + 8)];
       tmp[3] = this.data[(i + 12)];
 
       this.data[i] = ((byte)(gfmulBy02(tmp[0]) ^ gfmulBy03(tmp[1]) ^ gfmulBy01(tmp[2]) ^ gfmulBy01(tmp[3])));
       this.data[(i + 4)] = ((byte)(gfmulBy01(tmp[0]) ^ gfmulBy02(tmp[1]) ^ gfmulBy03(tmp[2]) ^ gfmulBy01(tmp[3])));
       this.data[(i + 8)] = ((byte)(gfmulBy01(tmp[0]) ^ gfmulBy01(tmp[1]) ^ gfmulBy02(tmp[2]) ^ gfmulBy03(tmp[3])));
       this.data[(i + 12)] = ((byte)(gfmulBy03(tmp[0]) ^ gfmulBy01(tmp[1]) ^ gfmulBy01(tmp[2]) ^ gfmulBy02(tmp[3])));
     }
   }
 
   private void invMixColumns()
   {
     byte[] tmp = new byte[4];
     for (int i = 0; i < 4; i++) {
       tmp[0] = this.data[i];
       tmp[1] = this.data[(i + 4)];
       tmp[2] = this.data[(i + 8)];
       tmp[3] = this.data[(i + 12)];
 
       this.data[(i + 0)] = ((byte)(gfmulBy0e(tmp[0]) ^ gfmulBy0b(tmp[1]) ^ gfmulBy0d(tmp[2]) ^ gfmulBy09(tmp[3])));
       this.data[(i + 4)] = ((byte)(gfmulBy09(tmp[0]) ^ gfmulBy0e(tmp[1]) ^ gfmulBy0b(tmp[2]) ^ gfmulBy0d(tmp[3])));
       this.data[(i + 8)] = ((byte)(gfmulBy0d(tmp[0]) ^ gfmulBy09(tmp[1]) ^ gfmulBy0e(tmp[2]) ^ gfmulBy0b(tmp[3])));
       this.data[(i + 12)] = ((byte)(gfmulBy0b(tmp[0]) ^ gfmulBy0d(tmp[1]) ^ gfmulBy09(tmp[2]) ^ gfmulBy0e(tmp[3])));
     }
   }
 
   private byte gfmulBy01(byte value)
   {
     return value;
   }
 
   private byte gfmulBy02(byte value) {
     if (value > 128)
       value = (byte)(value << 1 ^ 0x1B);
     else
       value = (byte)(value << 1);
     return value;
   }
 
   private byte gfmulBy03(byte value) {
     return (byte)(gfmulBy01(value) ^ gfmulBy02(value));
   }
 
   private byte gfmulBy09(byte value) {
     return (byte)(gfmulBy01(value) ^ gfmulBy02(gfmulBy02(gfmulBy02(value))));
   }
   private byte gfmulBy0b(byte value) {
     return (byte)(gfmulBy01(value) ^ gfmulBy02(value) ^ gfmulBy02(gfmulBy02(gfmulBy02(value))));
   }
 
   private byte gfmulBy0d(byte value) {
     return (byte)(gfmulBy01(value) ^ gfmulBy02(gfmulBy02(value)) ^ gfmulBy02(gfmulBy02(gfmulBy02(value))));
   }
 
   private byte gfmulBy0e(byte value) {
     return (byte)(gfmulBy02(value) ^ gfmulBy02(gfmulBy02(value)) ^ gfmulBy02(gfmulBy02(gfmulBy02(value))));
   }
 
   private byte[] rotWord(byte[] word) {
     return new byte[] { word[1], word[2], word[3], word[0] };
   }
 
   private byte[] subWord(byte[] word) {
     return new byte[] { (byte)this.sbox[(word[0] & 0xFF)], (byte)this.sbox[(word[1] & 0xFF)], 
       (byte)this.sbox[(word[2] & 0xFF)], (byte)this.sbox[(word[3] & 0xFF)] };
   }
 
   private byte[] xorRcon(int row, byte[] word) {
     byte[] ret = new byte[4];
     ret[0] = ((byte)(word[0] ^ this.rcon[(row / this.nk)][0]));
     ret[1] = ((byte)(word[1] ^ this.rcon[(row / this.nk)][1]));
     ret[2] = ((byte)(word[2] ^ this.rcon[(row / this.nk)][2]));
     ret[3] = ((byte)(word[3] ^ this.rcon[(row / this.nk)][3]));
     return ret;
   }
 
   public byte[] cipher(byte[] plainText)
   {
     if ((plainText == null) || (plainText.length == 0)) {
       throw new IllegalArgumentException("plainText can not be null");
     }
     byte[] r_data = new byte[plainText.length];
     int d = 0;
     for (d = 0; d < plainText.length - 16; d += 16)
     {
       this.data = new byte[16];
       System.arraycopy(plainText, d, this.data, 0, 16);
 
       addRoundKey(0);
       for (int row = 1; row < this.nr; row++)
       {
         subBytes();
 
         shiftRows();
 
         mixColumns();
 
         addRoundKey(row);
       }
 
       subBytes();
       shiftRows();
       addRoundKey(this.nr);
 
       System.arraycopy(this.data, 0, r_data, d, 16);
     }
 
     if (d < plainText.length)
     {
       System.arraycopy(plainText, d, r_data, d, plainText.length - d);
     }
     return r_data;
   }
 
   public byte[] invCipher(byte[] cipherText)
   {
     if ((cipherText == null) || (cipherText.length == 0))
       throw new IllegalArgumentException("cipherText can not be null");
     byte[] r_data = new byte[cipherText.length];
     int d = 0;
     for (d = 0; d < cipherText.length - 16; d += 16)
     {
       this.data = new byte[16];
       System.arraycopy(cipherText, d, this.data, 0, 16);
 
       addRoundKey(this.nr);
       for (int row = this.nr - 1; row > 0; row--) {
         invShiftRows();
         invSubBytes();
         addRoundKey(row);
         invMixColumns();
       }
 
       invShiftRows();
       invSubBytes();
       addRoundKey(0);
 
       System.arraycopy(this.data, 0, r_data, d, 16);
     }
 
     if (d < cipherText.length)
     {
       System.arraycopy(cipherText, d, r_data, d, cipherText.length - d);
     }
 
     return r_data;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.Aes
 * JD-Core Version:    0.6.2
 */