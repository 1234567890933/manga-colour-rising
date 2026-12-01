package c.d.e.a0.z;

import c.d.e.v;
import c.d.e.x;
import c.d.e.y;

/* JADX INFO: loaded from: classes.dex */
public class s implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f10589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f10590c;

    /* JADX INFO: Add missing generic type declarations: [T1] */
    public class a<T1> extends x<T1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f10591a;

        public a(Class cls) {
            this.f10591a = cls;
        }

        @Override // c.d.e.x
        public T1 a(c.d.e.c0.a aVar) {
            T1 t1 = (T1) s.this.f10590c.a(aVar);
            if (t1 == null || this.f10591a.isInstance(t1)) {
                return t1;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Expected a ");
            sbJ.append(this.f10591a.getName());
            sbJ.append(" but was ");
            sbJ.append(t1.getClass().getName());
            throw new v(sbJ.toString());
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, T1 t1) {
            s.this.f10590c.b(cVar, t1);
        }
    }

    public s(Class cls, x xVar) {
        this.f10589b = cls;
        this.f10590c = xVar;
    }

    @Override // c.d.e.y
    public <T2> x<T2> a(c.d.e.i iVar, c.d.e.b0.a<T2> aVar) {
        Class<? super T2> cls = aVar.f10594a;
        if (this.f10589b.isAssignableFrom(cls)) {
            return new a(cls);
        }
        return null;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Factory[typeHierarchy=");
        sbJ.append(this.f10589b.getName());
        sbJ.append(",adapter=");
        sbJ.append(this.f10590c);
        sbJ.append("]");
        return sbJ.toString();
    }
}
