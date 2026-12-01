package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class y71 implements o81<z71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yk f8510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f8511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8512c;

    public y71(yk ykVar, dt1 dt1Var, Context context) {
        this.f8510a = ykVar;
        this.f8511b = dt1Var;
        this.f8512c = context;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<z71> zza() {
        return this.f8511b.d(new Callable(this) { // from class: c.d.b.a.e.a.x71

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final y71 f8316a;

            {
                this.f8316a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                Long l;
                y71 y71Var = this.f8316a;
                if (!y71Var.f8510a.f(y71Var.f8512c)) {
                    return new z71(null, null, null, null, null);
                }
                String strG = y71Var.f8510a.g(y71Var.f8512c);
                if (strG == null) {
                    strG = "";
                }
                String str2 = strG;
                String strH = y71Var.f8510a.h(y71Var.f8512c);
                if (strH == null) {
                    strH = "";
                }
                String str3 = strH;
                String strI = y71Var.f8510a.i(y71Var.f8512c);
                if (strI == null) {
                    strI = "";
                }
                String str4 = strI;
                yk ykVar = y71Var.f8510a;
                Context context = y71Var.f8512c;
                if (ykVar.f(context)) {
                    synchronized (ykVar.f8570b) {
                        str = ykVar.f8572d;
                        if (str == null) {
                            str = yk.m(context) ? (String) ykVar.e("getAppIdOrigin", ykVar.f8572d, jk.f5425a) : "fa";
                            ykVar.f8572d = str;
                        }
                    }
                } else {
                    str = null;
                }
                String str5 = str == null ? "" : str;
                if ("TIME_OUT".equals(str3)) {
                    l = (Long) ct2.j.f.a(w2.X);
                } else {
                    l = null;
                }
                return new z71(str2, str3, str4, str5, l);
            }
        });
    }
}
