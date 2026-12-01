package c.d.b.a.e.a;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class gq0 implements q92<ct1<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<bk1> f4845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4846b;

    public gq0(w92<bk1> w92Var, w92<Context> w92Var2) {
        this.f4845a = w92Var;
        this.f4846b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        bk1 bk1VarA = this.f4845a.a();
        final CookieManager cookieManagerK = c.d.b.a.a.v.u.B.f3186e.k(this.f4846b.a());
        sj1 sj1VarE = wh1.M0(new Callable(cookieManagerK) { // from class: c.d.b.a.e.a.cq0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CookieManager f3961a;

            {
                this.f3961a = cookieManagerK;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                CookieManager cookieManager = this.f3961a;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) ct2.j.f.a(w2.v0));
            }
        }, bk1VarA.f7504a, vj1.WEBVIEW_COOKIE, bk1VarA).e(1L, TimeUnit.SECONDS);
        final gj1 gj1Var = dq0.f4162a;
        return sj1VarE.d(Exception.class, new is1(gj1Var) { // from class: c.d.b.a.e.a.pj1
            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return hu0.a("");
            }
        }).f();
    }
}
