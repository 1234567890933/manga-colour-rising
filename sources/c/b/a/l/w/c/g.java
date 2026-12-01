package c.b.a.l.w.c;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class g implements c.b.a.l.q<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2701a;

    public g(m mVar) {
        this.f2701a = mVar;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, c.b.a.l.o oVar) {
        AtomicReference<byte[]> atomicReference = c.b.a.r.a.f2871a;
        return this.f2701a.b(new c.b.a.r.a.C0075a(byteBuffer), i, i2, oVar, m.k);
    }

    @Override // c.b.a.l.q
    public boolean b(ByteBuffer byteBuffer, c.b.a.l.o oVar) {
        Objects.requireNonNull(this.f2701a);
        return true;
    }
}
