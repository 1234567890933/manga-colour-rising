package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e22 implements st1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o22 f4239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hu1 f4240b;

    public e22(o22 o22Var, hu1 hu1Var) {
        this.f4239a = o22Var;
        this.f4240b = hu1Var;
    }

    @Override // c.d.b.a.e.a.st1
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = this.f4239a.a(bArr);
        return wh1.g0(bArrA, this.f4240b.a(wh1.g0(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }
}
