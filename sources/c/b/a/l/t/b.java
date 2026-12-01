package c.b.a.l.t;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager f2351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f2352d;

    public b(AssetManager assetManager, String str) {
        this.f2351c = assetManager;
        this.f2350b = str;
    }

    @Override // c.b.a.l.t.d
    public void b() {
        T t = this.f2352d;
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
        }
    }

    public abstract void c(T t);

    @Override // c.b.a.l.t.d
    public void cancel() {
    }

    public abstract T d(AssetManager assetManager, String str);

    @Override // c.b.a.l.t.d
    public c.b.a.l.a e() {
        return c.b.a.l.a.LOCAL;
    }

    @Override // c.b.a.l.t.d
    public void f(c.b.a.e eVar, d.a<? super T> aVar) {
        try {
            T tD = d(this.f2351c, this.f2350b);
            this.f2352d = tD;
            aVar.d(tD);
        } catch (IOException e2) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e2);
            }
            aVar.c(e2);
        }
    }
}
