package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class nv1 extends du1<qy1> {
    public nv1() {
        super(qy1.class, new lv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return qy1.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        qy1 qy1Var = (qy1) b62Var;
        v22.b(qy1Var.v(), 0);
        v22.a(qy1Var.w().m());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<sy1, qy1> g() {
        return new mv1(this, sy1.class);
    }
}
