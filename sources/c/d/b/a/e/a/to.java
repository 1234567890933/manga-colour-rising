package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class to {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g3 f7542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j3 f7543e;
    public final c.d.b.a.a.v.b.w f;
    public final long[] g;
    public final String[] h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ao n;
    public boolean o;
    public boolean p;
    public long q;

    public to(Context context, tm tmVar, String str, j3 j3Var, g3 g3Var) {
        c.d.b.a.a.v.b.v vVar = new c.d.b.a.a.v.b.v();
        vVar.a("min_1", Double.MIN_VALUE, 1.0d);
        vVar.a("1_5", 1.0d, 5.0d);
        vVar.a("5_10", 5.0d, 10.0d);
        vVar.a("10_20", 10.0d, 20.0d);
        vVar.a("20_30", 20.0d, 30.0d);
        vVar.a("30_max", 30.0d, Double.MAX_VALUE);
        this.f = new c.d.b.a.a.v.b.w(vVar);
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.q = -1L;
        this.f7539a = context;
        this.f7541c = tmVar;
        this.f7540b = str;
        this.f7543e = j3Var;
        this.f7542d = g3Var;
        String str2 = (String) ct2.j.f.a(w2.t);
        if (str2 == null) {
            this.h = new String[0];
            this.g = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, ",");
        int length = strArrSplit.length;
        this.h = new String[length];
        this.g = new long[length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.g[i] = Long.parseLong(strArrSplit[i]);
            } catch (NumberFormatException e2) {
                b.v.c.w1("Unable to parse frame hash target time number.", e2);
                this.g[i] = -1;
            }
        }
    }

    public final void a(ao aoVar) {
        b.v.c.A0(this.f7543e, this.f7542d, "vpc2");
        this.i = true;
        this.f7543e.c("vpn", aoVar.e());
        this.n = aoVar;
    }

    public final void b() {
        if (!this.i || this.j) {
            return;
        }
        b.v.c.A0(this.f7543e, this.f7542d, "vfr2");
        this.j = true;
    }

    public final void c() {
        if (!s4.f7211a.d().booleanValue() || this.o) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "native-player-metrics");
        bundle.putString("request", this.f7540b);
        bundle.putString("player", this.n.e());
        c.d.b.a.a.v.b.w wVar = this.f;
        Objects.requireNonNull(wVar);
        ArrayList<c.d.b.a.a.v.b.u> arrayList = new ArrayList(wVar.f3132a.length);
        int i = 0;
        while (true) {
            String[] strArr = wVar.f3132a;
            if (i >= strArr.length) {
                break;
            }
            String str = strArr[i];
            double d2 = wVar.f3134c[i];
            double d3 = wVar.f3133b[i];
            int i2 = wVar.f3135d[i];
            arrayList.add(new c.d.b.a.a.v.b.u(str, d2, d3, ((double) i2) / ((double) wVar.f3136e), i2));
            i++;
        }
        for (c.d.b.a.a.v.b.u uVar : arrayList) {
            String strValueOf = String.valueOf(uVar.f3124a);
            bundle.putString(strValueOf.length() != 0 ? "fps_c_".concat(strValueOf) : new String("fps_c_"), Integer.toString(uVar.f3128e));
            String strValueOf2 = String.valueOf(uVar.f3124a);
            bundle.putString(strValueOf2.length() != 0 ? "fps_p_".concat(strValueOf2) : new String("fps_p_"), Double.toString(uVar.f3127d));
        }
        int i3 = 0;
        while (true) {
            long[] jArr = this.g;
            if (i3 >= jArr.length) {
                c.d.b.a.a.v.u uVar2 = c.d.b.a.a.v.u.B;
                c.d.b.a.a.v.b.g1 g1Var = uVar2.f3184c;
                Context context = this.f7539a;
                String str2 = this.f7541c.f7519b;
                Objects.requireNonNull(g1Var);
                c.d.b.a.a.v.b.g1 g1Var2 = uVar2.f3184c;
                bundle.putString("device", c.d.b.a.a.v.b.g1.J());
                bundle.putString("eids", TextUtils.join(",", w2.b()));
                im imVar = ct2.j.f3976a;
                im.j(context, str2, "gmob-apps", bundle, new c.d.b.a.a.v.b.c1(context, str2));
                this.o = true;
                return;
            }
            String str3 = this.h[i3];
            if (str3 != null) {
                String strValueOf3 = String.valueOf(Long.valueOf(jArr[i3]));
                StringBuilder sb = new StringBuilder(strValueOf3.length() + 3);
                sb.append("fh_");
                sb.append(strValueOf3);
                bundle.putString(sb.toString(), str3);
            }
            i3++;
        }
    }

    public final void d(ao aoVar) {
        if (this.k && !this.l) {
            if (b.v.c.a1() && !this.l) {
                b.v.c.w0("VideoMetricsMixin first frame");
            }
            b.v.c.A0(this.f7543e, this.f7542d, "vff2");
            this.l = true;
        }
        long jD = c.d.b.a.a.v.u.B.j.d();
        if (this.m && this.p && this.q != -1) {
            long nanos = TimeUnit.SECONDS.toNanos(1L);
            long j = this.q;
            c.d.b.a.a.v.b.w wVar = this.f;
            double d2 = nanos / (jD - j);
            wVar.f3136e++;
            int i = 0;
            while (true) {
                double[] dArr = wVar.f3134c;
                if (i >= dArr.length) {
                    break;
                }
                double d3 = dArr[i];
                if (d3 <= d2 && d2 < wVar.f3133b[i]) {
                    int[] iArr = wVar.f3135d;
                    iArr[i] = iArr[i] + 1;
                }
                if (d2 < d3) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.p = this.m;
        this.q = jD;
        long jLongValue = ((Long) ct2.j.f.a(w2.u)).longValue();
        long jN = aoVar.n();
        int i2 = 0;
        while (true) {
            String[] strArr = this.h;
            if (i2 >= strArr.length) {
                return;
            }
            if (strArr[i2] == null && jLongValue > Math.abs(jN - this.g[i2])) {
                String[] strArr2 = this.h;
                int i3 = 8;
                Bitmap bitmap = aoVar.getBitmap(8, 8);
                long j2 = 63;
                int i4 = 0;
                long j3 = 0;
                while (i4 < i3) {
                    int i5 = 0;
                    while (i5 < i3) {
                        int pixel = bitmap.getPixel(i5, i4);
                        j3 |= (Color.green(pixel) + (Color.red(pixel) + Color.blue(pixel)) > 128 ? 1L : 0L) << ((int) j2);
                        i5++;
                        j2--;
                        i3 = 8;
                    }
                    i4++;
                    i3 = 8;
                }
                strArr2[i2] = String.format("%016X", Long.valueOf(j3));
                return;
            }
            i2++;
        }
    }

    public final void e() {
        this.m = true;
        if (!this.j || this.k) {
            return;
        }
        b.v.c.A0(this.f7543e, this.f7542d, "vfp2");
        this.k = true;
    }
}
