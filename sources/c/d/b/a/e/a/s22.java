package c.d.b.a.e.a;

import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes.dex */
public final class s22 implements hu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gx1 f7204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7205b;

    public s22(gx1 gx1Var, int i) throws InvalidAlgorithmParameterException {
        this.f7204a = gx1Var;
        this.f7205b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        gx1Var.a(new byte[0], i);
    }

    @Override // c.d.b.a.e.a.hu1
    public final byte[] a(byte[] bArr) {
        return this.f7204a.a(bArr, this.f7205b);
    }
}
