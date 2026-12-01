package c.d.b.a.e.a;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class vv1 implements st1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f8041c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j02 f8042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final st1 f8043b;

    public vv1(j02 j02Var, st1 st1Var) {
        this.f8042a = j02Var;
        this.f8043b = st1Var;
    }

    @Override // c.d.b.a.e.a.st1
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrE = uu1.f(this.f8042a).E();
        byte[] bArrA = this.f8043b.a(bArrE, f8041c);
        String strV = this.f8042a.v();
        x32 x32Var = x32.f8300c;
        byte[] bArrA2 = ((st1) uu1.k(strV, x32.B(bArrE, 0, bArrE.length), st1.class)).a(bArr, bArr2);
        int length = bArrA.length;
        return ByteBuffer.allocate(length + 4 + bArrA2.length).putInt(length).put(bArrA).put(bArrA2).array();
    }
}
