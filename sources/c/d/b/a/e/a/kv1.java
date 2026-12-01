package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class kv1 extends du1<ky1> {
    public kv1() {
        super(ky1.class, new iv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return ky1.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        ky1 ky1Var = (ky1) b62Var;
        v22.b(ky1Var.v(), 0);
        v22.a(ky1Var.w().m());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<ny1, ky1> g() {
        return new jv1(this, ny1.class);
    }
}
