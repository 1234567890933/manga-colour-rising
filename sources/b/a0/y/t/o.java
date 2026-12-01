package b.a0.y.t;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import b.a0.t;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class o implements b.a0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.a0.y.t.t.a f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.r.a f643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a0.y.s.q f644c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.a0.y.t.s.c f645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ UUID f646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b.a0.h f647d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f648e;

        public a(b.a0.y.t.s.c cVar, UUID uuid, b.a0.h hVar, Context context) {
            this.f645b = cVar;
            this.f646c = uuid;
            this.f647d = hVar;
            this.f648e = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!(this.f645b.f665b instanceof b.a0.y.t.s.a.c)) {
                    String string = this.f646c.toString();
                    t tVarF = ((b.a0.y.s.r) o.this.f644c).f(string);
                    if (tVarF == null || tVarF.d()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    ((b.a0.y.d) o.this.f643b).f(string, this.f647d);
                    this.f648e.startService(b.a0.y.r.c.b(this.f648e, string, this.f647d));
                }
                this.f645b.k(null);
            } catch (Throwable th) {
                this.f645b.l(th);
            }
        }
    }

    static {
        b.a0.m.e("WMFgUpdater");
    }

    public o(WorkDatabase workDatabase, b.a0.y.r.a aVar, b.a0.y.t.t.a aVar2) {
        this.f643b = aVar;
        this.f642a = aVar2;
        this.f644c = workDatabase.q();
    }

    public c.d.c.a.a.a<Void> a(Context context, UUID uuid, b.a0.h hVar) {
        b.a0.y.t.s.c cVar = new b.a0.y.t.s.c();
        b.a0.y.t.t.a aVar = this.f642a;
        ((b.a0.y.t.t.b) aVar).f690a.execute(new a(cVar, uuid, hVar, context));
        return cVar;
    }
}
