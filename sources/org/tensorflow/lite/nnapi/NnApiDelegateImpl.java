package org.tensorflow.lite.nnapi;

import d.a.a.b;
import d.a.a.i.a;
import java.util.Objects;
import org.tensorflow.lite.TensorFlowLite;

/* JADX INFO: loaded from: classes.dex */
public class NnApiDelegateImpl implements a.b, b, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10910b;

    public NnApiDelegateImpl(a.C0109a c0109a) {
        TensorFlowLite.a();
        Objects.requireNonNull(c0109a);
        this.f10910b = createDelegate(-1, null, null, null, -1, false, true, false, 0L);
    }

    public static native long createDelegate(int i, String str, String str2, String str3, int i2, boolean z, boolean z2, boolean z3, long j);

    public static native void deleteDelegate(long j);

    @Override // d.a.a.b
    public long b() {
        return this.f10910b;
    }

    @Override // d.a.a.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.f10910b;
        if (j != 0) {
            deleteDelegate(j);
            this.f10910b = 0L;
        }
    }
}
