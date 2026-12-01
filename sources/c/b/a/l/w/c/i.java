package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class i extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2703b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(c.b.a.l.m.f2340a);

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f2703b);
    }

    @Override // c.b.a.l.w.c.f
    public Bitmap c(c.b.a.l.u.c0.d dVar, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = z.f2752a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapD = dVar.d(i, i2, z.c(bitmap));
        bitmapD.setHasAlpha(bitmap.hasAlpha());
        z.a(bitmap, bitmapD, matrix);
        return bitmapD;
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return -599754482;
    }
}
