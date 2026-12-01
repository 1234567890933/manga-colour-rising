package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class mw1 extends nu1<nz1, qz1> {
    public mw1() {
        super(nz1.class, new kw1(xt1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.ASYMMETRIC_PRIVATE;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return nz1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final void d(b62 b62Var) throws GeneralSecurityException {
        nz1 nz1Var = (nz1) b62Var;
        if (nz1Var.x().m() == 0) {
            throw new GeneralSecurityException("invalid ECIES private key");
        }
        v22.b(nz1Var.v(), 0);
        wh1.O(nz1Var.w().w());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<iz1, nz1> g() {
        return new lw1(this, iz1.class);
    }
}
