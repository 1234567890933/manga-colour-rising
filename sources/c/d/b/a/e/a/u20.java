package c.d.b.a.e.a;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class u20 extends d92 {
    public u20(String str) {
        super(str);
    }

    @Override // c.d.b.a.e.a.d92
    public final void e(ByteBuffer byteBuffer) {
        byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
    }
}
