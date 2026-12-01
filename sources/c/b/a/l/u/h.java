package c.b.a.l.u;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c.b.a.l.v.n.a<?>> f2480a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.b.a.l.m> f2481b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.b.a.d f2482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2484e;
    public int f;
    public Class<?> g;
    public i.d h;
    public c.b.a.l.o i;
    public Map<Class<?>, c.b.a.l.s<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public c.b.a.l.m n;
    public c.b.a.e o;
    public k p;
    public boolean q;
    public boolean r;

    public List<c.b.a.l.m> a() {
        if (!this.m) {
            this.m = true;
            this.f2481b.clear();
            List<c.b.a.l.v.n.a<?>> listC = c();
            int size = listC.size();
            for (int i = 0; i < size; i++) {
                c.b.a.l.v.n.a<?> aVar = listC.get(i);
                if (!this.f2481b.contains(aVar.f2616a)) {
                    this.f2481b.add(aVar.f2616a);
                }
                for (int i2 = 0; i2 < aVar.f2617b.size(); i2++) {
                    if (!this.f2481b.contains(aVar.f2617b.get(i2))) {
                        this.f2481b.add(aVar.f2617b.get(i2));
                    }
                }
            }
        }
        return this.f2481b;
    }

    public c.b.a.l.u.d0.a b() {
        return ((l.c) this.h).a();
    }

    public List<c.b.a.l.v.n.a<?>> c() {
        if (!this.l) {
            this.l = true;
            this.f2480a.clear();
            List listF = this.f2482c.f2259b.f(this.f2483d);
            int size = listF.size();
            for (int i = 0; i < size; i++) {
                c.b.a.l.v.n.a<?> aVarA = ((c.b.a.l.v.n) listF.get(i)).a(this.f2483d, this.f2484e, this.f, this.i);
                if (aVarA != null) {
                    this.f2480a.add(aVarA);
                }
            }
        }
        return this.f2480a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <Data> u<Data, ?, Transcode> d(Class<Data> cls) {
        u<Data, ?, Transcode> uVar;
        ArrayList arrayList;
        c.b.a.l.w.h.f.a<?, ?> next;
        c.b.a.l.w.h.e eVar;
        c.b.a.l.w.h.e eVar2;
        c.b.a.f fVar = this.f2482c.f2259b;
        Class<?> cls2 = this.g;
        Class<Transcode> cls3 = this.k;
        c.b.a.o.c cVar = fVar.i;
        c.b.a.r.i andSet = cVar.f2828b.getAndSet(null);
        if (andSet == null) {
            andSet = new c.b.a.r.i();
        }
        andSet.f2891a = cls;
        andSet.f2892b = cls2;
        andSet.f2893c = cls3;
        synchronized (cVar.f2827a) {
            uVar = (u) cVar.f2827a.getOrDefault(andSet, null);
        }
        cVar.f2828b.set(andSet);
        Objects.requireNonNull(fVar.i);
        if (c.b.a.o.c.f2826c.equals(uVar)) {
            return null;
        }
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls4 : (ArrayList) fVar.f2269c.b(cls, cls2)) {
            for (Class<?> cls5 : (ArrayList) fVar.f.a(cls4, cls3)) {
                c.b.a.o.e eVar3 = fVar.f2269c;
                synchronized (eVar3) {
                    arrayList = new ArrayList();
                    Iterator<String> it = eVar3.f2831a.iterator();
                    while (it.hasNext()) {
                        List<c.b.a.o.e.a<?, ?>> list = eVar3.f2832b.get(it.next());
                        if (list != null) {
                            for (c.b.a.o.e.a<?, ?> aVar : list) {
                                if (aVar.a(cls, cls4)) {
                                    arrayList.add(aVar.f2835c);
                                }
                            }
                        }
                    }
                }
                c.b.a.l.w.h.f fVar2 = fVar.f;
                synchronized (fVar2) {
                    if (cls5.isAssignableFrom(cls4)) {
                        eVar = c.b.a.l.w.h.g.f2799a;
                    } else {
                        Iterator<c.b.a.l.w.h.f.a<?, ?>> it2 = fVar2.f2795a.iterator();
                        do {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                            }
                            next = it2.next();
                        } while (!next.a(cls4, cls5));
                        eVar = next.f2798c;
                    }
                    eVar2 = eVar;
                }
                arrayList2.add(new j(cls, cls4, cls5, arrayList, eVar2, fVar.j));
            }
        }
        u<Data, ?, Transcode> uVar2 = arrayList2.isEmpty() ? null : new u<>(cls, cls2, cls3, arrayList2, fVar.j);
        c.b.a.o.c cVar2 = fVar.i;
        synchronized (cVar2.f2827a) {
            cVar2.f2827a.put(new c.b.a.r.i(cls, cls2, cls3), uVar2 != null ? uVar2 : c.b.a.o.c.f2826c);
        }
        return uVar2;
    }

    public <X> c.b.a.l.d<X> e(X x) {
        c.b.a.l.d<X> dVar;
        c.b.a.o.a aVar = this.f2482c.f2259b.f2268b;
        Class<?> cls = x.getClass();
        synchronized (aVar) {
            Iterator<c.b.a.o.a.C0072a<?>> it = aVar.f2822a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    dVar = null;
                    break;
                }
                c.b.a.o.a.C0072a<?> next = it.next();
                if (next.f2823a.isAssignableFrom(cls)) {
                    dVar = (c.b.a.l.d<X>) next.f2824b;
                    break;
                }
            }
        }
        if (dVar != null) {
            return dVar;
        }
        throw new c.b.a.f.e(x.getClass());
    }

    public <Z> c.b.a.l.s<Z> f(Class<Z> cls) {
        c.b.a.l.s<Z> sVar = (c.b.a.l.s) this.j.get(cls);
        if (sVar == null) {
            for (Map.Entry<Class<?>, c.b.a.l.s<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    sVar = (c.b.a.l.s) entry.getValue();
                    break;
                }
            }
        }
        if (sVar != null) {
            return sVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return (c.b.a.l.w.b) c.b.a.l.w.b.f2681b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean g(Class<?> cls) {
        return d(cls) != null;
    }
}
