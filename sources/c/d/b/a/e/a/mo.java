package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class mo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6097b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6096a = TimeUnit.MILLISECONDS.toNanos(((Long) ct2.j.f.a(w2.w)).longValue());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6098c = true;

    public final void a(SurfaceTexture surfaceTexture, zn znVar) {
        if (znVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (this.f6098c || Math.abs(timestamp - this.f6097b) >= this.f6096a) {
            this.f6098c = false;
            this.f6097b = timestamp;
            c.d.b.a.a.v.b.g1.i.post(new lo(znVar));
        }
    }
}
