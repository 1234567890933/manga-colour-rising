package b.i.g;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Typeface f1430c;

    public a(c cVar, m mVar, Typeface typeface) {
        this.f1429b = mVar;
        this.f1430c = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f1429b;
        Typeface typeface = this.f1430c;
        b.i.c.b.h.a aVar = ((b.i.d.d.a) mVar).f1415a;
        if (aVar != null) {
            aVar.e(typeface);
        }
    }
}
