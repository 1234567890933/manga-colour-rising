package c.b.a.l.u;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2576b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((w) message.obj).d();
            return true;
        }
    }

    public synchronized void a(w<?> wVar, boolean z) {
        if (this.f2575a || z) {
            this.f2576b.obtainMessage(1, wVar).sendToTarget();
        } else {
            this.f2575a = true;
            wVar.d();
            this.f2575a = false;
        }
    }
}
