package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class yq extends qq implements xp {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public yp f8613e;
    public String f;
    public boolean g;
    public Exception h;
    public boolean i;

    public yq(so soVar, ro roVar) {
        super(soVar);
        yp ypVar = new yp(soVar.getContext(), roVar, this.f6933d.get());
        this.f8613e = ypVar;
        ypVar.l = this;
    }

    public static final String r(String str) {
        String strValueOf = String.valueOf(im.b(str));
        return strValueOf.length() != 0 ? "cache:".concat(strValueOf) : new String("cache:");
    }

    public static String t(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(str).length(), 2, String.valueOf(canonicalName).length(), String.valueOf(message).length()));
        c.a.a.a.a.k(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.xp
    public final void a(String str, Exception exc) {
        b.v.c.w1("Precache exception", exc);
    }

    @Override // c.d.b.a.e.a.xp
    public final void b(String str, Exception exc) {
        String str2 = (String) ct2.j.f.a(w2.i);
        if (str2 != null) {
            List listAsList = Arrays.asList(str2.split(","));
            if (listAsList.contains("all") || listAsList.contains(exc.getClass().getCanonicalName())) {
                return;
            }
        }
        this.h = exc;
        b.v.c.w1("Precache error", exc);
        s(str);
    }

    @Override // c.d.b.a.e.a.xp
    public final void c(final boolean z, final long j) {
        final so soVar = this.f6933d.get();
        if (soVar != null) {
            zm.f8795e.execute(new Runnable(soVar, z, j) { // from class: c.d.b.a.e.a.xq

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final so f8414b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final boolean f8415c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final long f8416d;

                {
                    this.f8414b = soVar;
                    this.f8415c = z;
                    this.f8416d = j;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f8414b.K0(this.f8415c, this.f8416d);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.xp
    public final void d(int i, int i2) {
    }

    @Override // c.d.b.a.e.a.xp
    public final void f(int i) {
    }

    @Override // c.d.b.a.e.a.qq
    public final void g() {
        yp ypVar = this.f8613e;
        if (ypVar != null) {
            ypVar.l = null;
            ypVar.o();
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final boolean i(String str) {
        return j(str, new String[]{str});
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x024c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [c.d.b.a.e.a.qq] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [long] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // c.d.b.a.e.a.qq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(String str, String[] strArr) throws Throwable {
        boolean z;
        String str2;
        yq yqVar;
        ?? r2;
        ?? r3;
        String str3;
        yq yqVar2;
        String str4;
        yq yqVar3;
        yq yqVar4;
        ?? r18;
        yq yqVar5;
        yq yqVar6;
        ?? r19;
        ?? r4;
        String str5;
        long jA;
        yq yqVar7;
        yq yqVar8;
        ?? r5;
        long j;
        yq yqVar9 = this;
        yqVar9.f = str;
        String strR = r(str);
        ?? r110 = "error";
        boolean z2 = false;
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            yp ypVar = yqVar9.f8613e;
            String str6 = yqVar9.f6932c;
            Objects.requireNonNull(ypVar);
            ypVar.n(uriArr, str6, ByteBuffer.allocate(0), false);
            so soVar = yqVar9.f6933d.get();
            if (soVar != null) {
                soVar.u(strR, yqVar9);
            }
            c.d.b.a.b.k.b bVar = c.d.b.a.a.v.u.B.j;
            long jA2 = bVar.a();
            o2<Long> o2Var = w2.r;
            ct2 ct2Var = ct2.j;
            long jLongValue = ((Long) ct2Var.f.a(o2Var)).longValue();
            long jLongValue2 = ((Long) ct2Var.f.a(w2.q)).longValue() * 1000;
            long jIntValue = ((Integer) ct2Var.f.a(w2.p)).intValue();
            boolean zBooleanValue = ((Boolean) ct2Var.f.a(w2.d1)).booleanValue();
            yq yqVar10 = yqVar9;
            ?? r6 = -1;
            while (true) {
                try {
                    synchronized (this) {
                        try {
                            if (bVar.a() - jA2 > jLongValue2) {
                                long j2 = jLongValue2;
                                StringBuilder sb = new StringBuilder(47);
                                sb.append("Timeout reached. Limit: ");
                                sb.append(j2);
                                sb.append(" ms");
                                throw new IOException(sb.toString());
                            }
                            if (yqVar10.g) {
                                Exception exc = yqVar10.h;
                                try {
                                    if (exc != null) {
                                        throw exc;
                                    }
                                    throw new IOException("Abort requested before buffering finished. ");
                                } catch (Throwable th) {
                                    th = th;
                                    r110 = r6;
                                    z = z2;
                                    r110 = r110;
                                    str4 = strR;
                                    yqVar9 = yqVar9;
                                    yqVar3 = yqVar10;
                                    yqVar4 = yqVar9;
                                    str3 = str4;
                                    r19 = r110;
                                    str = str;
                                    yqVar6 = yqVar3;
                                    yqVar5 = yqVar4;
                                    r18 = r19;
                                    while (true) {
                                        try {
                                            throw th;
                                        } catch (Exception e2) {
                                            e = e2;
                                            r3 = r18;
                                            r2 = yqVar6;
                                            yqVar2 = yqVar5;
                                            String message = e.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
                                            sb2.append("Failed to preload url ");
                                            sb2.append(str);
                                            sb2.append(" Exception: ");
                                            sb2.append(message);
                                            b.v.c.t1(sb2.toString());
                                            yqVar2.g();
                                            r2.p(str, str3, r3, t(r3, e));
                                            return z;
                                        }
                                    }
                                }
                            }
                            if (!yqVar10.i) {
                                gd2 gd2Var = yqVar10.f8613e.h;
                                if (gd2Var == null) {
                                    throw new IOException("ExoPlayer was released during preloading.");
                                }
                                long jD = gd2Var.d();
                                if (jD > 0) {
                                    if (gd2Var.o.f() || gd2Var.l > 0) {
                                        str5 = strR;
                                        jA = gd2Var.u;
                                    } else {
                                        try {
                                            try {
                                                gd2Var.o.d(gd2Var.t.f5161a, gd2Var.h, false);
                                                str5 = strR;
                                                try {
                                                    jA = bd2.a(gd2Var.t.f5164d) + bd2.a(0L);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    str4 = str5;
                                                    z = false;
                                                    yqVar3 = yqVar10;
                                                    yqVar4 = yqVar9;
                                                    str3 = str4;
                                                    r19 = r110;
                                                    str = str;
                                                    yqVar6 = yqVar3;
                                                    yqVar5 = yqVar4;
                                                    r18 = r19;
                                                    while (true) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                z = false;
                                                r110 = r110;
                                                str4 = strR;
                                                yqVar9 = yqVar9;
                                                yqVar3 = yqVar10;
                                                yqVar4 = yqVar9;
                                                str3 = str4;
                                                r19 = r110;
                                                str = str;
                                                yqVar6 = yqVar3;
                                                yqVar5 = yqVar4;
                                                r18 = r19;
                                                while (true) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str4 = strR;
                                        }
                                    }
                                    long j3 = jA;
                                    if (j3 != r6) {
                                        boolean z3 = j3 > 0;
                                        if (zBooleanValue) {
                                            yp ypVar2 = yqVar10.f8613e;
                                            j = !ypVar2.m() ? ypVar2.m : 0L;
                                        } else {
                                            j = -1;
                                        }
                                        try {
                                            z = false;
                                            str4 = str5;
                                            try {
                                                im.f5220b.post(new lq(this, str, str5, j3, jD, j, zBooleanValue ? yqVar10.f8613e.p() : -1L, zBooleanValue ? yqVar10.f8613e.q() : -1L, z3, yp.u, yp.v));
                                                r5 = j3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                yq yqVar11 = this;
                                                yqVar7 = yqVar11;
                                                yqVar8 = yqVar11;
                                                str3 = str4;
                                                yqVar6 = yqVar8;
                                                yqVar5 = yqVar7;
                                                r18 = r110;
                                                while (true) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            str4 = str5;
                                            z = false;
                                            yq yqVar12 = this;
                                            yqVar7 = yqVar12;
                                            yqVar8 = yqVar12;
                                            str3 = str4;
                                            yqVar6 = yqVar8;
                                            yqVar5 = yqVar7;
                                            r18 = r110;
                                            while (true) {
                                                throw th;
                                            }
                                        }
                                    } else {
                                        str4 = str5;
                                        z = false;
                                        r5 = r6;
                                    }
                                    if (j3 >= jD) {
                                        im.f5220b.post(new oq(this, str, str4, jD));
                                        yqVar9 = this;
                                    } else {
                                        yqVar9 = this;
                                        try {
                                            if (yqVar9.f8613e.m < jIntValue || j3 <= 0) {
                                                yqVar10 = yqVar9;
                                                r4 = r5;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            yq yqVar13 = yqVar9;
                                            yqVar7 = yqVar13;
                                            yqVar8 = yqVar13;
                                            str3 = str4;
                                            yqVar6 = yqVar8;
                                            yqVar5 = yqVar7;
                                            r18 = r110;
                                            while (true) {
                                                throw th;
                                            }
                                        }
                                    }
                                } else {
                                    bVar = bVar;
                                    jIntValue = jIntValue;
                                    jLongValue2 = jLongValue2;
                                    z = z2;
                                    str4 = strR;
                                    yqVar9 = yqVar9;
                                    r4 = r6;
                                }
                                try {
                                    try {
                                        try {
                                            yqVar10.wait(jLongValue);
                                        } catch (InterruptedException unused) {
                                            throw new IOException("Wait interrupted.");
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        r19 = r4;
                                        yqVar4 = yqVar9;
                                        str3 = str4;
                                        yqVar3 = yqVar10;
                                        str = str;
                                        yqVar6 = yqVar3;
                                        yqVar5 = yqVar4;
                                        r18 = r19;
                                        while (true) {
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    yqVar3 = yqVar10;
                                    yqVar4 = yqVar9;
                                    str3 = str4;
                                    r19 = r110;
                                    str = str;
                                    yqVar6 = yqVar3;
                                    yqVar5 = yqVar4;
                                    r18 = r19;
                                    while (true) {
                                        throw th;
                                    }
                                }
                            }
                            return true;
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    }
                    return true;
                    bVar = bVar;
                    yqVar9 = yqVar9;
                    jLongValue = jLongValue;
                    jIntValue = jIntValue;
                    jLongValue2 = jLongValue2;
                    z2 = z;
                    strR = str4;
                    r6 = r4;
                } catch (Exception e3) {
                    e = e3;
                    z = z2;
                    str2 = strR;
                    yqVar = yqVar9;
                    yqVar9 = yqVar10;
                    str = str;
                    r2 = yqVar9;
                    r3 = "error";
                    str3 = str2;
                    yqVar2 = yqVar;
                    String message2 = e.getMessage();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message2).length());
                    sb3.append("Failed to preload url ");
                    sb3.append(str);
                    sb3.append(" Exception: ");
                    sb3.append(message2);
                    b.v.c.t1(sb3.toString());
                    yqVar2.g();
                    r2.p(str, str3, r3, t(r3, e));
                    return z;
                }
            }
        } catch (Exception e4) {
            e = e4;
            z = false;
            str2 = strR;
            yqVar = yqVar9;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void k(int i) {
        np npVar = this.f8613e.f8604c;
        synchronized (npVar) {
            npVar.f6315c = ((long) i) * 1000;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void l(int i) {
        np npVar = this.f8613e.f8604c;
        synchronized (npVar) {
            npVar.f6314b = ((long) i) * 1000;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void m(int i) {
        np npVar = this.f8613e.f8604c;
        synchronized (npVar) {
            npVar.f6316d = ((long) i) * 1000;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void n(int i) {
        np npVar = this.f8613e.f8604c;
        synchronized (npVar) {
            npVar.f6317e = ((long) i) * 1000;
        }
    }

    @Override // c.d.b.a.e.a.qq
    public final void o() {
        s(null);
    }

    public final void s(String str) {
        synchronized (this) {
            this.g = true;
            notify();
            g();
        }
        String str2 = this.f;
        if (str2 != null) {
            String strR = r(str2);
            Exception exc = this.h;
            if (exc != null) {
                p(this.f, strR, "badUrl", t(str, exc));
            } else {
                p(this.f, strR, "externalAbort", "Programmatic precache abort.");
            }
        }
    }
}
