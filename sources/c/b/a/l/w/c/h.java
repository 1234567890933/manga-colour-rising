package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c.b.a.l.q<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2702a = new d();

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, c.b.a.l.o oVar) {
        return this.f2702a.a(ImageDecoder.createSource(byteBuffer), i, i2, oVar);
    }

    @Override // c.b.a.l.q
    public /* bridge */ /* synthetic */ boolean b(ByteBuffer byteBuffer, c.b.a.l.o oVar) {
        return true;
    }
}
