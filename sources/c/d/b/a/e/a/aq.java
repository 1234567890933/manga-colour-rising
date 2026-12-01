package c.d.b.a.e.a;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class aq implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f3552b;

    public aq(ByteBuffer byteBuffer) {
        this.f3552b = byteBuffer.duplicate();
    }

    public final int a(ByteBuffer byteBuffer) {
        if (this.f3552b.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), this.f3552b.remaining());
        byte[] bArr = new byte[iMin];
        this.f3552b.get(bArr);
        byteBuffer.put(bArr);
        return iMin;
    }

    public final long c() {
        return this.f3552b.position();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final void d(long j) {
        this.f3552b.position((int) j);
    }

    public final ByteBuffer f(long j, long j2) {
        int iPosition = this.f3552b.position();
        this.f3552b.position((int) j);
        ByteBuffer byteBufferSlice = this.f3552b.slice();
        byteBufferSlice.limit((int) j2);
        this.f3552b.position(iPosition);
        return byteBufferSlice;
    }
}
