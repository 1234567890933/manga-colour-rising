package c.b.a.l.w.d;

import c.b.a.l.u.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements w<byte[]> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2757b;

    public b(byte[] bArr) {
        Objects.requireNonNull(bArr, "Argument must not be null");
        this.f2757b = bArr;
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return this.f2757b.length;
    }

    @Override // c.b.a.l.u.w
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // c.b.a.l.u.w
    public void d() {
    }

    @Override // c.b.a.l.u.w
    public byte[] get() {
        return this.f2757b;
    }
}
