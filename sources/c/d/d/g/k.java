package c.d.d.g;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10376e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<d<?>, t<?>> f10377a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, t<?>> f10378b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, t<Set<?>>> f10379c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f10380d;

    public k(Executor executor, Iterable<g> iterable, d<?>... dVarArr) {
        Set<m> set;
        s sVar = new s(executor);
        this.f10380d = sVar;
        ArrayList<d> arrayList = new ArrayList();
        arrayList.add(d.c(sVar, s.class, c.d.d.h.d.class, c.d.d.h.c.class));
        Iterator<g> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getComponents());
        }
        for (d<?> dVar : dVarArr) {
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        HashMap map = new HashMap(arrayList.size());
        for (d dVar2 : arrayList) {
            m mVar = new m(dVar2);
            Iterator it2 = dVar2.f10362a.iterator();
            while (it2.hasNext()) {
                Class cls = (Class) it2.next();
                n nVar = new n(cls, !dVar2.b(), null);
                if (!map.containsKey(nVar)) {
                    map.put(nVar, new HashSet());
                }
                Set set2 = (Set) map.get(nVar);
                if (!set2.isEmpty() && !nVar.f10385b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set2.add(mVar);
            }
        }
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            for (m mVar2 : (Set) it3.next()) {
                for (o oVar : mVar2.f10381a.f10363b) {
                    if ((oVar.f10388c == 0) && (set = (Set) map.get(new n(oVar.f10386a, oVar.a(), null))) != null) {
                        for (m mVar3 : set) {
                            mVar2.f10382b.add(mVar3);
                            mVar3.f10383c.add(mVar2);
                        }
                    }
                }
            }
        }
        HashSet<m> hashSet = new HashSet();
        Iterator it4 = map.values().iterator();
        while (it4.hasNext()) {
            hashSet.addAll((Set) it4.next());
        }
        HashSet hashSet2 = new HashSet();
        for (m mVar4 : hashSet) {
            if (mVar4.a()) {
                hashSet2.add(mVar4);
            }
        }
        int i = 0;
        while (!hashSet2.isEmpty()) {
            m mVar5 = (m) hashSet2.iterator().next();
            hashSet2.remove(mVar5);
            i++;
            for (m mVar6 : mVar5.f10382b) {
                mVar6.f10383c.remove(mVar5);
                if (mVar6.a()) {
                    hashSet2.add(mVar6);
                }
            }
        }
        if (i != arrayList.size()) {
            ArrayList arrayList2 = new ArrayList();
            for (m mVar7 : hashSet) {
                if (!mVar7.a() && !mVar7.f10382b.isEmpty()) {
                    arrayList2.add(mVar7.f10381a);
                }
            }
            throw new p(arrayList2);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            final d<?> dVar3 = (d) it5.next();
            this.f10377a.put(dVar3, new t<>(new c.d.d.j.a(this, dVar3) { // from class: c.d.d.g.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final k f10372a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final d f10373b;

                {
                    this.f10372a = this;
                    this.f10373b = dVar3;
                }

                @Override // c.d.d.j.a
                public Object get() {
                    k kVar = this.f10372a;
                    d dVar4 = this.f10373b;
                    int i2 = k.f10376e;
                    return dVar4.f10366e.a(new v(dVar4, kVar));
                }
            }));
        }
        for (Map.Entry<d<?>, t<?>> entry : this.f10377a.entrySet()) {
            d<?> key = entry.getKey();
            if (key.b()) {
                t<?> value = entry.getValue();
                Iterator<Class<? super Object>> it6 = key.f10362a.iterator();
                while (it6.hasNext()) {
                    this.f10378b.put(it6.next(), value);
                }
            }
        }
        for (d<?> dVar4 : this.f10377a.keySet()) {
            for (o oVar2 : dVar4.f10363b) {
                if ((oVar2.f10387b == 1) && !this.f10378b.containsKey(oVar2.f10386a)) {
                    throw new u(String.format("Unsatisfied dependency for component %s: %s", dVar4, oVar2.f10386a));
                }
            }
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<d<?>, t<?>> entry2 : this.f10377a.entrySet()) {
            d<?> key2 = entry2.getKey();
            if (!key2.b()) {
                t<?> value2 = entry2.getValue();
                for (Class<? super Object> cls2 : key2.f10362a) {
                    if (!map2.containsKey(cls2)) {
                        map2.put(cls2, new HashSet());
                    }
                    ((Set) map2.get(cls2)).add(value2);
                }
            }
        }
        for (Map.Entry entry3 : map2.entrySet()) {
            final Set set3 = (Set) entry3.getValue();
            this.f10379c.put((Class) entry3.getKey(), new t<>(new c.d.d.j.a(set3) { // from class: c.d.d.g.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Set f10374a;

                {
                    this.f10374a = set3;
                }

                @Override // c.d.d.j.a
                public Object get() {
                    Set set4 = this.f10374a;
                    int i2 = k.f10376e;
                    HashSet hashSet3 = new HashSet();
                    Iterator it7 = set4.iterator();
                    while (it7.hasNext()) {
                        hashSet3.add(((t) it7.next()).get());
                    }
                    return Collections.unmodifiableSet(hashSet3);
                }
            }));
        }
    }

    @Override // c.d.d.g.e
    public <T> c.d.d.j.a<T> c(Class<T> cls) {
        Objects.requireNonNull(cls, "Null interface requested.");
        return this.f10378b.get(cls);
    }

    @Override // c.d.d.g.e
    public <T> c.d.d.j.a<Set<T>> d(Class<T> cls) {
        t<Set<?>> tVar = this.f10379c.get(cls);
        return tVar != null ? tVar : new c.d.d.j.a() { // from class: c.d.d.g.j
            @Override // c.d.d.j.a
            public Object get() {
                return Collections.emptySet();
            }
        };
    }
}
