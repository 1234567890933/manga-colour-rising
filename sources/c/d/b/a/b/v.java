package c.d.b.a.b;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WeakReference<byte[]> f3364e = new WeakReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference<byte[]> f3365d;

    public v(byte[] bArr) {
        super(bArr);
        this.f3365d = f3364e;
    }

    public abstract byte[] P1();

    @Override // c.d.b.a.b.t
    public final byte[] h0() {
        byte[] bArrP1;
        synchronized (this) {
            bArrP1 = this.f3365d.get();
            if (bArrP1 == null) {
                bArrP1 = P1();
                this.f3365d = new WeakReference<>(bArrP1);
            }
        }
        return bArrP1;
    }
}
