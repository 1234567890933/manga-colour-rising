package c.d.b.a.e.a;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class bf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ze2 f3701b = new ze2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f3702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3703d;

    public bf2(int i) {
    }

    public final void a() {
        this.f3700a = 0;
        ByteBuffer byteBuffer = this.f3702c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final boolean b() {
        return c(4);
    }

    public final boolean c(int i) {
        return (this.f3700a & i) == i;
    }

    public final ByteBuffer d(int i) {
        ByteBuffer byteBuffer = this.f3702c;
        int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        StringBuilder sb = new StringBuilder(44);
        sb.append("Buffer too small (");
        sb.append(iCapacity);
        sb.append(" < ");
        sb.append(i);
        sb.append(")");
        throw new IllegalStateException(sb.toString());
    }
}
