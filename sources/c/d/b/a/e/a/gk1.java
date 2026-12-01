package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class gk1 implements q92<zb> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f4803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f4804b;

    public gk1(fk1 fk1Var, w92<Context> w92Var, w92<tm> w92Var2) {
        this.f4803a = w92Var;
        this.f4804b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        zb zbVar;
        Context contextB = ((gt) this.f4803a).b();
        tm tmVarB = ((pt) this.f4804b).b();
        synchronized (new Object()) {
            Context applicationContext = contextB.getApplicationContext();
            if (applicationContext != null) {
                contextB = applicationContext;
            }
            zbVar = new zb(contextB, tmVarB, (String) ct2.j.f.a(w2.f8074a));
        }
        return zbVar;
    }
}
