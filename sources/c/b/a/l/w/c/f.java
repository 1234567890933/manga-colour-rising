package c.b.a.l.w.c;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements c.b.a.l.s<Bitmap> {
    @Override // c.b.a.l.s
    public final c.b.a.l.u.w<Bitmap> a(Context context, c.b.a.l.u.w<Bitmap> wVar, int i, int i2) {
        if (!c.b.a.r.j.i(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        c.b.a.l.u.c0.d dVar = c.b.a.b.b(context).f2249b;
        Bitmap bitmap = wVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVar, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? wVar : e.e(bitmapC, dVar);
    }

    public abstract Bitmap c(c.b.a.l.u.c0.d dVar, Bitmap bitmap, int i, int i2);
}
