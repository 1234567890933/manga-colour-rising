package c.d.e.a0.z;

import c.d.e.x;
import c.d.e.y;

/* JADX INFO: loaded from: classes.dex */
public class p implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f10581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f10582c;

    public p(Class cls, x xVar) {
        this.f10581b = cls;
        this.f10582c = xVar;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        if (aVar.f10594a == this.f10581b) {
            return this.f10582c;
        }
        return null;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Factory[type=");
        sbJ.append(this.f10581b.getName());
        sbJ.append(",adapter=");
        sbJ.append(this.f10582c);
        sbJ.append("]");
        return sbJ.toString();
    }
}
