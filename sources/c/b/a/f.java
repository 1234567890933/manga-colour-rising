package c.b.a;

import c.b.a.l.q;
import c.b.a.l.r;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.p;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.o.a f2268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.o.e f2269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b.a.o.f f2270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.b.a.l.t.f f2271e;
    public final c.b.a.l.w.h.f f;
    public final c.b.a.o.b g;
    public final c.b.a.o.d h = new c.b.a.o.d();
    public final c.b.a.o.c i = new c.b.a.o.c();
    public final b.i.i.c<List<Throwable>> j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Object obj) {
            StringBuilder sbJ = c.a.a.a.a.j("Failed to find any ModelLoaders registered for model class: ");
            sbJ.append(obj.getClass());
            super(sbJ.toString());
        }

        public <M> c(M m, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public f() {
        c.b.a.r.k.a.c cVar = new c.b.a.r.k.a.c(new b.i.i.e(20), new c.b.a.r.k.b(), new c.b.a.r.k.c());
        this.j = cVar;
        this.f2267a = new p(cVar);
        this.f2268b = new c.b.a.o.a();
        c.b.a.o.e eVar = new c.b.a.o.e();
        this.f2269c = eVar;
        this.f2270d = new c.b.a.o.f();
        this.f2271e = new c.b.a.l.t.f();
        this.f = new c.b.a.l.w.h.f();
        this.g = new c.b.a.o.b();
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.addAll(listAsList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (eVar) {
            ArrayList<String> arrayList2 = new ArrayList(eVar.f2831a);
            eVar.f2831a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f2831a.add((String) it.next());
            }
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    eVar.f2831a.add(str);
                }
            }
        }
    }

    public <Data> f a(Class<Data> cls, c.b.a.l.d<Data> dVar) {
        c.b.a.o.a aVar = this.f2268b;
        synchronized (aVar) {
            aVar.f2822a.add(new c.b.a.o.a.C0072a<>(cls, dVar));
        }
        return this;
    }

    public <TResource> f b(Class<TResource> cls, r<TResource> rVar) {
        c.b.a.o.f fVar = this.f2270d;
        synchronized (fVar) {
            fVar.f2836a.add(new c.b.a.o.f.a<>(cls, rVar));
        }
        return this;
    }

    public <Model, Data> f c(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        p pVar = this.f2267a;
        synchronized (pVar) {
            c.b.a.l.v.r rVar = pVar.f2619a;
            synchronized (rVar) {
                c.b.a.l.v.r.b<?, ?> bVar = new c.b.a.l.v.r.b<>(cls, cls2, oVar);
                List<c.b.a.l.v.r.b<?, ?>> list = rVar.f2630a;
                list.add(list.size(), bVar);
            }
            pVar.f2620b.f2621a.clear();
        }
        return this;
    }

    public <Data, TResource> f d(String str, Class<Data> cls, Class<TResource> cls2, q<Data, TResource> qVar) {
        c.b.a.o.e eVar = this.f2269c;
        synchronized (eVar) {
            eVar.a(str).add(new c.b.a.o.e.a<>(cls, cls2, qVar));
        }
        return this;
    }

    public List<ImageHeaderParser> e() {
        List<ImageHeaderParser> list;
        c.b.a.o.b bVar = this.g;
        synchronized (bVar) {
            list = bVar.f2825a;
        }
        if (list.isEmpty()) {
            throw new b();
        }
        return list;
    }

    public <Model> List<n<Model, ?>> f(Model model) {
        List<n<?, ?>> listUnmodifiableList;
        p pVar = this.f2267a;
        Objects.requireNonNull(pVar);
        Class<?> cls = model.getClass();
        synchronized (pVar) {
            p.a.C0066a<?> c0066a = pVar.f2620b.f2621a.get(cls);
            listUnmodifiableList = c0066a == null ? null : c0066a.f2622a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(pVar.f2619a.c(cls));
                if (pVar.f2620b.f2621a.put(cls, new p.a.C0066a<>(listUnmodifiableList)) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new c(model);
        }
        int size = listUnmodifiableList.size();
        List<n<Model, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            n<?, ?> nVar = listUnmodifiableList.get(i);
            if (nVar.b(model)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(nVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new c(model, (List<n<Model, ?>>) listUnmodifiableList);
        }
        return listEmptyList;
    }

    public f g(c.b.a.l.t.e.a<?> aVar) {
        c.b.a.l.t.f fVar = this.f2271e;
        synchronized (fVar) {
            fVar.f2358a.put(aVar.a(), aVar);
        }
        return this;
    }

    public <TResource, Transcode> f h(Class<TResource> cls, Class<Transcode> cls2, c.b.a.l.w.h.e<TResource, Transcode> eVar) {
        c.b.a.l.w.h.f fVar = this.f;
        synchronized (fVar) {
            fVar.f2795a.add(new c.b.a.l.w.h.f.a<>(cls, cls2, eVar));
        }
        return this;
    }
}
