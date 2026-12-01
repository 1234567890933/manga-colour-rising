package c.d.b.a.e.a;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class zm1 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = cn1.i;
        if (handler != null) {
            handler.post(cn1.j);
            cn1.i.postDelayed(cn1.k, 200L);
        }
    }
}
