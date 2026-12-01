package b.f;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes.dex */
public class b<E> extends g<E, E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f1146d;

    public b(c cVar) {
        this.f1146d = cVar;
    }

    @Override // b.f.g
    public void a() {
        this.f1146d.clear();
    }

    @Override // b.f.g
    public Object b(int i, int i2) {
        return this.f1146d.f1148c[i];
    }

    @Override // b.f.g
    public Map<E, E> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // b.f.g
    public int d() {
        return this.f1146d.f1149d;
    }

    @Override // b.f.g
    public int e(Object obj) {
        return this.f1146d.indexOf(obj);
    }

    @Override // b.f.g
    public int f(Object obj) {
        return this.f1146d.indexOf(obj);
    }

    @Override // b.f.g
    public void g(E e2, E e3) {
        this.f1146d.add(e2);
    }

    @Override // b.f.g
    public void h(int i) {
        this.f1146d.m(i);
    }

    @Override // b.f.g
    public E i(int i, E e2) {
        throw new UnsupportedOperationException("not a map");
    }
}
