package c.d.b.a.a.v.b;

import android.content.Context;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.f3;
import c.d.b.a.e.a.ho;
import c.d.b.a.e.a.is;
import c.d.b.a.e.a.jm;
import c.d.b.a.e.a.nj;
import c.d.b.a.e.a.pm;
import c.d.b.a.e.a.se2;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.zd;
import java.io.File;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f3 f3053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3054b = new Object();

    public d0(Context context) {
        f3 f3Var;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f3054b) {
            try {
                if (f3053a == null) {
                    w2.a(context);
                    if (((Boolean) ct2.j.f.a(w2.k2)).booleanValue()) {
                        f3Var = new f3(new nj(new File(context.getCacheDir(), "admob_volley"), 20971520), new p(context, new ho()), 4);
                        f3Var.a();
                    } else {
                        f3Var = new f3(new nj(new is(context.getApplicationContext()), 5242880), new zd(new ho()), 4);
                        f3Var.a();
                    }
                    f3053a = f3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ct1<String> a(int i, String str, Map<String, String> map, byte[] bArr) {
        a0 a0Var = new a0();
        x xVar = new x(str, a0Var);
        byte[] bArr2 = null;
        pm pmVar = new pm(null);
        y yVar = new y(i, str, a0Var, xVar, bArr, map, pmVar);
        if (pm.d()) {
            try {
                Map<String, String> mapL = yVar.l();
                byte[] bArr3 = yVar.p;
                if (bArr3 != null) {
                    bArr2 = bArr3;
                }
                if (pm.d()) {
                    pmVar.f("onNetworkRequest", new jm(str, "GET", mapL, bArr2));
                }
            } catch (se2 e2) {
                b.v.c.t1(e2.getMessage());
            }
        }
        f3053a.b(yVar);
        return a0Var;
    }
}
