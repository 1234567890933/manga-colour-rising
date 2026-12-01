package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class fx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jc f4656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f4657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kx f4658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f8<Object> f4659e = new cx(this);
    public final f8<Object> f = new ex(this);

    public fx(String str, jc jcVar, Executor executor) {
        this.f4655a = str;
        this.f4656b = jcVar;
        this.f4657c = executor;
    }

    public static /* synthetic */ boolean b(fx fxVar, Map map) {
        if (map == null) {
            return false;
        }
        String str = (String) map.get("hashCode");
        return !TextUtils.isEmpty(str) && str.equals(fxVar.f4655a);
    }

    public final void a(kx kxVar) {
        jc jcVar = this.f4656b;
        final f8<Object> f8Var = this.f4659e;
        jcVar.a();
        ct1<ob> ct1Var = jcVar.f5364b;
        final String str = "/updateActiveView";
        is1 is1Var = new is1(str, f8Var) { // from class: c.d.b.a.e.a.hc

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f4956a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final f8 f4957b;

            {
                this.f4956a = str;
                this.f4957b = f8Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                ob obVar = (ob) obj;
                obVar.M0(this.f4956a, this.f4957b);
                return hu0.a(obVar);
            }
        };
        dt1 dt1Var = zm.f;
        jcVar.f5364b = hu0.s(ct1Var, is1Var, dt1Var);
        jc jcVar2 = this.f4656b;
        final f8<Object> f8Var2 = this.f;
        jcVar2.a();
        final String str2 = "/untrackActiveViewUnit";
        jcVar2.f5364b = hu0.s(jcVar2.f5364b, new is1(str2, f8Var2) { // from class: c.d.b.a.e.a.hc

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f4956a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final f8 f4957b;

            {
                this.f4956a = str2;
                this.f4957b = f8Var2;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                ob obVar = (ob) obj;
                obVar.M0(this.f4956a, this.f4957b);
                return hu0.a(obVar);
            }
        }, dt1Var);
        this.f4658d = kxVar;
    }
}
