package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class zw1 extends du1<jx1> {
    public zw1() {
        super(jx1.class, new xw1(hu1.class));
    }

    public static void h(nx1 nx1Var) {
        if (nx1Var.v() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (nx1Var.v() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return jx1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final void d(b62 b62Var) throws GeneralSecurityException {
        jx1 jx1Var = (jx1) b62Var;
        v22.b(jx1Var.v(), 0);
        if (jx1Var.w().m() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
        h(jx1Var.x());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<lx1, jx1> g() {
        return new yw1(lx1.class);
    }
}
