package b.l.a;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final c[] A;
    public static final c B;
    public static final c[] C;
    public static final c[] D;
    public static final c[] E;
    public static final c[] F;
    public static final c[][] G;
    public static final c[] H;
    public static final HashMap<Integer, c>[] I;
    public static final HashMap<String, c>[] J;
    public static final HashSet<String> K;
    public static final HashMap<Integer, Integer> L;
    public static final Charset M;
    public static final byte[] N;
    public static SimpleDateFormat s;
    public static final c[] w;
    public static final c[] x;
    public static final c[] y;
    public static final c[] z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager.AssetInputStream f1628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, b>[] f1630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set<Integer> f1631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteOrder f1632e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public static final List<Integer> l = Arrays.asList(1, 6, 3, 8);
    public static final List<Integer> m = Arrays.asList(2, 7, 4, 5);
    public static final int[] n = {8, 8, 8};
    public static final int[] o = {8};
    public static final byte[] p = {-1, -40, -1};
    public static final byte[] q = {79, 76, 89, 77, 80, 0};
    public static final byte[] r = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final String[] t = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    public static final int[] u = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] v = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: b.l.a.a$a, reason: collision with other inner class name */
    public static class C0036a extends InputStream implements DataInput {
        public static final ByteOrder f = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder g = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public DataInputStream f1633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteOrder f1634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1636e;

        public C0036a(InputStream inputStream) {
            this.f1634c = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f1633b = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.f1635d = iAvailable;
            this.f1636e = 0;
            this.f1633b.mark(iAvailable);
        }

        public C0036a(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        public long a() {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f1633b.available();
        }

        public void c(long j) throws IOException {
            int i = this.f1636e;
            if (i > j) {
                this.f1636e = 0;
                this.f1633b.reset();
                this.f1633b.mark(this.f1635d);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public int read() {
            this.f1636e++;
            return this.f1633b.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f1633b.read(bArr, i, i2);
            this.f1636e += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f1636e++;
            return this.f1633b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws EOFException {
            int i = this.f1636e + 1;
            this.f1636e = i;
            if (i > this.f1635d) {
                throw new EOFException();
            }
            int i2 = this.f1633b.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f1636e += 2;
            return this.f1633b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.f1636e + bArr.length;
            this.f1636e = length;
            if (length > this.f1635d) {
                throw new EOFException();
            }
            if (this.f1633b.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f1636e + i2;
            this.f1636e = i3;
            if (i3 > this.f1635d) {
                throw new EOFException();
            }
            if (this.f1633b.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i = this.f1636e + 4;
            this.f1636e = i;
            if (i > this.f1635d) {
                throw new EOFException();
            }
            int i2 = this.f1633b.read();
            int i3 = this.f1633b.read();
            int i4 = this.f1633b.read();
            int i5 = this.f1633b.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1634c;
            if (byteOrder == f) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Invalid byte order: ");
            sbJ.append(this.f1634c);
            throw new IOException(sbJ.toString());
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i = this.f1636e + 8;
            this.f1636e = i;
            if (i > this.f1635d) {
                throw new EOFException();
            }
            int i2 = this.f1633b.read();
            int i3 = this.f1633b.read();
            int i4 = this.f1633b.read();
            int i5 = this.f1633b.read();
            int i6 = this.f1633b.read();
            int i7 = this.f1633b.read();
            int i8 = this.f1633b.read();
            int i9 = this.f1633b.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1634c;
            if (byteOrder == f) {
                return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
            }
            if (byteOrder == g) {
                return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
            }
            StringBuilder sbJ = c.a.a.a.a.j("Invalid byte order: ");
            sbJ.append(this.f1634c);
            throw new IOException(sbJ.toString());
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i = this.f1636e + 2;
            this.f1636e = i;
            if (i > this.f1635d) {
                throw new EOFException();
            }
            int i2 = this.f1633b.read();
            int i3 = this.f1633b.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1634c;
            if (byteOrder == f) {
                return (short) ((i3 << 8) + i2);
            }
            if (byteOrder == g) {
                return (short) ((i2 << 8) + i3);
            }
            StringBuilder sbJ = c.a.a.a.a.j("Invalid byte order: ");
            sbJ.append(this.f1634c);
            throw new IOException(sbJ.toString());
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f1636e += 2;
            return this.f1633b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f1636e++;
            return this.f1633b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i = this.f1636e + 2;
            this.f1636e = i;
            if (i > this.f1635d) {
                throw new EOFException();
            }
            int i2 = this.f1633b.read();
            int i3 = this.f1633b.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1634c;
            if (byteOrder == f) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == g) {
                return (i2 << 8) + i3;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Invalid byte order: ");
            sbJ.append(this.f1634c);
            throw new IOException(sbJ.toString());
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int iMin = Math.min(i, this.f1635d - this.f1636e);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.f1633b.skipBytes(iMin - iSkipBytes);
            }
            this.f1636e += iSkipBytes;
            return iSkipBytes;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f1639c;

        public b(int i, int i2, byte[] bArr) {
            this.f1637a = i;
            this.f1638b = i2;
            this.f1639c = bArr;
        }

        public static b a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.M);
            return new b(2, bytes.length, bytes);
        }

        public static b b(long j, ByteOrder byteOrder) {
            long[] jArr = {j};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.u[4] * 1]);
            byteBufferWrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                byteBufferWrap.putInt((int) jArr[i]);
            }
            return new b(4, 1, byteBufferWrap.array());
        }

        public static b c(d dVar, ByteOrder byteOrder) {
            d[] dVarArr = {dVar};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.u[5] * 1]);
            byteBufferWrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                d dVar2 = dVarArr[i];
                byteBufferWrap.putInt((int) dVar2.f1644a);
                byteBufferWrap.putInt((int) dVar2.f1645b);
            }
            return new b(5, 1, byteBufferWrap.array());
        }

        public static b d(int i, ByteOrder byteOrder) {
            int[] iArr = {i};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.u[3] * 1]);
            byteBufferWrap.order(byteOrder);
            for (int i2 = 0; i2 < 1; i2++) {
                byteBufferWrap.putShort((short) iArr[i2]);
            }
            return new b(3, 1, byteBufferWrap.array());
        }

        public double e(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objH instanceof String) {
                return Double.parseDouble((String) objH);
            }
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objH instanceof int[]) {
                int[] iArr = (int[]) objH;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objH instanceof double[]) {
                double[] dArr = (double[]) objH;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objH instanceof d[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            d[] dVarArr = (d[]) objH;
            if (dVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            d dVar = dVarArr[0];
            return dVar.f1644a / dVar.f1645b;
        }

        public int f(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objH instanceof String) {
                return Integer.parseInt((String) objH);
            }
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objH instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objH;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String g(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                return null;
            }
            if (objH instanceof String) {
                return (String) objH;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objH instanceof int[]) {
                int[] iArr = (int[]) objH;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objH instanceof double[]) {
                double[] dArr = (double[]) objH;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objH instanceof d[])) {
                return null;
            }
            d[] dVarArr = (d[]) objH;
            while (i < dVarArr.length) {
                sb.append(dVarArr[i].f1644a);
                sb.append('/');
                sb.append(dVarArr[i].f1645b);
                i++;
                if (i != dVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:174:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x019f: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:152:0x019f */
        public Object h(ByteOrder byteOrder) throws Throwable {
            C0036a c0036a;
            InputStream inputStream;
            byte b2;
            byte[] bArr;
            InputStream inputStream2 = null;
            try {
                try {
                    c0036a = new C0036a(this.f1639c);
                    try {
                        c0036a.f1634c = byteOrder;
                        boolean z = true;
                        int length = 0;
                        switch (this.f1637a) {
                            case 1:
                            case 6:
                                byte[] bArr2 = this.f1639c;
                                if (bArr2.length != 1 || bArr2[0] < 0 || bArr2[0] > 1) {
                                    String str = new String(this.f1639c, a.M);
                                    try {
                                        c0036a.close();
                                        break;
                                    } catch (IOException e2) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (this.f1639c[0] + 48)});
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f1638b >= a.v.length) {
                                    int i = 0;
                                    while (true) {
                                        bArr = a.v;
                                        if (i < bArr.length) {
                                            if (this.f1639c[i] != bArr[i]) {
                                                z = false;
                                            } else {
                                                i++;
                                            }
                                        }
                                    }
                                    if (z) {
                                        length = bArr.length;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f1638b && (b2 = this.f1639c[length]) != 0) {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.f1638b];
                                while (length < this.f1638b) {
                                    iArr[length] = c0036a.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f1638b];
                                while (length < this.f1638b) {
                                    jArr[length] = c0036a.a();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return jArr;
                            case 5:
                                d[] dVarArr = new d[this.f1638b];
                                while (length < this.f1638b) {
                                    dVarArr[length] = new d(c0036a.a(), c0036a.a());
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return dVarArr;
                            case 8:
                                int[] iArr2 = new int[this.f1638b];
                                while (length < this.f1638b) {
                                    iArr2[length] = c0036a.readShort();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f1638b];
                                while (length < this.f1638b) {
                                    iArr3[length] = c0036a.readInt();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return iArr3;
                            case 10:
                                d[] dVarArr2 = new d[this.f1638b];
                                while (length < this.f1638b) {
                                    dVarArr2[length] = new d(c0036a.readInt(), c0036a.readInt());
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return dVarArr2;
                            case 11:
                                double[] dArr = new double[this.f1638b];
                                while (length < this.f1638b) {
                                    dArr[length] = c0036a.readFloat();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f1638b];
                                while (length < this.f1638b) {
                                    dArr2[length] = c0036a.readDouble();
                                    length++;
                                }
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return dArr2;
                            default:
                                try {
                                    c0036a.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return null;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0036a != null) {
                            try {
                                c0036a.close();
                            } catch (IOException e15) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e16) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                        }
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
                c0036a = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("(");
            sbJ.append(a.t[this.f1637a]);
            sbJ.append(", data length:");
            sbJ.append(this.f1639c.length);
            sbJ.append(")");
            return sbJ.toString();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1643d;

        public c(String str, int i, int i2) {
            this.f1641b = str;
            this.f1640a = i;
            this.f1642c = i2;
            this.f1643d = -1;
        }

        public c(String str, int i, int i2, int i3) {
            this.f1641b = str;
            this.f1640a = i;
            this.f1642c = i2;
            this.f1643d = i3;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1645b;

        public d(long j, long j2) {
            if (j2 == 0) {
                this.f1644a = 0L;
                this.f1645b = 1L;
            } else {
                this.f1644a = j;
                this.f1645b = j2;
            }
        }

        public String toString() {
            return this.f1644a + "/" + this.f1645b;
        }
    }

    static {
        c[] cVarArr = {new c("NewSubfileType", 254, 4), new c("SubfileType", 255, 4), new c("ImageWidth", 256, 3, 4), new c("ImageLength", 257, 3, 4), new c("BitsPerSample", 258, 3), new c("Compression", 259, 3), new c("PhotometricInterpretation", 262, 3), new c("ImageDescription", 270, 2), new c("Make", 271, 2), new c("Model", 272, 2), new c("StripOffsets", 273, 3, 4), new c("Orientation", 274, 3), new c("SamplesPerPixel", 277, 3), new c("RowsPerStrip", 278, 3, 4), new c("StripByteCounts", 279, 3, 4), new c("XResolution", 282, 5), new c("YResolution", 283, 5), new c("PlanarConfiguration", 284, 3), new c("ResolutionUnit", 296, 3), new c("TransferFunction", 301, 3), new c("Software", 305, 2), new c("DateTime", 306, 2), new c("Artist", 315, 2), new c("WhitePoint", 318, 5), new c("PrimaryChromaticities", 319, 5), new c("SubIFDPointer", 330, 4), new c("JPEGInterchangeFormat", 513, 4), new c("JPEGInterchangeFormatLength", 514, 4), new c("YCbCrCoefficients", 529, 5), new c("YCbCrSubSampling", 530, 3), new c("YCbCrPositioning", 531, 3), new c("ReferenceBlackWhite", 532, 5), new c("Copyright", 33432, 2), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("SensorTopBorder", 4, 4), new c("SensorLeftBorder", 5, 4), new c("SensorBottomBorder", 6, 4), new c("SensorRightBorder", 7, 4), new c("ISO", 23, 3), new c("JpgFromRaw", 46, 7)};
        w = cVarArr;
        c[] cVarArr2 = {new c("ExposureTime", 33434, 5), new c("FNumber", 33437, 5), new c("ExposureProgram", 34850, 3), new c("SpectralSensitivity", 34852, 2), new c("PhotographicSensitivity", 34855, 3), new c("OECF", 34856, 7), new c("ExifVersion", 36864, 2), new c("DateTimeOriginal", 36867, 2), new c("DateTimeDigitized", 36868, 2), new c("ComponentsConfiguration", 37121, 7), new c("CompressedBitsPerPixel", 37122, 5), new c("ShutterSpeedValue", 37377, 10), new c("ApertureValue", 37378, 5), new c("BrightnessValue", 37379, 10), new c("ExposureBiasValue", 37380, 10), new c("MaxApertureValue", 37381, 5), new c("SubjectDistance", 37382, 5), new c("MeteringMode", 37383, 3), new c("LightSource", 37384, 3), new c("Flash", 37385, 3), new c("FocalLength", 37386, 5), new c("SubjectArea", 37396, 3), new c("MakerNote", 37500, 7), new c("UserComment", 37510, 7), new c("SubSecTime", 37520, 2), new c("SubSecTimeOriginal", 37521, 2), new c("SubSecTimeDigitized", 37522, 2), new c("FlashpixVersion", 40960, 7), new c("ColorSpace", 40961, 3), new c("PixelXDimension", 40962, 3, 4), new c("PixelYDimension", 40963, 3, 4), new c("RelatedSoundFile", 40964, 2), new c("InteroperabilityIFDPointer", 40965, 4), new c("FlashEnergy", 41483, 5), new c("SpatialFrequencyResponse", 41484, 7), new c("FocalPlaneXResolution", 41486, 5), new c("FocalPlaneYResolution", 41487, 5), new c("FocalPlaneResolutionUnit", 41488, 3), new c("SubjectLocation", 41492, 3), new c("ExposureIndex", 41493, 5), new c("SensingMethod", 41495, 3), new c("FileSource", 41728, 7), new c("SceneType", 41729, 7), new c("CFAPattern", 41730, 7), new c("CustomRendered", 41985, 3), new c("ExposureMode", 41986, 3), new c("WhiteBalance", 41987, 3), new c("DigitalZoomRatio", 41988, 5), new c("FocalLengthIn35mmFilm", 41989, 3), new c("SceneCaptureType", 41990, 3), new c("GainControl", 41991, 3), new c("Contrast", 41992, 3), new c("Saturation", 41993, 3), new c("Sharpness", 41994, 3), new c("DeviceSettingDescription", 41995, 7), new c("SubjectDistanceRange", 41996, 3), new c("ImageUniqueID", 42016, 2), new c("DNGVersion", 50706, 1), new c("DefaultCropSize", 50720, 3, 4)};
        x = cVarArr2;
        c[] cVarArr3 = {new c("GPSVersionID", 0, 1), new c("GPSLatitudeRef", 1, 2), new c("GPSLatitude", 2, 5), new c("GPSLongitudeRef", 3, 2), new c("GPSLongitude", 4, 5), new c("GPSAltitudeRef", 5, 1), new c("GPSAltitude", 6, 5), new c("GPSTimeStamp", 7, 5), new c("GPSSatellites", 8, 2), new c("GPSStatus", 9, 2), new c("GPSMeasureMode", 10, 2), new c("GPSDOP", 11, 5), new c("GPSSpeedRef", 12, 2), new c("GPSSpeed", 13, 5), new c("GPSTrackRef", 14, 2), new c("GPSTrack", 15, 5), new c("GPSImgDirectionRef", 16, 2), new c("GPSImgDirection", 17, 5), new c("GPSMapDatum", 18, 2), new c("GPSDestLatitudeRef", 19, 2), new c("GPSDestLatitude", 20, 5), new c("GPSDestLongitudeRef", 21, 2), new c("GPSDestLongitude", 22, 5), new c("GPSDestBearingRef", 23, 2), new c("GPSDestBearing", 24, 5), new c("GPSDestDistanceRef", 25, 2), new c("GPSDestDistance", 26, 5), new c("GPSProcessingMethod", 27, 7), new c("GPSAreaInformation", 28, 7), new c("GPSDateStamp", 29, 2), new c("GPSDifferential", 30, 3)};
        y = cVarArr3;
        c[] cVarArr4 = {new c("InteroperabilityIndex", 1, 2)};
        z = cVarArr4;
        c[] cVarArr5 = {new c("NewSubfileType", 254, 4), new c("SubfileType", 255, 4), new c("ThumbnailImageWidth", 256, 3, 4), new c("ThumbnailImageLength", 257, 3, 4), new c("BitsPerSample", 258, 3), new c("Compression", 259, 3), new c("PhotometricInterpretation", 262, 3), new c("ImageDescription", 270, 2), new c("Make", 271, 2), new c("Model", 272, 2), new c("StripOffsets", 273, 3, 4), new c("Orientation", 274, 3), new c("SamplesPerPixel", 277, 3), new c("RowsPerStrip", 278, 3, 4), new c("StripByteCounts", 279, 3, 4), new c("XResolution", 282, 5), new c("YResolution", 283, 5), new c("PlanarConfiguration", 284, 3), new c("ResolutionUnit", 296, 3), new c("TransferFunction", 301, 3), new c("Software", 305, 2), new c("DateTime", 306, 2), new c("Artist", 315, 2), new c("WhitePoint", 318, 5), new c("PrimaryChromaticities", 319, 5), new c("SubIFDPointer", 330, 4), new c("JPEGInterchangeFormat", 513, 4), new c("JPEGInterchangeFormatLength", 514, 4), new c("YCbCrCoefficients", 529, 5), new c("YCbCrSubSampling", 530, 3), new c("YCbCrPositioning", 531, 3), new c("ReferenceBlackWhite", 532, 5), new c("Copyright", 33432, 2), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("DNGVersion", 50706, 1), new c("DefaultCropSize", 50720, 3, 4)};
        A = cVarArr5;
        B = new c("StripOffsets", 273, 3);
        c[] cVarArr6 = {new c("ThumbnailImage", 256, 7), new c("CameraSettingsIFDPointer", 8224, 4), new c("ImageProcessingIFDPointer", 8256, 4)};
        C = cVarArr6;
        c[] cVarArr7 = {new c("PreviewImageStart", 257, 4), new c("PreviewImageLength", 258, 4)};
        D = cVarArr7;
        c[] cVarArr8 = {new c("AspectFrame", 4371, 3)};
        E = cVarArr8;
        c[] cVarArr9 = {new c("ColorSpace", 55, 3)};
        F = cVarArr9;
        c[][] cVarArr10 = {cVarArr, cVarArr2, cVarArr3, cVarArr4, cVarArr5, cVarArr, cVarArr6, cVarArr7, cVarArr8, cVarArr9};
        G = cVarArr10;
        H = new c[]{new c("SubIFDPointer", 330, 4), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("InteroperabilityIFDPointer", 40965, 4), new c("CameraSettingsIFDPointer", 8224, 1), new c("ImageProcessingIFDPointer", 8256, 1)};
        I = new HashMap[cVarArr10.length];
        J = new HashMap[cVarArr10.length];
        K = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        L = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        s = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            c[][] cVarArr11 = G;
            if (i >= cVarArr11.length) {
                HashMap<Integer, Integer> map = L;
                c[] cVarArr12 = H;
                map.put(Integer.valueOf(cVarArr12[0].f1640a), 5);
                map.put(Integer.valueOf(cVarArr12[1].f1640a), 1);
                map.put(Integer.valueOf(cVarArr12[2].f1640a), 2);
                map.put(Integer.valueOf(cVarArr12[3].f1640a), 3);
                map.put(Integer.valueOf(cVarArr12[4].f1640a), 7);
                map.put(Integer.valueOf(cVarArr12[5].f1640a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            I[i] = new HashMap<>();
            J[i] = new HashMap<>();
            for (c cVar : cVarArr11[i]) {
                I[i].put(Integer.valueOf(cVar.f1640a), cVar);
                J[i].put(cVar.f1641b, cVar);
            }
            i++;
        }
    }

    public a(InputStream inputStream) {
        c[][] cVarArr = G;
        this.f1630c = new HashMap[cVarArr.length];
        this.f1631d = new HashSet(cVarArr.length);
        this.f1632e = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null");
        }
        this.f1628a = inputStream instanceof AssetManager.AssetInputStream ? (AssetManager.AssetInputStream) inputStream : null;
        for (int i = 0; i < G.length; i++) {
            try {
                this.f1630c[i] = new HashMap<>();
            } catch (IOException unused) {
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.f1629b = f(bufferedInputStream);
        C0036a c0036a = new C0036a(bufferedInputStream);
        switch (this.f1629b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                i(c0036a);
                break;
            case 4:
                e(c0036a, 0, 0);
                break;
            case 7:
                g(c0036a);
                break;
            case 9:
                h(c0036a);
                break;
            case 10:
                j(c0036a);
                break;
        }
        p(c0036a);
        a();
    }

    public static long[] b(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public final void a() {
        String strC = c("DateTimeOriginal");
        if (strC != null && c("DateTime") == null) {
            this.f1630c[0].put("DateTime", b.a(strC));
        }
        if (c("ImageWidth") == null) {
            this.f1630c[0].put("ImageWidth", b.b(0L, this.f1632e));
        }
        if (c("ImageLength") == null) {
            this.f1630c[0].put("ImageLength", b.b(0L, this.f1632e));
        }
        if (c("Orientation") == null) {
            this.f1630c[0].put("Orientation", b.b(0L, this.f1632e));
        }
        if (c("LightSource") == null) {
            this.f1630c[1].put("LightSource", b.b(0L, this.f1632e));
        }
    }

    public String c(String str) {
        String string;
        b bVarD = d(str);
        if (bVarD != null) {
            if (!K.contains(str)) {
                return bVarD.g(this.f1632e);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = bVarD.f1637a;
                if (i == 5 || i == 10) {
                    d[] dVarArr = (d[]) bVarD.h(this.f1632e);
                    if (dVarArr != null && dVarArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (dVarArr[0].f1644a / dVarArr[0].f1645b)), Integer.valueOf((int) (dVarArr[1].f1644a / dVarArr[1].f1645b)), Integer.valueOf((int) (dVarArr[2].f1644a / dVarArr[2].f1645b)));
                    }
                    StringBuilder sbJ = c.a.a.a.a.j("Invalid GPS Timestamp array. array=");
                    sbJ.append(Arrays.toString(dVarArr));
                    string = sbJ.toString();
                } else {
                    StringBuilder sbJ2 = c.a.a.a.a.j("GPS Timestamp format is not rational. format=");
                    sbJ2.append(bVarD.f1637a);
                    string = sbJ2.toString();
                }
                Log.w("ExifInterface", string);
                return null;
            }
            try {
                return Double.toString(bVarD.e(this.f1632e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final b d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < G.length; i++) {
            b bVar = this.f1630c[i].get(str);
            if (bVar != null) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0087 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(b.l.a.a.C0036a r10, int r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.e(b.l.a.a$a, int, int):void");
    }

    public final int f(BufferedInputStream bufferedInputStream) throws IOException {
        boolean z2;
        boolean z3;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = p;
            if (i >= bArr2.length) {
                z2 = true;
                break;
            }
            if (bArr[i] != bArr2[i]) {
                z2 = false;
                break;
            }
            i++;
        }
        if (z2) {
            return 4;
        }
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        int i2 = 0;
        while (true) {
            if (i2 >= bytes.length) {
                z3 = true;
                break;
            }
            if (bArr[i2] != bytes[i2]) {
                z3 = false;
                break;
            }
            i2++;
        }
        if (z3) {
            return 9;
        }
        C0036a c0036a = new C0036a(bArr);
        ByteOrder byteOrderN = n(c0036a);
        this.f1632e = byteOrderN;
        c0036a.f1634c = byteOrderN;
        short s2 = c0036a.readShort();
        c0036a.close();
        if (s2 == 20306 || s2 == 21330) {
            return 7;
        }
        C0036a c0036a2 = new C0036a(bArr);
        ByteOrder byteOrderN2 = n(c0036a2);
        this.f1632e = byteOrderN2;
        c0036a2.f1634c = byteOrderN2;
        short s3 = c0036a2.readShort();
        c0036a2.close();
        return s3 == 85 ? 10 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public final void g(C0036a c0036a) throws Throwable {
        b bVar;
        b bVar2;
        b bVar3;
        int[] iArr;
        long j;
        i(c0036a);
        b bVar4 = this.f1630c[1].get("MakerNote");
        if (bVar4 != null) {
            C0036a c0036a2 = new C0036a(bVar4.f1639c);
            c0036a2.f1634c = this.f1632e;
            byte[] bArr = q;
            byte[] bArr2 = new byte[bArr.length];
            c0036a2.readFully(bArr2);
            c0036a2.c(0L);
            byte[] bArr3 = r;
            byte[] bArr4 = new byte[bArr3.length];
            c0036a2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                j = Arrays.equals(bArr4, bArr3) ? 12L : 8L;
                o(c0036a2, 6);
                bVar = this.f1630c[7].get("PreviewImageStart");
                bVar2 = this.f1630c[7].get("PreviewImageLength");
                if (bVar != null && bVar2 != null) {
                    this.f1630c[5].put("JPEGInterchangeFormat", bVar);
                    this.f1630c[5].put("JPEGInterchangeFormatLength", bVar2);
                }
                bVar3 = this.f1630c[8].get("AspectFrame");
                if (bVar3 != null) {
                    iArr = (int[]) bVar3.h(this.f1632e);
                    if (iArr != null || iArr.length != 4) {
                        StringBuilder sbJ = c.a.a.a.a.j("Invalid aspect frame values. frame=");
                        sbJ.append(Arrays.toString(iArr));
                        Log.w("ExifInterface", sbJ.toString());
                    } else {
                        if (iArr[2] <= iArr[0] || iArr[3] <= iArr[1]) {
                            return;
                        }
                        int i = (iArr[2] - iArr[0]) + 1;
                        int i2 = (iArr[3] - iArr[1]) + 1;
                        if (i < i2) {
                            int i3 = i + i2;
                            i2 = i3 - i2;
                            i = i3 - i2;
                        }
                        b bVarD = b.d(i, this.f1632e);
                        b bVarD2 = b.d(i2, this.f1632e);
                        this.f1630c[0].put("ImageWidth", bVarD);
                        this.f1630c[0].put("ImageLength", bVarD2);
                        return;
                    }
                }
            }
            c0036a2.c(j);
            o(c0036a2, 6);
            bVar = this.f1630c[7].get("PreviewImageStart");
            bVar2 = this.f1630c[7].get("PreviewImageLength");
            if (bVar != null) {
                this.f1630c[5].put("JPEGInterchangeFormat", bVar);
                this.f1630c[5].put("JPEGInterchangeFormatLength", bVar2);
            }
            bVar3 = this.f1630c[8].get("AspectFrame");
            if (bVar3 != null) {
                iArr = (int[]) bVar3.h(this.f1632e);
                if (iArr != null) {
                }
                StringBuilder sbJ2 = c.a.a.a.a.j("Invalid aspect frame values. frame=");
                sbJ2.append(Arrays.toString(iArr));
                Log.w("ExifInterface", sbJ2.toString());
            }
        }
    }

    public final void h(C0036a c0036a) throws IOException {
        c0036a.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c0036a.read(bArr);
        c0036a.skipBytes(4);
        c0036a.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        e(c0036a, i, 5);
        c0036a.c(i2);
        c0036a.f1634c = ByteOrder.BIG_ENDIAN;
        int i3 = c0036a.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            int unsignedShort = c0036a.readUnsignedShort();
            int unsignedShort2 = c0036a.readUnsignedShort();
            if (unsignedShort == B.f1640a) {
                short s2 = c0036a.readShort();
                short s3 = c0036a.readShort();
                b bVarD = b.d(s2, this.f1632e);
                b bVarD2 = b.d(s3, this.f1632e);
                this.f1630c[0].put("ImageLength", bVarD);
                this.f1630c[0].put("ImageWidth", bVarD2);
                return;
            }
            c0036a.skipBytes(unsignedShort2);
        }
    }

    public final void i(C0036a c0036a) throws Throwable {
        b bVar;
        m(c0036a, c0036a.available());
        o(c0036a, 0);
        r(c0036a, 0);
        r(c0036a, 5);
        r(c0036a, 4);
        q(0, 5);
        q(0, 4);
        q(5, 4);
        b bVar2 = this.f1630c[1].get("PixelXDimension");
        b bVar3 = this.f1630c[1].get("PixelYDimension");
        if (bVar2 != null && bVar3 != null) {
            this.f1630c[0].put("ImageWidth", bVar2);
            this.f1630c[0].put("ImageLength", bVar3);
        }
        if (this.f1630c[4].isEmpty() && l(this.f1630c[5])) {
            HashMap<String, b>[] mapArr = this.f1630c;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!l(this.f1630c[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        if (this.f1629b != 8 || (bVar = this.f1630c[1].get("MakerNote")) == null) {
            return;
        }
        C0036a c0036a2 = new C0036a(bVar.f1639c);
        c0036a2.f1634c = this.f1632e;
        c0036a2.c(6L);
        o(c0036a2, 9);
        b bVar4 = this.f1630c[9].get("ColorSpace");
        if (bVar4 != null) {
            this.f1630c[1].put("ColorSpace", bVar4);
        }
    }

    public final void j(C0036a c0036a) throws Throwable {
        i(c0036a);
        if (this.f1630c[0].get("JpgFromRaw") != null) {
            e(c0036a, this.k, 5);
        }
        b bVar = this.f1630c[0].get("ISO");
        b bVar2 = this.f1630c[1].get("PhotographicSensitivity");
        if (bVar == null || bVar2 != null) {
            return;
        }
        this.f1630c[1].put("PhotographicSensitivity", bVar);
    }

    public final void k(C0036a c0036a, HashMap map) throws Throwable {
        int i;
        b bVar = (b) map.get("JPEGInterchangeFormat");
        b bVar2 = (b) map.get("JPEGInterchangeFormatLength");
        if (bVar == null || bVar2 == null) {
            return;
        }
        int iF = bVar.f(this.f1632e);
        int iMin = Math.min(bVar2.f(this.f1632e), c0036a.available() - iF);
        int i2 = this.f1629b;
        if (i2 != 4 && i2 != 9 && i2 != 10) {
            if (i2 == 7) {
                i = this.h;
            }
            if (iF > 0 || iMin <= 0 || this.f1628a != null) {
                return;
            }
            c0036a.c(iF);
            c0036a.readFully(new byte[iMin]);
            return;
        }
        i = this.g;
        iF += i;
        if (iF > 0) {
        }
    }

    public final boolean l(HashMap map) {
        b bVar = (b) map.get("ImageLength");
        b bVar2 = (b) map.get("ImageWidth");
        if (bVar == null || bVar2 == null) {
            return false;
        }
        return bVar.f(this.f1632e) <= 512 && bVar2.f(this.f1632e) <= 512;
    }

    public final void m(C0036a c0036a, int i) throws IOException {
        ByteOrder byteOrderN = n(c0036a);
        this.f1632e = byteOrderN;
        c0036a.f1634c = byteOrderN;
        int unsignedShort = c0036a.readUnsignedShort();
        int i2 = this.f1629b;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            StringBuilder sbJ = c.a.a.a.a.j("Invalid start code: ");
            sbJ.append(Integer.toHexString(unsignedShort));
            throw new IOException(sbJ.toString());
        }
        int i3 = c0036a.readInt();
        if (i3 < 8 || i3 >= i) {
            throw new IOException(c.a.a.a.a.r("Invalid first Ifd offset: ", i3));
        }
        int i4 = i3 - 8;
        if (i4 > 0 && c0036a.skipBytes(i4) != i4) {
            throw new IOException(c.a.a.a.a.r("Couldn't jump to first Ifd: ", i4));
        }
    }

    public final ByteOrder n(C0036a c0036a) throws IOException {
        short s2 = c0036a.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        StringBuilder sbJ = c.a.a.a.a.j("Invalid byte order: ");
        sbJ.append(Integer.toHexString(s2));
        throw new IOException(sbJ.toString());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x0275  */
    /* JADX WARN: Code duplicated, block: B:122:0x0282  */
    /* JADX WARN: Code duplicated, block: B:124:0x028c  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x01df  */
    public final void o(C0036a c0036a, int i) throws IOException {
        StringBuilder sb;
        String str;
        long j;
        boolean z2;
        StringBuilder sbJ;
        int i2;
        int i3;
        int i4;
        long j2;
        short s2;
        StringBuilder sb2;
        String string;
        Integer num;
        long jA;
        int i5;
        int unsignedShort;
        int i6;
        int i7;
        int i8;
        long j3;
        this.f1631d.add(Integer.valueOf(c0036a.f1636e));
        if (c0036a.f1636e + 2 > c0036a.f1635d) {
            return;
        }
        short s3 = c0036a.readShort();
        if ((s3 * 12) + c0036a.f1636e > c0036a.f1635d || s3 <= 0) {
            return;
        }
        short s4 = 0;
        while (s4 < s3) {
            int unsignedShort2 = c0036a.readUnsignedShort();
            int unsignedShort3 = c0036a.readUnsignedShort();
            int i9 = c0036a.readInt();
            long j4 = ((long) c0036a.f1636e) + 4;
            c cVar = I[i].get(Integer.valueOf(unsignedShort2));
            if (cVar == null) {
                sbJ = new StringBuilder();
                sbJ.append("Skip the tag entry since tag number is not defined: ");
                sbJ.append(unsignedShort2);
            } else {
                if (unsignedShort3 > 0) {
                    int[] iArr = u;
                    if (unsignedShort3 < iArr.length) {
                        int i10 = cVar.f1642c;
                        if (i10 == 7 || unsignedShort3 == 7 || i10 == unsignedShort3 || (i2 = cVar.f1643d) == unsignedShort3 || ((i10 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i10 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i10 == 12 || i2 == 12) && unsignedShort3 == 11))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i10;
                            }
                            int i11 = iArr[unsignedShort3];
                            s3 = s3;
                            s4 = s4;
                            j = ((long) i11) * ((long) i9);
                            if (j < 0 || j > 2147483647L) {
                                Log.w("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i9);
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            sbJ = c.a.a.a.a.j("Skip the tag entry since data format (");
                            sbJ.append(t[unsignedShort3]);
                            sbJ.append(") is unexpected for tag: ");
                            sbJ.append(cVar.f1641b);
                        }
                    }
                    if (z2) {
                        if (j > 4) {
                            i6 = c0036a.readInt();
                            i7 = this.f1629b;
                            s2 = s3;
                            if (i7 == 7) {
                                if ("MakerNote".equals(cVar.f1641b)) {
                                    this.h = i6;
                                } else if (i != 6 && "ThumbnailImage".equals(cVar.f1641b)) {
                                    this.i = i6;
                                    this.j = i9;
                                    b bVarD = b.d(6, this.f1632e);
                                    j2 = j4;
                                    b bVarB = b.b(this.i, this.f1632e);
                                    i3 = unsignedShort3;
                                    i8 = i9;
                                    b bVarB2 = b.b(this.j, this.f1632e);
                                    this.f1630c[4].put("Compression", bVarD);
                                    this.f1630c[4].put("JPEGInterchangeFormat", bVarB);
                                    this.f1630c[4].put("JPEGInterchangeFormatLength", bVarB2);
                                }
                                i3 = unsignedShort3;
                                i8 = i9;
                                j2 = j4;
                            } else {
                                i3 = unsignedShort3;
                                i8 = i9;
                                j2 = j4;
                                if (i7 == 10 && "JpgFromRaw".equals(cVar.f1641b)) {
                                    this.k = i6;
                                }
                            }
                            j3 = i6;
                            i4 = i8;
                            if (j3 + j <= c0036a.f1635d) {
                                c0036a.c(j3);
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append("Skip the tag entry since data offset is invalid: ");
                                sb2.append(i6);
                            }
                            string = sb2.toString();
                            Log.w("ExifInterface", string);
                            c0036a.c(j2);
                        } else {
                            i3 = unsignedShort3;
                            i4 = i9;
                            j2 = j4;
                            s2 = s3;
                        }
                        num = L.get(Integer.valueOf(unsignedShort2));
                        if (num != null) {
                            jA = -1;
                            i5 = i3;
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    jA = c0036a.a();
                                } else if (i5 == 8) {
                                    unsignedShort = c0036a.readShort();
                                } else if (i5 != 9 || i5 == 13) {
                                    unsignedShort = c0036a.readInt();
                                }
                                if (jA > 0 || jA >= c0036a.f1635d) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("Skip jump into the IFD since its offset is invalid: ");
                                    sb3.append(jA);
                                    sb2 = sb3;
                                    string = sb2.toString();
                                    Log.w("ExifInterface", string);
                                } else if (this.f1631d.contains(Integer.valueOf((int) jA))) {
                                    string = "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jA + ")";
                                    Log.w("ExifInterface", string);
                                } else {
                                    c0036a.c(jA);
                                    o(c0036a, num.intValue());
                                }
                            } else {
                                unsignedShort = c0036a.readUnsignedShort();
                            }
                            jA = unsignedShort;
                            if (jA > 0) {
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("Skip jump into the IFD since its offset is invalid: ");
                            sb4.append(jA);
                            sb2 = sb4;
                            string = sb2.toString();
                            Log.w("ExifInterface", string);
                        } else {
                            byte[] bArr = new byte[(int) j];
                            c0036a.readFully(bArr);
                            b bVar = new b(i3, i4, bArr);
                            this.f1630c[i].put(cVar.f1641b, bVar);
                            if ("DNGVersion".equals(cVar.f1641b)) {
                                this.f1629b = 3;
                            }
                            if (((!"Make".equals(cVar.f1641b) || "Model".equals(cVar.f1641b)) && bVar.g(this.f1632e).contains("PENTAX")) || ("Compression".equals(cVar.f1641b) && bVar.f(this.f1632e) == 65535)) {
                                this.f1629b = 8;
                            }
                            if (c0036a.f1636e != j2) {
                            }
                        }
                        c0036a.c(j2);
                    } else {
                        c0036a.c(j4);
                        s2 = s3;
                    }
                    s4 = (short) (s4 + 1);
                    s3 = s2;
                }
                Log.w("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                j = 0;
                z2 = false;
                if (z2) {
                    c0036a.c(j4);
                    s2 = s3;
                } else {
                    if (j > 4) {
                        i6 = c0036a.readInt();
                        i7 = this.f1629b;
                        s2 = s3;
                        if (i7 == 7) {
                            if ("MakerNote".equals(cVar.f1641b)) {
                                this.h = i6;
                            } else if (i != 6) {
                            }
                            i3 = unsignedShort3;
                            i8 = i9;
                            j2 = j4;
                        } else {
                            i3 = unsignedShort3;
                            i8 = i9;
                            j2 = j4;
                            if (i7 == 10) {
                                this.k = i6;
                            }
                        }
                        j3 = i6;
                        i4 = i8;
                        if (j3 + j <= c0036a.f1635d) {
                            c0036a.c(j3);
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append("Skip the tag entry since data offset is invalid: ");
                            sb2.append(i6);
                        }
                        string = sb2.toString();
                        Log.w("ExifInterface", string);
                        c0036a.c(j2);
                    } else {
                        i3 = unsignedShort3;
                        i4 = i9;
                        j2 = j4;
                        s2 = s3;
                    }
                    num = L.get(Integer.valueOf(unsignedShort2));
                    if (num != null) {
                        jA = -1;
                        i5 = i3;
                        if (i5 != 3) {
                            if (i5 == 4) {
                                jA = c0036a.a();
                            } else if (i5 == 8) {
                                if (i5 != 9) {
                                }
                                unsignedShort = c0036a.readInt();
                            } else {
                                unsignedShort = c0036a.readShort();
                            }
                            if (jA > 0) {
                            }
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("Skip jump into the IFD since its offset is invalid: ");
                            sb5.append(jA);
                            sb2 = sb5;
                            string = sb2.toString();
                            Log.w("ExifInterface", string);
                        } else {
                            unsignedShort = c0036a.readUnsignedShort();
                        }
                        jA = unsignedShort;
                        if (jA > 0) {
                        }
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("Skip jump into the IFD since its offset is invalid: ");
                        sb6.append(jA);
                        sb2 = sb6;
                        string = sb2.toString();
                        Log.w("ExifInterface", string);
                    } else {
                        byte[] bArr2 = new byte[(int) j];
                        c0036a.readFully(bArr2);
                        b bVar2 = new b(i3, i4, bArr2);
                        this.f1630c[i].put(cVar.f1641b, bVar2);
                        if ("DNGVersion".equals(cVar.f1641b)) {
                            this.f1629b = 3;
                        }
                        if (!"Make".equals(cVar.f1641b)) {
                        }
                        this.f1629b = 8;
                        if (c0036a.f1636e != j2) {
                        }
                    }
                    c0036a.c(j2);
                }
                s4 = (short) (s4 + 1);
                s3 = s2;
            }
            Log.w("ExifInterface", sbJ.toString());
            j = 0;
            z2 = false;
            if (z2) {
                c0036a.c(j4);
                s2 = s3;
            } else {
                if (j > 4) {
                    i6 = c0036a.readInt();
                    i7 = this.f1629b;
                    s2 = s3;
                    if (i7 == 7) {
                        if ("MakerNote".equals(cVar.f1641b)) {
                            this.h = i6;
                        } else if (i != 6) {
                        }
                        i3 = unsignedShort3;
                        i8 = i9;
                        j2 = j4;
                    } else {
                        i3 = unsignedShort3;
                        i8 = i9;
                        j2 = j4;
                        if (i7 == 10) {
                            this.k = i6;
                        }
                    }
                    j3 = i6;
                    i4 = i8;
                    if (j3 + j <= c0036a.f1635d) {
                        c0036a.c(j3);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("Skip the tag entry since data offset is invalid: ");
                        sb2.append(i6);
                    }
                    string = sb2.toString();
                    Log.w("ExifInterface", string);
                    c0036a.c(j2);
                } else {
                    i3 = unsignedShort3;
                    i4 = i9;
                    j2 = j4;
                    s2 = s3;
                }
                num = L.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    jA = -1;
                    i5 = i3;
                    if (i5 != 3) {
                        if (i5 == 4) {
                            jA = c0036a.a();
                        } else if (i5 == 8) {
                            if (i5 != 9) {
                            }
                            unsignedShort = c0036a.readInt();
                        } else {
                            unsignedShort = c0036a.readShort();
                        }
                        if (jA > 0) {
                        }
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("Skip jump into the IFD since its offset is invalid: ");
                        sb7.append(jA);
                        sb2 = sb7;
                        string = sb2.toString();
                        Log.w("ExifInterface", string);
                    } else {
                        unsignedShort = c0036a.readUnsignedShort();
                    }
                    jA = unsignedShort;
                    if (jA > 0) {
                    }
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("Skip jump into the IFD since its offset is invalid: ");
                    sb8.append(jA);
                    sb2 = sb8;
                    string = sb2.toString();
                    Log.w("ExifInterface", string);
                } else {
                    byte[] bArr3 = new byte[(int) j];
                    c0036a.readFully(bArr3);
                    b bVar3 = new b(i3, i4, bArr3);
                    this.f1630c[i].put(cVar.f1641b, bVar3);
                    if ("DNGVersion".equals(cVar.f1641b)) {
                        this.f1629b = 3;
                    }
                    if (!"Make".equals(cVar.f1641b)) {
                    }
                    this.f1629b = 8;
                    if (c0036a.f1636e != j2) {
                    }
                }
                c0036a.c(j2);
            }
            s4 = (short) (s4 + 1);
            s3 = s2;
        }
        if (c0036a.f1636e + 4 <= c0036a.f1635d) {
            int i12 = c0036a.readInt();
            long j5 = i12;
            if (j5 <= 0 || i12 >= c0036a.f1635d) {
                sb = new StringBuilder();
                str = "Stop reading file since a wrong offset may cause an infinite loop: ";
            } else {
                if (!this.f1631d.contains(Integer.valueOf(i12))) {
                    c0036a.c(j5);
                    int i13 = 4;
                    if (!this.f1630c[4].isEmpty()) {
                        i13 = 5;
                        if (!this.f1630c[5].isEmpty()) {
                            return;
                        }
                    }
                    o(c0036a, i13);
                    return;
                }
                sb = new StringBuilder();
                str = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
            }
            sb.append(str);
            sb.append(i12);
            Log.w("ExifInterface", sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    public final void p(C0036a c0036a) throws Throwable {
        String str;
        b bVar;
        int iF;
        HashMap<String, b> map = this.f1630c[4];
        b bVar2 = map.get("Compression");
        if (bVar2 != null) {
            int iF2 = bVar2.f(this.f1632e);
            this.f = iF2;
            boolean z2 = true;
            if (iF2 != 1) {
                if (iF2 != 6) {
                    if (iF2 != 7) {
                        return;
                    }
                }
            }
            b bVar3 = map.get("BitsPerSample");
            if (bVar3 != null) {
                int[] iArr = (int[]) bVar3.h(this.f1632e);
                int[] iArr2 = n;
                if (!Arrays.equals(iArr2, iArr) && (this.f1629b != 3 || (bVar = map.get("PhotometricInterpretation")) == null || (((iF = bVar.f(this.f1632e)) != 1 || !Arrays.equals(iArr, o)) && (iF != 6 || !Arrays.equals(iArr, iArr2))))) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                b bVar4 = map.get("StripOffsets");
                b bVar5 = map.get("StripByteCounts");
                if (bVar4 == null || bVar5 == null) {
                    return;
                }
                long[] jArrB = b(bVar4.h(this.f1632e));
                long[] jArrB2 = b(bVar5.h(this.f1632e));
                if (jArrB == null) {
                    str = "stripOffsets should not be null.";
                } else {
                    if (jArrB2 != null) {
                        long j = 0;
                        for (long j2 : jArrB2) {
                            j += j2;
                        }
                        byte[] bArr = new byte[(int) j];
                        int i = 0;
                        int i2 = 0;
                        for (int i3 = 0; i3 < jArrB.length; i3++) {
                            int i4 = (int) jArrB[i3];
                            int i5 = (int) jArrB2[i3];
                            int i6 = i4 - i;
                            if (i6 < 0) {
                                Log.d("ExifInterface", "Invalid strip offset value");
                            }
                            c0036a.c(i6);
                            int i7 = i + i6;
                            byte[] bArr2 = new byte[i5];
                            c0036a.read(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        }
                        return;
                    }
                    str = "stripByteCounts should not be null.";
                }
                Log.w("ExifInterface", str);
                return;
            }
            return;
        }
        this.f = 6;
        k(c0036a, map);
    }

    public final void q(int i, int i2) throws Throwable {
        if (this.f1630c[i].isEmpty() || this.f1630c[i2].isEmpty()) {
            return;
        }
        b bVar = this.f1630c[i].get("ImageLength");
        b bVar2 = this.f1630c[i].get("ImageWidth");
        b bVar3 = this.f1630c[i2].get("ImageLength");
        b bVar4 = this.f1630c[i2].get("ImageWidth");
        if (bVar == null || bVar2 == null || bVar3 == null || bVar4 == null) {
            return;
        }
        int iF = bVar.f(this.f1632e);
        int iF2 = bVar2.f(this.f1632e);
        int iF3 = bVar3.f(this.f1632e);
        int iF4 = bVar4.f(this.f1632e);
        if (iF >= iF3 || iF2 >= iF4) {
            return;
        }
        HashMap<String, b>[] mapArr = this.f1630c;
        HashMap<String, b> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void r(C0036a c0036a, int i) throws Throwable {
        b bVar;
        StringBuilder sbJ;
        String string;
        b bVarD;
        b bVarD2;
        b bVar2 = this.f1630c[i].get("DefaultCropSize");
        b bVar3 = this.f1630c[i].get("SensorTopBorder");
        b bVar4 = this.f1630c[i].get("SensorLeftBorder");
        b bVar5 = this.f1630c[i].get("SensorBottomBorder");
        b bVar6 = this.f1630c[i].get("SensorRightBorder");
        if (bVar2 == null) {
            if (bVar3 == null || bVar4 == null || bVar5 == null || bVar6 == null) {
                b bVar7 = this.f1630c[i].get("ImageLength");
                b bVar8 = this.f1630c[i].get("ImageWidth");
                if ((bVar7 == null || bVar8 == null) && (bVar = this.f1630c[i].get("JPEGInterchangeFormat")) != null) {
                    e(c0036a, bVar.f(this.f1632e), i);
                    return;
                }
                return;
            }
            int iF = bVar3.f(this.f1632e);
            int iF2 = bVar5.f(this.f1632e);
            int iF3 = bVar6.f(this.f1632e);
            int iF4 = bVar4.f(this.f1632e);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            b bVarD3 = b.d(iF2 - iF, this.f1632e);
            b bVarD4 = b.d(iF3 - iF4, this.f1632e);
            this.f1630c[i].put("ImageLength", bVarD3);
            this.f1630c[i].put("ImageWidth", bVarD4);
            return;
        }
        if (bVar2.f1637a == 5) {
            d[] dVarArr = (d[]) bVar2.h(this.f1632e);
            if (dVarArr == null || dVarArr.length != 2) {
                sbJ = c.a.a.a.a.j("Invalid crop size values. cropSize=");
                string = Arrays.toString(dVarArr);
                sbJ.append(string);
                Log.w("ExifInterface", sbJ.toString());
                return;
            }
            bVarD = b.c(dVarArr[0], this.f1632e);
            bVarD2 = b.c(dVarArr[1], this.f1632e);
            this.f1630c[i].put("ImageWidth", bVarD);
            this.f1630c[i].put("ImageLength", bVarD2);
        }
        int[] iArr = (int[]) bVar2.h(this.f1632e);
        if (iArr == null || iArr.length != 2) {
            sbJ = c.a.a.a.a.j("Invalid crop size values. cropSize=");
            string = Arrays.toString(iArr);
            sbJ.append(string);
            Log.w("ExifInterface", sbJ.toString());
            return;
        }
        bVarD = b.d(iArr[0], this.f1632e);
        bVarD2 = b.d(iArr[1], this.f1632e);
        this.f1630c[i].put("ImageWidth", bVarD);
        this.f1630c[i].put("ImageLength", bVarD2);
    }
}
