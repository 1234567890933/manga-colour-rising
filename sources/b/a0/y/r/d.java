package b.a0.y.r;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Notification f561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f562d;

    public d(SystemForegroundService systemForegroundService, int i, Notification notification) {
        this.f562d = systemForegroundService;
        this.f560b = i;
        this.f561c = notification;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f562d.f.notify(this.f560b, this.f561c);
    }
}
