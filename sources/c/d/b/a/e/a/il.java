package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class il implements x90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f5218a;

    public il(ByteBuffer byteBuffer) {
        this.f5218a = byteBuffer.slice();
    }

    @Override // c.d.b.a.e.a.x90
    public final void a(MessageDigest[] messageDigestArr, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (this.f5218a) {
            int i2 = (int) j;
            this.f5218a.position(i2);
            this.f5218a.limit(i2 + i);
            byteBufferSlice = this.f5218a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // c.d.b.a.e.a.x90
    public final long zza() {
        return this.f5218a.capacity();
    }
}
