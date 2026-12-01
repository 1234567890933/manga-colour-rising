package b.i.g;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class n implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1465b;

    public static class a extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1466b;

        public a(Runnable runnable, String str, int i) {
            super(runnable, str);
            this.f1466b = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(this.f1466b);
            super.run();
        }
    }

    public n(String str, int i) {
        this.f1464a = str;
        this.f1465b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new a(runnable, this.f1464a, this.f1465b);
    }
}
