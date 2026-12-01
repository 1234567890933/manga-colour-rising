package b.a0;

import android.os.Build;
import androidx.work.ListenableWorker;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UUID f432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a0.y.s.p f433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<String> f434c;

    public static abstract class a<B extends a<?, ?>, W extends v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a0.y.s.p f436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<String> f437c = new HashSet();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UUID f435a = UUID.randomUUID();

        public a(Class<? extends ListenableWorker> cls) {
            this.f436b = new b.a0.y.s.p(this.f435a.toString(), cls.getName());
            this.f437c.add(cls.getName());
        }

        public final W a() {
            o oVar = new o((o.a) this);
            d dVar = this.f436b.j;
            boolean z = (Build.VERSION.SDK_INT >= 24 && dVar.a()) || dVar.f397d || dVar.f395b || dVar.f396c;
            b.a0.y.s.p pVar = this.f436b;
            if (pVar.q) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f435a = UUID.randomUUID();
            b.a0.y.s.p pVar2 = new b.a0.y.s.p(this.f436b);
            this.f436b = pVar2;
            pVar2.f588a = this.f435a.toString();
            return oVar;
        }
    }

    public v(UUID uuid, b.a0.y.s.p pVar, Set<String> set) {
        this.f432a = uuid;
        this.f433b = pVar;
        this.f434c = set;
    }

    public String a() {
        return this.f432a.toString();
    }
}
