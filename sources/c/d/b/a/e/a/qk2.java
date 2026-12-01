package c.d.b.a.e.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class qk2 implements Choreographer.FrameCallback, Handler.Callback {
    public static final qk2 g = new qk2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f6902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f6903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HandlerThread f6904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Choreographer f6905e;
    public int f;

    public qk2() {
        HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
        this.f6904d = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f6903c = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f6902b = j;
        this.f6905e.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            this.f6905e = Choreographer.getInstance();
            return true;
        }
        if (i == 1) {
            int i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
                this.f6905e.postFrameCallback(this);
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        int i3 = this.f - 1;
        this.f = i3;
        if (i3 == 0) {
            this.f6905e.removeFrameCallback(this);
            this.f6902b = 0L;
        }
        return true;
    }
}
