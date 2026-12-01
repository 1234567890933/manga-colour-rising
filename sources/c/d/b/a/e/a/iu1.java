package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class iu1<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h02 f5271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g12 f5272d;

    /* JADX WARN: Multi-variable type inference failed */
    public iu1(Object obj, byte[] bArr, h02 h02Var, g12 g12Var) {
        this.f5269a = obj;
        this.f5270b = Arrays.copyOf(bArr, bArr.length);
        this.f5271c = h02Var;
        this.f5272d = g12Var;
    }

    public final byte[] a() {
        byte[] bArr = this.f5270b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
