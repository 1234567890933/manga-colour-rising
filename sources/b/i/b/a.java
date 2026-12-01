package b.i.b;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f1358b;

    public a(Activity activity) {
        this.f1358b = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1358b.isFinishing() || c.b(this.f1358b)) {
            return;
        }
        this.f1358b.recreate();
    }
}
