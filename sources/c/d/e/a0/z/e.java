package c.d.e.a0.z;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c.d.e.c0.a {
    public static final Object v;
    public Object[] r;
    public int s;
    public String[] t;
    public int[] u;

    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    static {
        new a();
        v = new Object();
    }

    private String m() {
        StringBuilder sbJ = c.a.a.a.a.j(" at path ");
        sbJ.append(j());
        return sbJ.toString();
    }

    @Override // c.d.e.c0.a
    public void C() {
        if (x() == c.d.e.c0.b.NAME) {
            r();
            this.t[this.s - 2] = "null";
        } else {
            G();
            int i = this.s;
            if (i > 0) {
                this.t[i - 1] = "null";
            }
        }
        int i2 = this.s;
        if (i2 > 0) {
            int[] iArr = this.u;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    public final void E(c.d.e.c0.b bVar) {
        if (x() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + x() + m());
    }

    public final Object F() {
        return this.r[this.s - 1];
    }

    public final Object G() {
        Object[] objArr = this.r;
        int i = this.s - 1;
        this.s = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void H(Object obj) {
        int i = this.s;
        Object[] objArr = this.r;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.r = Arrays.copyOf(objArr, i2);
            this.u = Arrays.copyOf(this.u, i2);
            this.t = (String[]) Arrays.copyOf(this.t, i2);
        }
        Object[] objArr2 = this.r;
        int i3 = this.s;
        this.s = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // c.d.e.c0.a
    public void a() {
        E(c.d.e.c0.b.BEGIN_ARRAY);
        H(((c.d.e.k) F()).iterator());
        this.u[this.s - 1] = 0;
    }

    @Override // c.d.e.c0.a
    public void c() {
        E(c.d.e.c0.b.BEGIN_OBJECT);
        H(new c.d.e.a0.s.b.a((c.d.e.a0.s.b) ((c.d.e.q) F()).f10623a.entrySet()));
    }

    @Override // c.d.e.c0.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.r = new Object[]{v};
        this.s = 1;
    }

    @Override // c.d.e.c0.a
    public void g() {
        E(c.d.e.c0.b.END_ARRAY);
        G();
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // c.d.e.c0.a
    public void h() {
        E(c.d.e.c0.b.END_OBJECT);
        G();
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // c.d.e.c0.a
    public String j() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.s) {
            Object[] objArr = this.r;
            if (objArr[i] instanceof c.d.e.k) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.u[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof c.d.e.q) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.t;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // c.d.e.c0.a
    public boolean k() {
        c.d.e.c0.b bVarX = x();
        return (bVarX == c.d.e.c0.b.END_OBJECT || bVarX == c.d.e.c0.b.END_ARRAY) ? false : true;
    }

    @Override // c.d.e.c0.a
    public boolean n() {
        E(c.d.e.c0.b.BOOLEAN);
        boolean zG = ((c.d.e.s) G()).g();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zG;
    }

    @Override // c.d.e.c0.a
    public double o() {
        c.d.e.c0.b bVarX = x();
        c.d.e.c0.b bVar = c.d.e.c0.b.NUMBER;
        if (bVarX != bVar && bVarX != c.d.e.c0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarX + m());
        }
        c.d.e.s sVar = (c.d.e.s) F();
        double dDoubleValue = sVar.f10624a instanceof Number ? sVar.j().doubleValue() : Double.parseDouble(sVar.k());
        if (!this.f10602c && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dDoubleValue;
    }

    @Override // c.d.e.c0.a
    public int p() {
        c.d.e.c0.b bVarX = x();
        c.d.e.c0.b bVar = c.d.e.c0.b.NUMBER;
        if (bVarX != bVar && bVarX != c.d.e.c0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarX + m());
        }
        c.d.e.s sVar = (c.d.e.s) F();
        int iIntValue = sVar.f10624a instanceof Number ? sVar.j().intValue() : Integer.parseInt(sVar.k());
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // c.d.e.c0.a
    public long q() {
        c.d.e.c0.b bVarX = x();
        c.d.e.c0.b bVar = c.d.e.c0.b.NUMBER;
        if (bVarX != bVar && bVarX != c.d.e.c0.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarX + m());
        }
        c.d.e.s sVar = (c.d.e.s) F();
        long jLongValue = sVar.f10624a instanceof Number ? sVar.j().longValue() : Long.parseLong(sVar.k());
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jLongValue;
    }

    @Override // c.d.e.c0.a
    public String r() {
        E(c.d.e.c0.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) F()).next();
        String str = (String) entry.getKey();
        this.t[this.s - 1] = str;
        H(entry.getValue());
        return str;
    }

    @Override // c.d.e.c0.a
    public void t() {
        E(c.d.e.c0.b.NULL);
        G();
        int i = this.s;
        if (i > 0) {
            int[] iArr = this.u;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // c.d.e.c0.a
    public String toString() {
        return e.class.getSimpleName();
    }

    @Override // c.d.e.c0.a
    public String v() {
        c.d.e.c0.b bVarX = x();
        c.d.e.c0.b bVar = c.d.e.c0.b.STRING;
        if (bVarX == bVar || bVarX == c.d.e.c0.b.NUMBER) {
            String strK = ((c.d.e.s) G()).k();
            int i = this.s;
            if (i > 0) {
                int[] iArr = this.u;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strK;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarX + m());
    }

    @Override // c.d.e.c0.a
    public c.d.e.c0.b x() {
        if (this.s == 0) {
            return c.d.e.c0.b.END_DOCUMENT;
        }
        Object objF = F();
        if (objF instanceof Iterator) {
            boolean z = this.r[this.s - 2] instanceof c.d.e.q;
            Iterator it = (Iterator) objF;
            if (!it.hasNext()) {
                return z ? c.d.e.c0.b.END_OBJECT : c.d.e.c0.b.END_ARRAY;
            }
            if (z) {
                return c.d.e.c0.b.NAME;
            }
            H(it.next());
            return x();
        }
        if (objF instanceof c.d.e.q) {
            return c.d.e.c0.b.BEGIN_OBJECT;
        }
        if (objF instanceof c.d.e.k) {
            return c.d.e.c0.b.BEGIN_ARRAY;
        }
        if (!(objF instanceof c.d.e.s)) {
            if (objF instanceof c.d.e.p) {
                return c.d.e.c0.b.NULL;
            }
            if (objF == v) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Object obj = ((c.d.e.s) objF).f10624a;
        if (obj instanceof String) {
            return c.d.e.c0.b.STRING;
        }
        if (obj instanceof Boolean) {
            return c.d.e.c0.b.BOOLEAN;
        }
        if (obj instanceof Number) {
            return c.d.e.c0.b.NUMBER;
        }
        throw new AssertionError();
    }
}
