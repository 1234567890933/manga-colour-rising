package c.d.b.a.e.a;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class vz0 implements x90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f8060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8062c;

    public vz0(FileChannel fileChannel, long j, long j2) {
        this.f8060a = fileChannel;
        this.f8061b = j;
        this.f8062c = j2;
    }

    @Override // c.d.b.a.e.a.x90
    public final void a(MessageDigest[] messageDigestArr, long j, int i) throws IOException {
        MappedByteBuffer map = this.f8060a.map(FileChannel.MapMode.READ_ONLY, this.f8061b + j, i);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // c.d.b.a.e.a.x90
    public final long zza() {
        return this.f8062c;
    }
}
