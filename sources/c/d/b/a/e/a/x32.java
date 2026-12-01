package c.d.b.a.e.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class x32 implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x32 f8300c = new u32(h52.f4927b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s32 f8301d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8302b = 0;

    static {
        f8301d = j32.a() ? new w32() : new q32();
    }

    public static x32 B(byte[] bArr, int i, int i2) {
        g(i, i + i2, bArr.length);
        return new u32(f8301d.a(bArr, i, i2));
    }

    public static x32 C(byte[] bArr) {
        return B(bArr, 0, bArr.length);
    }

    public static x32 D(String str) {
        return new u32(str.getBytes(h52.f4926a));
    }

    public static x32 E(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            x32 x32VarB = i == 0 ? null : B(bArr, 0, i);
            if (x32VarB == null) {
                return F(arrayList);
            }
            arrayList.add(x32VarB);
            iMin = Math.min(iMin + iMin, 8192);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x32 F(Iterable<x32> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = iterable.size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f8300c : o(iterable.iterator(), size);
    }

    public static void d(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(c.a.a.a.a.p(40, "Index > length: ", i, ", ", i2));
            }
            throw new ArrayIndexOutOfBoundsException(c.a.a.a.a.o(22, "Index < 0: ", i));
        }
    }

    public static int g(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i >= 0) {
            if (i2 < i) {
                throw new IndexOutOfBoundsException(c.a.a.a.a.p(66, "Beginning index larger than ending index: ", i, ", ", i2));
            }
            throw new IndexOutOfBoundsException(c.a.a.a.a.p(37, "End index: ", i2, " >= ", i3));
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Beginning index: ");
        sb.append(i);
        sb.append(" < 0");
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8 A[LOOP:0: B:33:0x00c0->B:35:0x00c8, LOOP_END] */
    public static x32 o(Iterator<x32> it, int i) {
        n62 n62Var;
        x32 x32VarPop;
        q62 q62Var;
        if (i <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i)));
        }
        if (i == 1) {
            return it.next();
        }
        int i2 = i >>> 1;
        x32 x32VarO = o(it, i2);
        x32 x32VarO2 = o(it, i - i2);
        if (Integer.MAX_VALUE - x32VarO.m() < x32VarO2.m()) {
            throw new IllegalArgumentException(c.a.a.a.a.p(53, "ByteString would be too long: ", x32VarO.m(), "+", x32VarO2.m()));
        }
        if (x32VarO2.m() == 0) {
            return x32VarO;
        }
        if (x32VarO.m() == 0) {
            return x32VarO2;
        }
        int iM = x32VarO2.m() + x32VarO.m();
        if (iM < 128) {
            return q62.I(x32VarO, x32VarO2);
        }
        if (x32VarO instanceof q62) {
            q62 q62Var2 = (q62) x32VarO;
            if (x32VarO2.m() + q62Var2.g.m() < 128) {
                q62Var = new q62(q62Var2.f, q62.I(q62Var2.g, x32VarO2));
            } else {
                if (q62Var2.f.r() > q62Var2.g.r() && q62Var2.i > x32VarO2.r()) {
                    return new q62(q62Var2.f, new q62(q62Var2.g, x32VarO2));
                }
                if (iM >= q62.J(Math.max(x32VarO.r(), x32VarO2.r()) + 1)) {
                    n62Var = new n62(null);
                    n62Var.a(x32VarO);
                    n62Var.a(x32VarO2);
                    x32VarPop = n62Var.f6205a.pop();
                    while (!n62Var.f6205a.isEmpty()) {
                        x32VarPop = new q62(n62Var.f6205a.pop(), x32VarPop);
                    }
                    return x32VarPop;
                }
                q62Var = new q62(x32VarO, x32VarO2);
            }
        } else {
            if (iM >= q62.J(Math.max(x32VarO.r(), x32VarO2.r()) + 1)) {
                n62Var = new n62(null);
                n62Var.a(x32VarO);
                n62Var.a(x32VarO2);
                x32VarPop = n62Var.f6205a.pop();
                while (!n62Var.f6205a.isEmpty()) {
                    x32VarPop = new q62(n62Var.f6205a.pop(), x32VarPop);
                }
                return x32VarPop;
            }
            q62Var = new q62(x32VarO, x32VarO2);
        }
        return q62Var;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public p32 iterator() {
        return new o32(this);
    }

    @Deprecated
    public final void G(byte[] bArr, int i, int i2, int i3) {
        g(i, i + i3, m());
        g(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            p(bArr, i, i2, i3);
        }
    }

    public final byte[] H() {
        int iM = m();
        if (iM == 0) {
            return h52.f4927b;
        }
        byte[] bArr = new byte[iM];
        p(bArr, 0, 0, iM);
        return bArr;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iY = this.f8302b;
        if (iY == 0) {
            int iM = m();
            iY = y(iM, 0, iM);
            if (iY == 0) {
                iY = 1;
            }
            this.f8302b = iY;
        }
        return iY;
    }

    public abstract byte j(int i);

    public abstract byte k(int i);

    public abstract int m();

    public abstract void p(byte[] bArr, int i, int i2, int i3);

    public abstract int r();

    public abstract boolean s();

    public abstract x32 t(int i, int i2);

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(m());
        objArr[2] = m() <= 50 ? wh1.D(this) : String.valueOf(wh1.D(t(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract void u(n32 n32Var);

    public abstract String v(Charset charset);

    public abstract boolean w();

    public abstract int x(int i, int i2, int i3);

    public abstract int y(int i, int i2, int i3);

    public abstract a42 z();
}
