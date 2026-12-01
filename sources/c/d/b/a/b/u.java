package c.d.b.a.b;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3363d;

    public u(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f3363d = bArr;
    }

    @Override // c.d.b.a.b.t
    public final byte[] h0() {
        return this.f3363d;
    }
}
