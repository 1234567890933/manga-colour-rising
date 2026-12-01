package b.a0.y.q.f;

import android.content.Context;
import b.a0.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> {
    public static final String f = m.e("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.a0.y.t.t.a f539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f541c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<b.a0.y.q.a<T>> f542d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f543e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f544b;

        public a(List list) {
            this.f544b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f544b.iterator();
            while (it.hasNext()) {
                ((b.a0.y.q.a) it.next()).a(d.this.f543e);
            }
        }
    }

    public d(Context context, b.a0.y.t.t.a aVar) {
        this.f540b = context.getApplicationContext();
        this.f539a = aVar;
    }

    public abstract T a();

    public void b(b.a0.y.q.a<T> aVar) {
        synchronized (this.f541c) {
            if (this.f542d.remove(aVar) && this.f542d.isEmpty()) {
                e();
            }
        }
    }

    public void c(T t) {
        synchronized (this.f541c) {
            T t2 = this.f543e;
            if (t2 != t && (t2 == null || !t2.equals(t))) {
                this.f543e = t;
                ((b.a0.y.t.t.b) this.f539a).f692c.execute(new a(new ArrayList(this.f542d)));
            }
        }
    }

    public abstract void d();

    public abstract void e();
}
