package c.d.b.a.e.a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3771a;

    public final long a(ByteBuffer byteBuffer) {
        u10 u10Var;
        t00 t00Var;
        long j = this.f3771a;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator<ty> it = new ww(new aq(byteBufferDuplicate), dq.f4161c).f().iterator();
            while (true) {
                u10Var = null;
                if (!it.hasNext()) {
                    t00Var = null;
                    break;
                }
                ty next = it.next();
                if (next instanceof t00) {
                    t00Var = (t00) next;
                    break;
                }
            }
            for (ty tyVar : t00Var.f()) {
                if (tyVar instanceof u10) {
                    u10Var = (u10) tyVar;
                    break;
                }
            }
            long j2 = (u10Var.n * 1000) / u10Var.m;
            this.f3771a = j2;
            return j2;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
