package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class t3 implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t3 f9176c = new z3(w4.f9222b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x3 f9177d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9178b = 0;

    static {
        f9177d = q3.a() ? new b4(null) : new w3(null);
    }

    public static t3 m(byte[] bArr, int i, int i2) {
        s(i, i + i2, bArr.length);
        return new z3(f9177d.a(bArr, i, i2));
    }

    public static int s(int i, int i2, int i3) {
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

    public abstract byte d(int i);

    public abstract boolean equals(Object obj);

    public abstract int g();

    public final int hashCode() {
        int iJ = this.f9178b;
        if (iJ == 0) {
            int iG = g();
            iJ = j(iG, 0, iG);
            if (iJ == 0) {
                iJ = 1;
            }
            this.f9178b = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new v3(this);
    }

    public abstract int j(int i, int i2, int i3);

    public abstract t3 k(int i, int i2);

    public abstract String o(Charset charset);

    public abstract void p(u3 u3Var);

    public abstract byte r(int i);

    public abstract boolean t();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(g());
        objArr[2] = g() <= 50 ? wh1.E(this) : String.valueOf(wh1.E(k(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
