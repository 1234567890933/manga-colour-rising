package c.b.a.l.v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<n<Model, Data>> f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.i.i.c<List<Throwable>> f2624b;

    public static class a<Data> implements c.b.a.l.t.d<Data>, c.b.a.l.t.d.a<Data> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<c.b.a.l.t.d<Data>> f2625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.i.i.c<List<Throwable>> f2626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c.b.a.e f2628e;
        public c.b.a.l.t.d.a<? super Data> f;
        public List<Throwable> g;
        public boolean h;

        public a(List<c.b.a.l.t.d<Data>> list, b.i.i.c<List<Throwable>> cVar) {
            this.f2626c = cVar;
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f2625b = list;
            this.f2627d = 0;
        }

        @Override // c.b.a.l.t.d
        public Class<Data> a() {
            return this.f2625b.get(0).a();
        }

        @Override // c.b.a.l.t.d
        public void b() {
            List<Throwable> list = this.g;
            if (list != null) {
                this.f2626c.a(list);
            }
            this.g = null;
            Iterator<c.b.a.l.t.d<Data>> it = this.f2625b.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // c.b.a.l.t.d.a
        public void c(Exception exc) {
            List<Throwable> list = this.g;
            Objects.requireNonNull(list, "Argument must not be null");
            list.add(exc);
            g();
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
            this.h = true;
            Iterator<c.b.a.l.t.d<Data>> it = this.f2625b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // c.b.a.l.t.d.a
        public void d(Data data) {
            if (data != null) {
                this.f.d(data);
            } else {
                g();
            }
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return this.f2625b.get(0).e();
        }

        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super Data> aVar) {
            this.f2628e = eVar;
            this.f = aVar;
            this.g = this.f2626c.b();
            this.f2625b.get(this.f2627d).f(eVar, this);
            if (this.h) {
                cancel();
            }
        }

        public final void g() {
            if (this.h) {
                return;
            }
            if (this.f2627d < this.f2625b.size() - 1) {
                this.f2627d++;
                f(this.f2628e, this.f);
            } else {
                Objects.requireNonNull(this.g, "Argument must not be null");
                this.f.c(new c.b.a.l.u.r("Fetch failed", new ArrayList(this.g)));
            }
        }
    }

    public q(List<n<Model, Data>> list, b.i.i.c<List<Throwable>> cVar) {
        this.f2623a = list;
        this.f2624b = cVar;
    }

    @Override // c.b.a.l.v.n
    public n.a<Data> a(Model model, int i, int i2, c.b.a.l.o oVar) {
        n.a<Data> aVarA;
        int size = this.f2623a.size();
        ArrayList arrayList = new ArrayList(size);
        c.b.a.l.m mVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.f2623a.get(i3);
            if (nVar.b(model) && (aVarA = nVar.a(model, i, i2, oVar)) != null) {
                mVar = aVarA.f2616a;
                arrayList.add(aVarA.f2618c);
            }
        }
        if (arrayList.isEmpty() || mVar == null) {
            return null;
        }
        return new n.a<>(mVar, new a(arrayList, this.f2624b));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Model model) {
        Iterator<n<Model, Data>> it = this.f2623a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("MultiModelLoader{modelLoaders=");
        sbJ.append(Arrays.toString(this.f2623a.toArray()));
        sbJ.append('}');
        return sbJ.toString();
    }
}
