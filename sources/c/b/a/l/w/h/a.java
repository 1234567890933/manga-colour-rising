package c.b.a.l.w.h;

import android.graphics.Bitmap;
import c.b.a.l.o;
import c.b.a.l.u.w;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f2789a = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2790b = 100;

    @Override // c.b.a.l.w.h.e
    public w<byte[]> a(w<Bitmap> wVar, o oVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wVar.get().compress(this.f2789a, this.f2790b, byteArrayOutputStream);
        wVar.d();
        return new c.b.a.l.w.d.b(byteArrayOutputStream.toByteArray());
    }
}
