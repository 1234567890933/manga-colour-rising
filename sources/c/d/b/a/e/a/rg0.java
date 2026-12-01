package c.d.b.a.e.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes.dex */
public final class rg0 implements tp1<kr2, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ double f7091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sg0 f7093c;

    public rg0(sg0 sg0Var, double d2, boolean z) {
        this.f7093c = sg0Var;
        this.f7091a = d2;
        this.f7092b = z;
    }

    @Override // c.d.b.a.e.a.tp1
    public final Bitmap a(kr2 kr2Var) {
        sg0 sg0Var = this.f7093c;
        byte[] bArr = kr2Var.f5709b;
        double d2 = this.f7091a;
        boolean z = this.f7092b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (d2 * 160.0d);
        if (!z) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        o2<Boolean> o2Var = w2.F3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            options.inJustDecodeBounds = true;
            sg0Var.a(bArr, options);
            options.inJustDecodeBounds = false;
            int i = options.outWidth * options.outHeight;
            if (i > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i - 1) / ((Integer) ct2Var.f.a(w2.G3)).intValue())) / 2);
            }
        }
        return sg0Var.a(bArr, options);
    }
}
