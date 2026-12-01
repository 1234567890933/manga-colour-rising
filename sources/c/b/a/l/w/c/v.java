package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class v implements c.b.a.l.q<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2741a;

    public v(m mVar) {
        this.f2741a = mVar;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, c.b.a.l.o oVar) {
        m mVar = this.f2741a;
        return mVar.a(new s.b(parcelFileDescriptor, mVar.f2721d, mVar.f2720c), i, i2, oVar, m.k);
    }

    @Override // c.b.a.l.q
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, c.b.a.l.o oVar) {
        Objects.requireNonNull(this.f2741a);
        return true;
    }
}
