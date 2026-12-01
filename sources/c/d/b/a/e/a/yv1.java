package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class yv1 extends du1<d12> {
    public yv1() {
        super(d12.class, new wv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.REMOTE;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return d12.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        v22.b(((d12) b62Var).v(), 0);
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<f12, d12> g() {
        return new xv1(this, f12.class);
    }
}
