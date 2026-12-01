package c.b.a.l.w.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements c.b.a.l.q<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.q<DataType, Bitmap> f2682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f2683b;

    public a(Resources resources, c.b.a.l.q<DataType, Bitmap> qVar) {
        this.f2683b = resources;
        this.f2682a = qVar;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<BitmapDrawable> a(DataType datatype, int i, int i2, c.b.a.l.o oVar) {
        return u.e(this.f2683b, this.f2682a.a(datatype, i, i2, oVar));
    }

    @Override // c.b.a.l.q
    public boolean b(DataType datatype, c.b.a.l.o oVar) {
        return this.f2682a.b(datatype, oVar);
    }
}
