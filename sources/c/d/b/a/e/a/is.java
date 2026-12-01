package c.d.b.a.e.a;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class is implements xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f5255a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5256b;

    public is(Context context) {
        this.f5256b = context;
    }

    @Override // c.d.b.a.e.a.xi
    public final File zza() {
        if (this.f5255a == null) {
            this.f5255a = new File(this.f5256b.getCacheDir(), "volley");
        }
        return this.f5255a;
    }
}
