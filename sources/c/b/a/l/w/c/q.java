package c.b.a.l.w.c;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class q extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2726b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(c.b.a.l.m.f2340a);

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f2726b);
    }

    @Override // c.b.a.l.w.c.f
    public Bitmap c(c.b.a.l.u.c0.d dVar, Bitmap bitmap, int i, int i2) {
        return z.b(dVar, bitmap, i, i2);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return 1572326941;
    }
}
