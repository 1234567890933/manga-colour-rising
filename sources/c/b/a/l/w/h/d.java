package c.b.a.l.w.h;

import c.b.a.l.o;
import c.b.a.l.u.w;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d implements e<c.b.a.l.w.g.c, byte[]> {
    @Override // c.b.a.l.w.h.e
    public w<byte[]> a(w<c.b.a.l.w.g.c> wVar, o oVar) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = wVar.get().f2770b.f2774a.f2776a.g().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = c.b.a.r.a.f2871a;
        c.b.a.r.a.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new c.b.a.r.a.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar != null && bVar.f2874a == 0 && bVar.f2875b == bVar.f2876c.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.position(0);
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new c.b.a.l.w.d.b(bArrArray);
    }
}
