package c.d.b.a.e.a;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class cu extends ThreadLocal<ByteBuffer> {
    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ ByteBuffer initialValue() {
        return ByteBuffer.allocate(32);
    }
}
