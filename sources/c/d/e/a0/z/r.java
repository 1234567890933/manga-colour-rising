package c.d.e.a0.z;

import c.d.e.x;
import c.d.e.y;

/* JADX INFO: loaded from: classes.dex */
public class r implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f10586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f10587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f10588d;

    public r(Class cls, Class cls2, x xVar) {
        this.f10586b = cls;
        this.f10587c = cls2;
        this.f10588d = xVar;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        Class<? super T> cls = aVar.f10594a;
        if (cls == this.f10586b || cls == this.f10587c) {
            return this.f10588d;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Factory[type=");
        sbJ.append(this.f10586b.getName());
        sbJ.append("+");
        sbJ.append(this.f10587c.getName());
        sbJ.append(",adapter=");
        sbJ.append(this.f10588d);
        sbJ.append("]");
        return sbJ.toString();
    }
}
