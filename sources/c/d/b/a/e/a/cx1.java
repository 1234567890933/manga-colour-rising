package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class cx1 extends du1<xz1> {
    public cx1() {
        super(xz1.class, new ax1(hu1.class));
    }

    public static final void h(xz1 xz1Var) throws GeneralSecurityException {
        v22.b(xz1Var.v(), 0);
        if (xz1Var.x().m() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        i(xz1Var.w());
    }

    public static void i(c02 c02Var) {
        if (c02Var.w() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int iOrdinal = c02Var.v().ordinal();
        if (iOrdinal == 1) {
            if (c02Var.w() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iOrdinal == 3) {
            if (c02Var.w() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c02Var.w() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return xz1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        h((xz1) b62Var);
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<zz1, xz1> g() {
        return new bx1(this, zz1.class);
    }
}
