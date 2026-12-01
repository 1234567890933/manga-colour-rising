package c.b.a.k;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f2314c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2312a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2315d = 0;

    public final boolean a() {
        return this.f2314c.f2308b != 0;
    }

    public c b() {
        if (this.f2313b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f2314c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.f2314c.f = f();
            this.f2314c.g = f();
            int iC = c();
            c cVar = this.f2314c;
            cVar.h = (iC & 128) != 0;
            cVar.i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f2314c.j = c();
            c cVar2 = this.f2314c;
            c();
            Objects.requireNonNull(cVar2);
            if (this.f2314c.h && !a()) {
                c cVar3 = this.f2314c;
                cVar3.f2307a = e(cVar3.i);
                c cVar4 = this.f2314c;
                cVar4.k = cVar4.f2307a[cVar4.j];
            }
        } else {
            this.f2314c.f2308b = 1;
        }
        if (!a()) {
            boolean z = false;
            while (!z && !a() && this.f2314c.f2309c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 != 1) {
                        if (iC3 == 249) {
                            this.f2314c.f2310d = new b();
                            c();
                            int iC4 = c();
                            b bVar = this.f2314c.f2310d;
                            int i2 = (iC4 & 28) >> 2;
                            bVar.g = i2;
                            if (i2 == 0) {
                                bVar.g = 1;
                            }
                            bVar.f = (iC4 & 1) != 0;
                            int iF = f();
                            if (iF < 2) {
                                iF = 10;
                            }
                            b bVar2 = this.f2314c.f2310d;
                            bVar2.i = iF * 10;
                            bVar2.h = c();
                            c();
                        } else if (iC3 != 254 && iC3 == 255) {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            for (int i3 = 0; i3 < 11; i3++) {
                                sb2.append((char) this.f2312a[i3]);
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    byte[] bArr = this.f2312a;
                                    if (bArr[0] == 1) {
                                        byte b2 = bArr[1];
                                        byte b3 = bArr[2];
                                        Objects.requireNonNull(this.f2314c);
                                    }
                                    if (this.f2315d <= 0) {
                                        break;
                                    }
                                } while (!a());
                            }
                        }
                    }
                    g();
                } else if (iC2 == 44) {
                    c cVar5 = this.f2314c;
                    if (cVar5.f2310d == null) {
                        cVar5.f2310d = new b();
                    }
                    cVar5.f2310d.f2302a = f();
                    this.f2314c.f2310d.f2303b = f();
                    this.f2314c.f2310d.f2304c = f();
                    this.f2314c.f2310d.f2305d = f();
                    int iC5 = c();
                    boolean z2 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    b bVar3 = this.f2314c.f2310d;
                    bVar3.f2306e = (iC5 & 64) != 0;
                    if (z2) {
                        bVar3.k = e(iPow);
                    } else {
                        bVar3.k = null;
                    }
                    this.f2314c.f2310d.j = this.f2313b.position();
                    c();
                    g();
                    if (!a()) {
                        c cVar6 = this.f2314c;
                        cVar6.f2309c++;
                        cVar6.f2311e.add(cVar6.f2310d);
                    }
                } else if (iC2 != 59) {
                    this.f2314c.f2308b = 1;
                } else {
                    z = true;
                }
            }
            c cVar7 = this.f2314c;
            if (cVar7.f2309c < 0) {
                cVar7.f2308b = 1;
            }
        }
        return this.f2314c;
    }

    public final int c() {
        try {
            return this.f2313b.get() & 255;
        } catch (Exception unused) {
            this.f2314c.f2308b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f2315d = iC;
        if (iC <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.f2315d;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.f2313b.get(this.f2312a, i, i2);
                i += i2;
            } catch (Exception e2) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f2315d, e2);
                }
                this.f2314c.f2308b = 1;
                return;
            }
        }
    }

    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f2313b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f2314c.f2308b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.f2313b.getShort();
    }

    public final void g() {
        int iC;
        do {
            iC = c();
            this.f2313b.position(Math.min(this.f2313b.position() + iC, this.f2313b.limit()));
        } while (iC > 0);
    }
}
