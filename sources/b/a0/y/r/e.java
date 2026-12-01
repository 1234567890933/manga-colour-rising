package b.a0.y.r;

import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f564c;

    public e(SystemForegroundService systemForegroundService, int i) {
        this.f564c = systemForegroundService;
        this.f563b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f564c.f.cancel(this.f563b);
    }
}
