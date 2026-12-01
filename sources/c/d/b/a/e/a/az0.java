package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class az0<AdT> implements is1<hg1, AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bk1 f3609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t40 f3610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl1 f3611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final el1 f3612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f3613e;
    public final ScheduledExecutorService f;
    public final a10<AdT> g;
    public final uy0 h;
    public final mv0 i;

    public az0(bk1 bk1Var, uy0 uy0Var, t40 t40Var, bl1 bl1Var, el1 el1Var, a10<AdT> a10Var, Executor executor, ScheduledExecutorService scheduledExecutorService, mv0 mv0Var) {
        this.f3609a = bk1Var;
        this.h = uy0Var;
        this.f3610b = t40Var;
        this.f3611c = bl1Var;
        this.f3612d = el1Var;
        this.g = a10Var;
        this.f3613e = executor;
        this.f = scheduledExecutorService;
        this.i = mv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.is1
    public final ct1 a(hg1 hg1Var) {
        String strO;
        int i;
        final hg1 hg1Var2 = hg1Var;
        int i2 = hg1Var2.f4989b.f4770b.f8749e;
        if (i2 == 0) {
            strO = "No ad config.";
        } else if (i2 < 200 || i2 >= 300) {
            strO = (i2 < 300 || i2 >= 400) ? c.a.a.a.a.o(46, "Received error HTTP response code: ", i2) : "No location header to follow redirect or too many redirects.";
        } else if (((Boolean) ct2.j.f.a(w2.c3)).booleanValue()) {
            strO = "No ad config.";
        } else {
            strO = "No fill.";
        }
        yf1 yf1Var = hg1Var2.f4989b.f4770b.h;
        if (yf1Var != null) {
            strO = yf1Var.f8550a;
        }
        o2<Boolean> o2Var = w2.N4;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && (i = hg1Var2.f4989b.f4770b.f8749e) != 0 && (i < 200 || i >= 300)) {
            return new xs1(new yy0(3, strO));
        }
        ij1 ij1VarF = wh1.q(new xs1(new yy0(3, strO)), vj1.RENDER_CONFIG_INIT, this.f3609a).f();
        this.f3610b.E0(new vw(hg1Var2, this.f3612d, this.f3611c), this.f3613e);
        if (((Boolean) ct2Var.f.a(w2.O4)).booleanValue()) {
            for (wf1 wf1Var : hg1Var2.f4989b.f4769a) {
                mv0 mv0Var = this.i;
                Objects.requireNonNull(mv0Var);
                String str = wf1Var.v;
                if (!mv0Var.f6154b.containsKey(str)) {
                    Bundle bundle = new Bundle();
                    Iterator<String> itKeys = wf1Var.u.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            bundle.putString(next, wf1Var.u.getString(next));
                        } catch (JSONException unused) {
                        }
                    }
                    ms2 ms2Var = new ms2(wf1Var.D, 0L, null, bundle);
                    mv0Var.f6153a.add(ms2Var);
                    mv0Var.f6154b.put(str, ms2Var);
                }
                Iterator<String> it = wf1Var.f8143a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.i.a(wf1Var, 0L, b.v.c.d1(1, null, null));
                        break;
                    }
                    hv0<AdT> hv0VarA = this.g.a(wf1Var.f8144b, it.next());
                    if (hv0VarA != null && hv0VarA.a(hg1Var2, wf1Var)) {
                        break;
                    }
                }
            }
        }
        int i3 = 0;
        for (final wf1 wf1Var2 : hg1Var2.f4989b.f4769a) {
            for (String str2 : wf1Var2.f8143a) {
                final hv0<AdT> hv0VarA2 = this.g.a(wf1Var2.f8144b, str2);
                if (hv0VarA2 != null && hv0VarA2.a(hg1Var2, wf1Var2)) {
                    sj1<I> sj1VarA = this.f3609a.a(vj1.RENDER_CONFIG_WATERFALL, ij1VarF);
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 26);
                    sb.append("render-config-");
                    sb.append(i3);
                    sb.append("-");
                    sb.append(str2);
                    String string = sb.toString();
                    tj1 tj1Var = sj1VarA.f;
                    ij1VarF = new sj1(tj1Var, sj1VarA.f7298a, string, sj1VarA.f7300c, sj1VarA.f7301d, hu0.q(sj1VarA.f7302e, Throwable.class, new is1(this, hg1Var2, wf1Var2, hv0VarA2) { // from class: c.d.b.a.e.a.zy0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final az0 f8867a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final hg1 f8868b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final wf1 f8869c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final hv0 f8870d;

                        {
                            this.f8867a = this;
                            this.f8868b = hg1Var2;
                            this.f8869c = wf1Var2;
                            this.f8870d = hv0VarA2;
                        }

                        @Override // c.d.b.a.e.a.is1
                        public final ct1 a(Object obj) {
                            az0 az0Var = this.f8867a;
                            hg1 hg1Var3 = this.f8868b;
                            wf1 wf1Var3 = this.f8869c;
                            hv0 hv0Var = this.f8870d;
                            uy0 uy0Var = az0Var.h;
                            zf1 zf1Var = hg1Var3.f4989b.f4770b;
                            ct1 ct1VarR = hu0.r(hv0Var.b(hg1Var3, wf1Var3), wf1Var3.M, TimeUnit.MILLISECONDS, az0Var.f);
                            long jC = uy0Var.f7817a.c();
                            String str3 = wf1Var3.v;
                            if (str3 != null) {
                                ct1VarR.d(new vs1(ct1VarR, new ty0(uy0Var, jC, str3, wf1Var3, zf1Var)), zm.f);
                            }
                            return ct1VarR;
                        }
                    }, tj1Var.f7504a)).f();
                    break;
                }
            }
            i3++;
        }
        return ij1VarF;
    }
}
