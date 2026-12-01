package c.d.b.a.e.a;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
public final class je2 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioTrack f5385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ qe2 f5386c;

    public je2(qe2 qe2Var, AudioTrack audioTrack) {
        this.f5386c = qe2Var;
        this.f5385b = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            this.f5385b.flush();
            this.f5385b.release();
        } finally {
            this.f5386c.f6860e.open();
        }
    }
}
