package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class ev1 extends du1<wx1> {
    public ev1() {
        super(wx1.class, new cv1(o22.class));
    }

    public static final void h(wx1 wx1Var) throws GeneralSecurityException {
        v22.b(wx1Var.v(), 0);
        v22.a(wx1Var.x().m());
        i(wx1Var.w());
    }

    public static final void i(ay1 ay1Var) throws GeneralSecurityException {
        if (ay1Var.v() < 12 || ay1Var.v() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return wx1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        h((wx1) b62Var);
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<yx1, wx1> g() {
        return new dv1(this, yx1.class);
    }
}
