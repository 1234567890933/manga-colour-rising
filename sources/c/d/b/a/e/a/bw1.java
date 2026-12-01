package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class bw1 extends du1<l12> {
    public bw1() {
        super(l12.class, new zv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return l12.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        l12 l12Var = (l12) b62Var;
        v22.b(l12Var.v(), 0);
        if (l12Var.w().m() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<n12, l12> g() {
        return new aw1(this, n12.class);
    }
}
