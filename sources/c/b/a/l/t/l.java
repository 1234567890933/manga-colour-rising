package c.b.a.l.t;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContentResolver f2371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f2372d;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f2371c = contentResolver;
        this.f2370b = uri;
    }

    @Override // c.b.a.l.t.d
    public void b() {
        T t = this.f2372d;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(T t);

    @Override // c.b.a.l.t.d
    public void cancel() {
    }

    public abstract T d(Uri uri, ContentResolver contentResolver);

    @Override // c.b.a.l.t.d
    public c.b.a.l.a e() {
        return c.b.a.l.a.LOCAL;
    }

    @Override // c.b.a.l.t.d
    public final void f(c.b.a.e eVar, d.a<? super T> aVar) {
        try {
            T tD = d(this.f2370b, this.f2371c);
            this.f2372d = tD;
            aVar.d(tD);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e2);
            }
            aVar.c(e2);
        }
    }
}
