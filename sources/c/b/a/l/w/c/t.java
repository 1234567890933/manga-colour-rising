package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t implements c.b.a.l.q<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2738a = new d();

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(InputStream inputStream, int i, int i2, c.b.a.l.o oVar) throws IOException {
        InputStream inputStream2 = inputStream;
        AtomicReference<byte[]> atomicReference = c.b.a.r.a.f2871a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = c.b.a.r.a.f2871a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i3 = inputStream2.read(andSet);
            if (i3 < 0) {
                c.b.a.r.a.f2871a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return this.f2738a.a(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i, i2, oVar);
            }
            byteArrayOutputStream.write(andSet, 0, i3);
        }
    }

    @Override // c.b.a.l.q
    public /* bridge */ /* synthetic */ boolean b(InputStream inputStream, c.b.a.l.o oVar) {
        return true;
    }
}
