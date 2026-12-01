package c.d.e.c0;

import c.d.e.a0.q;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {
    public static final char[] q = ")]}'\n".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reader f10601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10602c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f10603d = new char[1024];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10604e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public long j;
    public int k;
    public String l;
    public int[] m;
    public int n;
    public String[] o;
    public int[] p;

    /* JADX INFO: renamed from: c.d.e.c0.a$a, reason: collision with other inner class name */
    public class C0104a extends q {
    }

    static {
        q.f10512a = new C0104a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        this.n = 0;
        this.n = 0 + 1;
        iArr[0] = 6;
        this.o = new String[32];
        this.p = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f10601b = reader;
    }

    public final void A(char c2) throws d {
        char[] cArr = this.f10603d;
        while (true) {
            int i = this.f10604e;
            int i2 = this.f;
            while (true) {
                if (i >= i2) {
                    this.f10604e = i;
                    if (i(1)) {
                        break;
                    }
                    D("Unterminated string");
                    throw null;
                }
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.f10604e = i3;
                    return;
                }
                if (c3 == '\\') {
                    this.f10604e = i3;
                    z();
                    break;
                } else {
                    if (c3 == '\n') {
                        this.g++;
                        this.h = i3;
                    }
                    i = i3;
                }
            }
        }
    }

    public final void B() {
        char c2;
        do {
            if (this.f10604e >= this.f && !i(1)) {
                return;
            }
            char[] cArr = this.f10603d;
            int i = this.f10604e;
            int i2 = i + 1;
            this.f10604e = i2;
            c2 = cArr[i];
            if (c2 == '\n') {
                this.g++;
                this.h = i2;
                return;
            }
        } while (c2 != '\r');
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x0093. Please report as an issue. */
    public void C() throws IOException {
        char c2;
        int i = 0;
        do {
            int iF = this.i;
            if (iF == 0) {
                iF = f();
            }
            if (iF == 3) {
                y(1);
            } else {
                if (iF == 1) {
                    y(3);
                } else if (iF == 4 || iF == 2) {
                    this.n--;
                    i--;
                } else if (iF == 14 || iF == 10) {
                    while (true) {
                        int i2 = 0;
                        while (true) {
                            int i3 = this.f10604e + i2;
                            if (i3 < this.f) {
                                char c3 = this.f10603d[i3];
                                if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                                    if (c3 != '#') {
                                        if (c3 != ',') {
                                            if (c3 != '/' && c3 != '=') {
                                                if (c3 != '{' && c3 != '}' && c3 != ':') {
                                                    if (c3 != ';') {
                                                        switch (c3) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    d();
                                }
                                this.f10604e += i2;
                            } else {
                                this.f10604e = i3;
                                if (!i(1)) {
                                }
                            }
                        }
                    }
                } else {
                    if (iF == 8 || iF == 12) {
                        c2 = '\'';
                    } else if (iF == 9 || iF == 13) {
                        c2 = '\"';
                    } else if (iF == 16) {
                        this.f10604e += this.k;
                    }
                    A(c2);
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i4 = this.n;
        int i5 = i4 - 1;
        iArr[i5] = iArr[i5] + 1;
        this.o[i4 - 1] = "null";
    }

    public final IOException D(String str) throws d {
        StringBuilder sbJ = c.a.a.a.a.j(str);
        sbJ.append(m());
        throw new d(sbJ.toString());
    }

    public void a() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 3) {
            y(1);
            this.p[this.n - 1] = 0;
            this.i = 0;
        } else {
            StringBuilder sbJ = c.a.a.a.a.j("Expected BEGIN_ARRAY but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
    }

    public void c() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 1) {
            y(3);
            this.i = 0;
        } else {
            StringBuilder sbJ = c.a.a.a.a.j("Expected BEGIN_OBJECT but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.f10601b.close();
    }

    public final void d() throws d {
        if (this.f10602c) {
            return;
        }
        D("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0175  */
    /* JADX WARN: Code duplicated, block: B:112:0x0187  */
    /* JADX WARN: Code duplicated, block: B:115:0x018d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0199  */
    /* JADX WARN: Code duplicated, block: B:119:0x019d A[PHI: r2 r3
      0x019d: PHI (r2v38 int) = (r2v37 int), (r2v43 int) binds: [B:111:0x0185, B:118:0x0199] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r3v7 int) = (r3v6 int), (r3v8 int) binds: [B:111:0x0185, B:118:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:165:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0235  */
    /* JADX WARN: Code duplicated, block: B:192:0x0257  */
    /* JADX WARN: Code duplicated, block: B:194:0x025c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0261  */
    /* JADX WARN: Code duplicated, block: B:199:0x0265  */
    /* JADX WARN: Code duplicated, block: B:203:0x026f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:204:0x0270  */
    /* JADX WARN: Code duplicated, block: B:206:0x027c  */
    /* JADX WARN: Code duplicated, block: B:207:0x0283  */
    /* JADX WARN: Code duplicated, block: B:265:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public int f() throws IOException {
        ?? r2;
        int i;
        int i2;
        String str;
        String str2;
        int i3;
        char c2;
        char[] cArr;
        int i4;
        int i5;
        int i6;
        char c3;
        char c4;
        int i7;
        char c5;
        int i8;
        int i9;
        int i10;
        int[] iArr = this.m;
        int i11 = this.n;
        int i12 = iArr[i11 - 1];
        boolean z = true;
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else {
            if (i12 != 2) {
                if (i12 == 3 || i12 == 5) {
                    iArr[i11 - 1] = 4;
                    if (i12 == 5) {
                        int iS = s(true);
                        if (iS != 44) {
                            if (iS != 59) {
                                if (iS == 125) {
                                    this.i = 2;
                                    return 2;
                                }
                                D("Unterminated object");
                                throw null;
                            }
                            d();
                        }
                        r2 = 1;
                    } else {
                        r2 = 1;
                    }
                    int iS2 = s(r2);
                    if (iS2 == 34) {
                        i = 13;
                    } else if (iS2 == 39) {
                        d();
                        i = 12;
                    } else {
                        if (iS2 == 125) {
                            if (i12 != 5) {
                                this.i = 2;
                                return 2;
                            }
                            D("Expected name");
                            throw null;
                        }
                        d();
                        this.f10604e -= r2;
                        if (!l((char) iS2)) {
                            D("Expected name");
                            throw null;
                        }
                        i = 14;
                    }
                } else if (i12 == 4) {
                    iArr[i11 - 1] = 5;
                    int iS3 = s(true);
                    if (iS3 != 58) {
                        if (iS3 != 61) {
                            D("Expected ':'");
                            throw null;
                        }
                        d();
                        if (this.f10604e < this.f || i(1)) {
                            char[] cArr2 = this.f10603d;
                            int i13 = this.f10604e;
                            if (cArr2[i13] == '>') {
                                this.f10604e = i13 + 1;
                            }
                        }
                    }
                } else if (i12 == 6) {
                    if (this.f10602c) {
                        s(true);
                        int i14 = this.f10604e - 1;
                        this.f10604e = i14;
                        char[] cArr3 = q;
                        if (i14 + cArr3.length <= this.f || i(cArr3.length)) {
                            int i15 = 0;
                            while (true) {
                                char[] cArr4 = q;
                                if (i15 >= cArr4.length) {
                                    this.f10604e += cArr4.length;
                                    break;
                                }
                                if (this.f10603d[this.f10604e + i15] != cArr4[i15]) {
                                    break;
                                }
                                i15++;
                            }
                        }
                    }
                    this.m[this.n - 1] = 7;
                } else if (i12 == 7) {
                    if (s(false) == -1) {
                        i = 17;
                    } else {
                        d();
                        this.f10604e--;
                    }
                } else if (i12 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.i = i;
                return i;
            }
            int iS4 = s(true);
            if (iS4 != 44) {
                if (iS4 != 59) {
                    if (iS4 == 93) {
                        this.i = 4;
                        return 4;
                    }
                    D("Unterminated array");
                    throw null;
                }
                d();
            }
        }
        int iS5 = s(true);
        if (iS5 == 34) {
            i = 9;
        } else if (iS5 != 39) {
            if (iS5 == 44 || iS5 == 59) {
                i2 = 1;
            } else {
                if (iS5 == 91) {
                    this.i = 3;
                    return 3;
                }
                if (iS5 == 93) {
                    i2 = 1;
                    if (i12 == 1) {
                        this.i = 4;
                        return 4;
                    }
                } else if (iS5 != 123) {
                    int i16 = this.f10604e - 1;
                    this.f10604e = i16;
                    char c6 = this.f10603d[i16];
                    if (c6 == 't' || c6 == 'T') {
                        str = "true";
                        str2 = "TRUE";
                        i3 = 5;
                    } else if (c6 == 'f' || c6 == 'F') {
                        str = "false";
                        str2 = "FALSE";
                        i3 = 6;
                    } else {
                        if (c6 != 'n' && c6 != 'N') {
                            i3 = 0;
                            break;
                        }
                        str = "null";
                        str2 = "NULL";
                        i3 = 7;
                        if (i3 != 0) {
                            return i3;
                        }
                        cArr = this.f10603d;
                        i4 = this.f10604e;
                        i5 = this.f;
                        boolean z2 = true;
                        i6 = 0;
                        c3 = 0;
                        boolean z3 = false;
                        long j = 0;
                        while (true) {
                            if (i4 + i6 != i5) {
                                c4 = cArr[i4 + i6];
                                if (c4 == '+') {
                                    if (c4 != 'E' || c4 == 'e') {
                                        i7 = i6;
                                        if (c3 != 2 || c3 == 4) {
                                            c3 = 5;
                                            i6 = i7 + 1;
                                            z = true;
                                        }
                                    } else if (c4 == '-') {
                                        i7 = i6;
                                        c5 = 6;
                                        if (c3 == 0) {
                                            c3 = 1;
                                            z3 = true;
                                        } else {
                                            if (c3 != 5) {
                                            }
                                            c3 = c5;
                                        }
                                        i6 = i7 + 1;
                                        z = true;
                                    } else if (c4 == '.') {
                                        i7 = i6;
                                        if (c3 == 2) {
                                            c5 = 3;
                                            c3 = c5;
                                            i6 = i7 + 1;
                                            z = true;
                                        }
                                    } else if (c4 >= '0' && c4 <= '9') {
                                        if (c3 == z || c3 == 0) {
                                            i8 = i6;
                                            j = -(c4 - '0');
                                            c3 = 2;
                                        } else if (c3 != 2) {
                                            i8 = i6;
                                            if (c3 == 3) {
                                                c3 = 4;
                                            } else if (c3 == 5 || c3 == 6) {
                                                c3 = 7;
                                            }
                                        } else if (j != 0) {
                                            i8 = i6;
                                            long j2 = (10 * j) - ((long) (c4 - '0'));
                                            z2 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                            j = j2;
                                        }
                                        i7 = i8;
                                        i6 = i7 + 1;
                                        z = true;
                                    } else if (!l(c4)) {
                                        if (c3 != 2 && z2 && ((j != Long.MIN_VALUE || z3) && (j != 0 || !z3))) {
                                            if (!z3) {
                                                j = -j;
                                            }
                                            this.j = j;
                                            this.f10604e += i6;
                                            i10 = 15;
                                        } else if (c3 != 2 || c3 == 4 || c3 == 7) {
                                            this.k = i6;
                                            i10 = 16;
                                        }
                                        i9 = i10;
                                        this.i = i9;
                                    }
                                    if (i9 != 0) {
                                        return i9;
                                    }
                                    if (!l(this.f10603d[this.f10604e])) {
                                        D("Expected value");
                                        throw null;
                                    }
                                    d();
                                    i = 10;
                                } else {
                                    i7 = i6;
                                    if (c3 == 5) {
                                        c5 = 6;
                                        c3 = c5;
                                        i6 = i7 + 1;
                                        z = true;
                                    }
                                }
                            } else if (i6 != cArr.length) {
                                if (!i(i6 + 1)) {
                                    i4 = this.f10604e;
                                    i5 = this.f;
                                    c4 = cArr[i4 + i6];
                                    if (c4 == '+') {
                                        i7 = i6;
                                        if (c3 == 5) {
                                            c5 = 6;
                                            c3 = c5;
                                            i6 = i7 + 1;
                                            z = true;
                                        }
                                    } else if (c4 != 'E') {
                                        i7 = i6;
                                        if (c3 != 2) {
                                        }
                                        c3 = 5;
                                        i6 = i7 + 1;
                                        z = true;
                                    } else {
                                        i7 = i6;
                                        if (c3 != 2) {
                                        }
                                        c3 = 5;
                                        i6 = i7 + 1;
                                        z = true;
                                    }
                                }
                                if (c3 != 2) {
                                    if (c3 != 2) {
                                    }
                                    this.k = i6;
                                    i10 = 16;
                                } else {
                                    if (c3 != 2) {
                                    }
                                    this.k = i6;
                                    i10 = 16;
                                }
                                i9 = i10;
                                this.i = i9;
                                if (i9 != 0) {
                                    return i9;
                                }
                                if (!l(this.f10603d[this.f10604e])) {
                                    D("Expected value");
                                    throw null;
                                }
                                d();
                                i = 10;
                            }
                            i9 = 0;
                            if (i9 != 0) {
                                return i9;
                            }
                            if (!l(this.f10603d[this.f10604e])) {
                                D("Expected value");
                                throw null;
                            }
                            d();
                            i = 10;
                        }
                    }
                    int length = str.length();
                    int i17 = 1;
                    while (true) {
                        if (i17 >= length) {
                            if ((this.f10604e + length >= this.f && !i(length + 1)) || !l(this.f10603d[this.f10604e + length])) {
                                this.f10604e += length;
                                this.i = i3;
                                break;
                            }
                            break;
                        }
                        if ((this.f10604e + i17 < this.f || i(i17 + 1)) && ((c2 = this.f10603d[this.f10604e + i17]) == str.charAt(i17) || c2 == str2.charAt(i17))) {
                            i17++;
                        }
                        i3 = 0;
                        break;
                    }
                    if (i3 != 0) {
                        return i3;
                    }
                    cArr = this.f10603d;
                    i4 = this.f10604e;
                    i5 = this.f;
                    boolean z4 = true;
                    i6 = 0;
                    c3 = 0;
                    boolean z5 = false;
                    long j3 = 0;
                    while (true) {
                        if (i4 + i6 != i5) {
                            c4 = cArr[i4 + i6];
                            if (c4 == '+') {
                                i7 = i6;
                                if (c3 == 5) {
                                    c5 = 6;
                                    c3 = c5;
                                    i6 = i7 + 1;
                                    z = true;
                                }
                            } else if (c4 != 'E') {
                                i7 = i6;
                                if (c3 != 2) {
                                }
                                c3 = 5;
                                i6 = i7 + 1;
                                z = true;
                            } else {
                                i7 = i6;
                                if (c3 != 2) {
                                }
                                c3 = 5;
                                i6 = i7 + 1;
                                z = true;
                            }
                        } else if (i6 != cArr.length) {
                            if (!i(i6 + 1)) {
                                i4 = this.f10604e;
                                i5 = this.f;
                                c4 = cArr[i4 + i6];
                                if (c4 == '+') {
                                    i7 = i6;
                                    if (c3 == 5) {
                                        c5 = 6;
                                        c3 = c5;
                                        i6 = i7 + 1;
                                        z = true;
                                    }
                                } else if (c4 != 'E') {
                                    i7 = i6;
                                    if (c3 != 2) {
                                    }
                                    c3 = 5;
                                    i6 = i7 + 1;
                                    z = true;
                                } else {
                                    i7 = i6;
                                    if (c3 != 2) {
                                    }
                                    c3 = 5;
                                    i6 = i7 + 1;
                                    z = true;
                                }
                            }
                            if (c3 != 2) {
                                if (c3 != 2) {
                                }
                                this.k = i6;
                                i10 = 16;
                            } else {
                                if (c3 != 2) {
                                }
                                this.k = i6;
                                i10 = 16;
                            }
                            i9 = i10;
                            this.i = i9;
                            if (i9 != 0) {
                                return i9;
                            }
                            if (!l(this.f10603d[this.f10604e])) {
                                D("Expected value");
                                throw null;
                            }
                            d();
                            i = 10;
                        }
                        i9 = 0;
                        if (i9 != 0) {
                            return i9;
                        }
                        if (!l(this.f10603d[this.f10604e])) {
                            D("Expected value");
                            throw null;
                        }
                        d();
                        i = 10;
                    }
                } else {
                    i = 1;
                }
            }
            if (i12 != i2 && i12 != 2) {
                D("Unexpected value");
                throw null;
            }
            d();
            this.f10604e -= i2;
            i = 7;
        } else {
            d();
            i = 8;
        }
        this.i = i;
        return i;
    }

    public void g() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 4) {
            StringBuilder sbJ = c.a.a.a.a.j("Expected END_ARRAY but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
        int i = this.n - 1;
        this.n = i;
        int[] iArr = this.p;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    public void h() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 2) {
            StringBuilder sbJ = c.a.a.a.a.j("Expected END_OBJECT but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
        int i = this.n - 1;
        this.n = i;
        this.o[i] = null;
        int[] iArr = this.p;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.i = 0;
    }

    public final boolean i(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.f10603d;
        int i4 = this.h;
        int i5 = this.f10604e;
        this.h = i4 - i5;
        int i6 = this.f;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f = 0;
        }
        this.f10604e = 0;
        do {
            Reader reader = this.f10601b;
            int i8 = this.f;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f + i9;
            this.f = i2;
            if (this.g == 0 && (i3 = this.h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f10604e++;
                this.h = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public String j() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    public boolean k() throws IOException {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        return (iF == 2 || iF == 4) ? false : true;
    }

    public final boolean l(char c2) throws d {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d();
        return false;
    }

    public String m() {
        return " at line " + (this.g + 1) + " column " + ((this.f10604e - this.h) + 1) + " path " + j();
    }

    public boolean n() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 5) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iF != 6) {
            StringBuilder sbJ = c.a.a.a.a.j("Expected a boolean but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double o() throws IOException {
        String strU;
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iF == 16) {
            this.l = new String(this.f10603d, this.f10604e, this.k);
            this.f10604e += this.k;
        } else {
            if (iF == 8 || iF == 9) {
                strU = u(iF == 8 ? '\'' : '\"');
            } else if (iF == 10) {
                strU = w();
            } else if (iF != 11) {
                StringBuilder sbJ = c.a.a.a.a.j("Expected a double but was ");
                sbJ.append(x());
                sbJ.append(m());
                throw new IllegalStateException(sbJ.toString());
            }
            this.l = strU;
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        if (!this.f10602c && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new d("JSON forbids NaN and infinities: " + d2 + m());
        }
        this.l = null;
        this.i = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d2;
    }

    public int p() {
        String strU;
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            long j = this.j;
            int i = (int) j;
            if (j != i) {
                StringBuilder sbJ = c.a.a.a.a.j("Expected an int but was ");
                sbJ.append(this.j);
                sbJ.append(m());
                throw new NumberFormatException(sbJ.toString());
            }
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iF == 16) {
            this.l = new String(this.f10603d, this.f10604e, this.k);
            this.f10604e += this.k;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                StringBuilder sbJ2 = c.a.a.a.a.j("Expected an int but was ");
                sbJ2.append(x());
                sbJ2.append(m());
                throw new IllegalStateException(sbJ2.toString());
            }
            if (iF == 10) {
                strU = w();
            } else {
                strU = u(iF == 8 ? '\'' : '\"');
            }
            this.l = strU;
            try {
                int i3 = Integer.parseInt(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        int i5 = (int) d2;
        if (i5 != d2) {
            StringBuilder sbJ3 = c.a.a.a.a.j("Expected an int but was ");
            sbJ3.append(this.l);
            sbJ3.append(m());
            throw new NumberFormatException(sbJ3.toString());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i6 = this.n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long q() throws IOException {
        String strU;
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iF == 16) {
            this.l = new String(this.f10603d, this.f10604e, this.k);
            this.f10604e += this.k;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                StringBuilder sbJ = c.a.a.a.a.j("Expected a long but was ");
                sbJ.append(x());
                sbJ.append(m());
                throw new IllegalStateException(sbJ.toString());
            }
            if (iF == 10) {
                strU = w();
            } else {
                strU = u(iF == 8 ? '\'' : '\"');
            }
            this.l = strU;
            try {
                long j = Long.parseLong(this.l);
                this.i = 0;
                int[] iArr2 = this.p;
                int i2 = this.n - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.i = 11;
        double d2 = Double.parseDouble(this.l);
        long j2 = (long) d2;
        if (j2 != d2) {
            StringBuilder sbJ2 = c.a.a.a.a.j("Expected a long but was ");
            sbJ2.append(this.l);
            sbJ2.append(m());
            throw new NumberFormatException(sbJ2.toString());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i3 = this.n - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String r() {
        char c2;
        String strU;
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 14) {
            strU = w();
        } else {
            if (iF == 12) {
                c2 = '\'';
            } else {
                if (iF != 13) {
                    StringBuilder sbJ = c.a.a.a.a.j("Expected a name but was ");
                    sbJ.append(x());
                    sbJ.append(m());
                    throw new IllegalStateException(sbJ.toString());
                }
                c2 = '\"';
            }
            strU = u(c2);
        }
        this.i = 0;
        this.o[this.n - 1] = strU;
        return strU;
    }

    public final int s(boolean z) throws IOException {
        boolean z2;
        int i;
        char c2;
        char[] cArr = this.f10603d;
        while (true) {
            int i2 = this.f10604e;
            while (true) {
                int i3 = this.f;
                while (true) {
                    z2 = true;
                    if (i2 == i3) {
                        this.f10604e = i2;
                        if (!i(1)) {
                            if (!z) {
                                return -1;
                            }
                            StringBuilder sbJ = c.a.a.a.a.j("End of input");
                            sbJ.append(m());
                            throw new EOFException(sbJ.toString());
                        }
                        i2 = this.f10604e;
                        i3 = this.f;
                    }
                    i = i2 + 1;
                    c2 = cArr[i2];
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i;
                    } else if (c2 == ' ' || c2 == '\r' || c2 == '\t') {
                    }
                    i2 = i;
                }
                if (c2 != '/') {
                    this.f10604e = i;
                    if (c2 != '#') {
                        return c2;
                    }
                    d();
                    break;
                }
                this.f10604e = i;
                if (i == i3) {
                    this.f10604e = i - 1;
                    boolean zI = i(2);
                    this.f10604e++;
                    if (!zI) {
                        return c2;
                    }
                }
                d();
                int i4 = this.f10604e;
                char c3 = cArr[i4];
                if (c3 != '*') {
                    if (c3 == '/') {
                        this.f10604e = i4 + 1;
                        break;
                    }
                    return c2;
                }
                this.f10604e = i4 + 1;
                while (true) {
                    int i5 = 0;
                    if (this.f10604e + 2 > this.f && !i(2)) {
                        z2 = false;
                        break;
                    }
                    char[] cArr2 = this.f10603d;
                    int i6 = this.f10604e;
                    if (cArr2[i6] != '\n') {
                        while (true) {
                            if (i5 >= 2) {
                                break;
                            }
                            if (this.f10603d[this.f10604e + i5] != "*/".charAt(i5)) {
                                break;
                            }
                            i5++;
                        }
                    } else {
                        this.g++;
                        this.h = i6 + 1;
                    }
                    this.f10604e++;
                }
                if (!z2) {
                    D("Unterminated comment");
                    throw null;
                }
                i2 = this.f10604e + 2;
            }
            B();
        }
    }

    public void t() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 7) {
            StringBuilder sbJ = c.a.a.a.a.j("Expected null but was ");
            sbJ.append(x());
            sbJ.append(m());
            throw new IllegalStateException(sbJ.toString());
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
    }

    public String toString() {
        return getClass().getSimpleName() + m();
    }

    public final String u(char c2) throws d {
        char[] cArr = this.f10603d;
        StringBuilder sb = null;
        while (true) {
            int i = this.f10604e;
            int i2 = this.f;
            while (true) {
                if (i >= i2) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i - i) * 2, 16));
                    }
                    sb.append(cArr, i, i - i);
                    this.f10604e = i;
                    if (i(1)) {
                        break;
                    }
                    D("Unterminated string");
                    throw null;
                }
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.f10604e = i3;
                    int i4 = (i3 - i) - 1;
                    if (sb == null) {
                        return new String(cArr, i, i4);
                    }
                    sb.append(cArr, i, i4);
                    return sb.toString();
                }
                if (c3 == '\\') {
                    this.f10604e = i3;
                    int i5 = (i3 - i) - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i5 + 1) * 2, 16));
                    }
                    sb.append(cArr, i, i5);
                    sb.append(z());
                    break;
                }
                if (c3 == '\n') {
                    this.g++;
                    this.h = i3;
                }
                i = i3;
            }
        }
    }

    public String v() {
        String str;
        char c2;
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 10) {
            str = w();
        } else {
            if (iF == 8) {
                c2 = '\'';
            } else if (iF == 9) {
                c2 = '\"';
            } else if (iF == 11) {
                str = this.l;
                this.l = null;
            } else if (iF == 15) {
                str = Long.toString(this.j);
            } else {
                if (iF != 16) {
                    StringBuilder sbJ = c.a.a.a.a.j("Expected a string but was ");
                    sbJ.append(x());
                    sbJ.append(m());
                    throw new IllegalStateException(sbJ.toString());
                }
                str = new String(this.f10603d, this.f10604e, this.k);
                this.f10604e += this.k;
            }
            str = u(c2);
        }
        this.i = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String w() throws d {
        String string;
        int i = 0;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.f10604e;
                if (i3 + i2 < this.f) {
                    char c2 = this.f10603d[i3 + i2];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        d();
                    }
                    i = i2;
                } else if (i2 >= this.f10603d.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.f10603d, this.f10604e, i2);
                    this.f10604e += i2;
                    if (!i(1)) {
                    }
                } else if (!i(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.f10603d, this.f10604e, i);
                } else {
                    sb.append(this.f10603d, this.f10604e, i);
                    string = sb.toString();
                }
                this.f10604e += i;
                return string;
            }
        }
    }

    public b x() {
        int iF = this.i;
        if (iF == 0) {
            iF = f();
        }
        switch (iF) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void y(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.m = Arrays.copyOf(iArr, i3);
            this.p = Arrays.copyOf(this.p, i3);
            this.o = (String[]) Arrays.copyOf(this.o, i3);
        }
        int[] iArr2 = this.m;
        int i4 = this.n;
        this.n = i4 + 1;
        iArr2[i4] = i;
    }

    public final char z() throws d {
        int i;
        int i2;
        if (this.f10604e == this.f && !i(1)) {
            D("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.f10603d;
        int i3 = this.f10604e;
        int i4 = i3 + 1;
        this.f10604e = i4;
        char c2 = cArr[i3];
        if (c2 == '\n') {
            this.g++;
            this.h = i4;
        } else if (c2 != '\"' && c2 != '\'' && c2 != '/' && c2 != '\\') {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 != 'u') {
                D("Invalid escape sequence");
                throw null;
            }
            if (i4 + 4 > this.f && !i(4)) {
                D("Unterminated escape sequence");
                throw null;
            }
            char c3 = 0;
            int i5 = this.f10604e;
            int i6 = i5 + 4;
            while (i5 < i6) {
                char c4 = this.f10603d[i5];
                char c5 = (char) (c3 << 4);
                if (c4 < '0' || c4 > '9') {
                    if (c4 >= 'a' && c4 <= 'f') {
                        i = c4 - 'a';
                    } else {
                        if (c4 < 'A' || c4 > 'F') {
                            StringBuilder sbJ = c.a.a.a.a.j("\\u");
                            sbJ.append(new String(this.f10603d, this.f10604e, 4));
                            throw new NumberFormatException(sbJ.toString());
                        }
                        i = c4 - 'A';
                    }
                    i2 = i + 10;
                } else {
                    i2 = c4 - '0';
                }
                c3 = (char) (i2 + c5);
                i5++;
            }
            this.f10604e += 4;
            return c3;
        }
        return c2;
    }
}
