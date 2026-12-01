package c.b.a.l.w.c;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends MediaDataSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f2697b;

    public c0(b0.d dVar, ByteBuffer byteBuffer) {
        this.f2697b = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f2697b.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.f2697b.limit()) {
            return -1;
        }
        this.f2697b.position((int) j);
        int iMin = Math.min(i2, this.f2697b.remaining());
        this.f2697b.get(bArr, i, iMin);
        return iMin;
    }
}
