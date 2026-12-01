package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class hv1 extends du1<dy1> {
    public hv1() {
        super(dy1.class, new fv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return dy1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        dy1 dy1Var = (dy1) b62Var;
        v22.b(dy1Var.v(), 0);
        v22.a(dy1Var.x().m());
        if (dy1Var.w().v() != 12 && dy1Var.w().v() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<fy1, dy1> g() {
        return new gv1(this, fy1.class);
    }
}
