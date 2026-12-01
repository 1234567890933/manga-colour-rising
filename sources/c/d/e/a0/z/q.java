package c.d.e.a0.z;

import c.d.e.x;
import c.d.e.y;

/* JADX INFO: loaded from: classes.dex */
public class q implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f10583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f10584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f10585d;

    public q(Class cls, Class cls2, x xVar) {
        this.f10583b = cls;
        this.f10584c = cls2;
        this.f10585d = xVar;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        Class<? super T> cls = aVar.f10594a;
        if (cls == this.f10583b || cls == this.f10584c) {
            return this.f10585d;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Factory[type=");
        sbJ.append(this.f10584c.getName());
        sbJ.append("+");
        sbJ.append(this.f10583b.getName());
        sbJ.append(",adapter=");
        sbJ.append(this.f10585d);
        sbJ.append("]");
        return sbJ.toString();
    }
}
