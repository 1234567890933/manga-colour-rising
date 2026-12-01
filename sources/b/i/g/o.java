package b.i.g;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class o<T> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Callable<T> f1467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.i.i.a<T> f1468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f1469d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.i.i.a f1470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f1471c;

        public a(o oVar, b.i.i.a aVar, Object obj) {
            this.f1470b = aVar;
            this.f1471c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            this.f1470b.a(this.f1471c);
        }
    }

    public o(Handler handler, Callable<T> callable, b.i.i.a<T> aVar) {
        this.f1467b = callable;
        this.f1468c = aVar;
        this.f1469d = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        T tCall;
        try {
            tCall = this.f1467b.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f1469d.post(new a(this, this.f1468c, tCall));
    }
}
