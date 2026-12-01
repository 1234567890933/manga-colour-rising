package b.i.g;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f1433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f1434b;

    public c(m mVar, Handler handler) {
        this.f1433a = mVar;
        this.f1434b = handler;
    }

    public void a(j.a aVar) {
        int i = aVar.f1456b;
        if (!(i == 0)) {
            this.f1434b.post(new b(this, this.f1433a, i));
        } else {
            this.f1434b.post(new a(this, this.f1433a, aVar.f1455a));
        }
    }
}
