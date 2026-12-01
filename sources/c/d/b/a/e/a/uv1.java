package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class uv1 extends du1<y02> {
    public uv1() {
        super(y02.class, new rv1(st1.class));
    }

    @Override // c.d.b.a.e.a.du1
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // c.d.b.a.e.a.du1
    public final f02 b() {
        return f02.REMOTE;
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ b62 c(x32 x32Var) {
        return y02.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.du1
    public final /* bridge */ /* synthetic */ void d(b62 b62Var) throws GeneralSecurityException {
        v22.b(((y02) b62Var).v(), 0);
    }

    @Override // c.d.b.a.e.a.du1
    public final bu1<a12, y02> g() {
        return new sv1(this, a12.class);
    }
}
