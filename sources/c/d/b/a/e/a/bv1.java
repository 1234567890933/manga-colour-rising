package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class bv1 extends du1<rx1> {
    public bv1() {
        super(rx1.class, new zu1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.SYMMETRIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return rx1.y(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        rx1 rx1Var = (rx1) b62Var;
        v22.b(rx1Var.v(), 0);
        new ev1();
        ev1.h(rx1Var.w());
        new cx1();
        cx1.h(rx1Var.x());
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<tx1, rx1> g() {
        return new av1(this, tx1.class);
    }
}
