package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class ow1 extends du1<qz1> {
    public ow1() {
        super(qz1.class, new nw1(yt1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.ASYMMETRIC_PUBLIC;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return qz1.z(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        qz1 qz1Var = (qz1) b62Var;
        v22.b(qz1Var.v(), 0);
        wh1.O(qz1Var.w());
    }
}
