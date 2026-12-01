package c.d.b.a.e.a;

import android.content.Context;
import android.net.TrafficStats;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class ur {
    public static final ir a(final Context context, final ws wsVar, final String str, final boolean z, final boolean z2, final ga2 ga2Var, final r3 r3Var, final tm tmVar, j3 j3Var, final c.d.b.a.a.v.n nVar, final c.d.b.a.a.v.c cVar, final yn2 yn2Var, final wf1 wf1Var, final zf1 zf1Var) throws tr {
        w2.a(context);
        try {
            return (ir) b.v.c.J0(new dq1(context, wsVar, str, z, z2, ga2Var, r3Var, tmVar, nVar, cVar, yn2Var, wf1Var, zf1Var) { // from class: c.d.b.a.e.a.rr

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Context f7153a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ws f7154b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f7155c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final boolean f7156d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final boolean f7157e;
                public final ga2 f;
                public final r3 g;
                public final tm h;
                public final c.d.b.a.a.v.n i;
                public final c.d.b.a.a.v.c j;
                public final yn2 k;
                public final wf1 l;
                public final zf1 m;

                {
                    this.f7153a = context;
                    this.f7154b = wsVar;
                    this.f7155c = str;
                    this.f7156d = z;
                    this.f7157e = z2;
                    this.f = ga2Var;
                    this.g = r3Var;
                    this.h = tmVar;
                    this.i = nVar;
                    this.j = cVar;
                    this.k = yn2Var;
                    this.l = wf1Var;
                    this.m = zf1Var;
                }

                @Override // c.d.b.a.e.a.dq1
                public final Object zza() {
                    Context context2 = this.f7153a;
                    ws wsVar2 = this.f7154b;
                    String str2 = this.f7155c;
                    boolean z3 = this.f7156d;
                    boolean z4 = this.f7157e;
                    ga2 ga2Var2 = this.f;
                    r3 r3Var2 = this.g;
                    tm tmVar2 = this.h;
                    c.d.b.a.a.v.n nVar2 = this.i;
                    c.d.b.a.a.v.c cVar2 = this.j;
                    yn2 yn2Var2 = this.k;
                    wf1 wf1Var2 = this.l;
                    zf1 zf1Var2 = this.m;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i = bs.b0;
                        xr xrVar = new xr(new bs(new vs(context2), wsVar2, str2, z3, ga2Var2, r3Var2, tmVar2, nVar2, cVar2, yn2Var2, wf1Var2, zf1Var2));
                        xrVar.setWebViewClient(c.d.b.a.a.v.u.B.f3186e.l(xrVar, yn2Var2, z4));
                        xrVar.setWebChromeClient(new hr(xrVar));
                        return xrVar;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            });
        } catch (Throwable th) {
            throw new tr(th);
        }
    }
}
