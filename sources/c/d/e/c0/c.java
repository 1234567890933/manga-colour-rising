package c.d.e.c0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements Closeable, Flushable {
    public static final String[] k = new String[128];
    public static final String[] l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Writer f10609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10610c = new int[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10611d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10612e;
    public String f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        m(6);
        this.f = ":";
        this.j = true;
        Objects.requireNonNull(writer, "out == null");
        this.f10609b = writer;
    }

    public final void a() throws IOException {
        int iL = l();
        if (iL == 1) {
            n(2);
        } else {
            if (iL != 2) {
                if (iL == 4) {
                    this.f10609b.append((CharSequence) this.f);
                    n(5);
                    return;
                }
                if (iL != 6) {
                    if (iL != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.g) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                n(7);
                return;
            }
            this.f10609b.append(',');
        }
        j();
    }

    public c c() throws IOException {
        u();
        a();
        m(1);
        this.f10609b.write(91);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f10609b.close();
        int i = this.f10611d;
        if (i > 1 || (i == 1 && this.f10610c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f10611d = 0;
    }

    public c d() throws IOException {
        u();
        a();
        m(3);
        this.f10609b.write(123);
        return this;
    }

    public final c f(int i, int i2, char c2) throws IOException {
        int iL = l();
        if (iL != i2 && iL != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.i != null) {
            StringBuilder sbJ = c.a.a.a.a.j("Dangling name: ");
            sbJ.append(this.i);
            throw new IllegalStateException(sbJ.toString());
        }
        this.f10611d--;
        if (iL == i2) {
            j();
        }
        this.f10609b.write(c2);
        return this;
    }

    public void flush() throws IOException {
        if (this.f10611d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f10609b.flush();
    }

    public c g() throws IOException {
        f(1, 2, ']');
        return this;
    }

    public c h() throws IOException {
        f(3, 5, '}');
        return this;
    }

    public c i(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.i != null) {
            throw new IllegalStateException();
        }
        if (this.f10611d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.i = str;
        return this;
    }

    public final void j() throws IOException {
        if (this.f10612e == null) {
            return;
        }
        this.f10609b.write(10);
        int i = this.f10611d;
        for (int i2 = 1; i2 < i; i2++) {
            this.f10609b.write(this.f10612e);
        }
    }

    public c k() throws IOException {
        if (this.i != null) {
            if (!this.j) {
                this.i = null;
                return this;
            }
            u();
        }
        a();
        this.f10609b.write("null");
        return this;
    }

    public final int l() {
        int i = this.f10611d;
        if (i != 0) {
            return this.f10610c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void m(int i) {
        int i2 = this.f10611d;
        int[] iArr = this.f10610c;
        if (i2 == iArr.length) {
            this.f10610c = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f10610c;
        int i3 = this.f10611d;
        this.f10611d = i3 + 1;
        iArr2[i3] = i;
    }

    public final void n(int i) {
        this.f10610c[this.f10611d - 1] = i;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void o(String str) throws IOException {
        String str2;
        String[] strArr = this.h ? l : k;
        this.f10609b.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.f10609b.write(str, i, i2 - i);
                    }
                    this.f10609b.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.f10609b.write(str, i, i2 - i);
                }
                this.f10609b.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f10609b.write(str, i, length - i);
        }
        this.f10609b.write(34);
    }

    public c p(long j) throws IOException {
        u();
        a();
        this.f10609b.write(Long.toString(j));
        return this;
    }

    public c q(Boolean bool) throws IOException {
        if (bool == null) {
            return k();
        }
        u();
        a();
        this.f10609b.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c r(Number number) throws IOException {
        if (number == null) {
            return k();
        }
        u();
        String string = number.toString();
        if (this.g || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            a();
            this.f10609b.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c s(String str) throws IOException {
        if (str == null) {
            return k();
        }
        u();
        a();
        o(str);
        return this;
    }

    public c t(boolean z) throws IOException {
        u();
        a();
        this.f10609b.write(z ? "true" : "false");
        return this;
    }

    public final void u() throws IOException {
        if (this.i != null) {
            int iL = l();
            if (iL == 5) {
                this.f10609b.write(44);
            } else if (iL != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            j();
            n(4);
            o(this.i);
            this.i = null;
        }
    }
}
