package d.a.a.j.a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f10838a;

    public a(Bitmap bitmap) {
        c.d.b.b.a.c(bitmap, "Cannot load null bitmap.");
        c.d.b.b.a.b(bitmap.getConfig().equals(Bitmap.Config.ARGB_8888), "Only supports loading ARGB_8888 bitmaps.");
        this.f10838a = bitmap;
    }

    public Object clone() {
        Bitmap bitmap = this.f10838a;
        return new a(bitmap.copy(bitmap.getConfig(), this.f10838a.isMutable()));
    }
}
