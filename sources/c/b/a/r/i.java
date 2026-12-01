package c.b.a.r;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f2892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class<?> f2893c;

    public i() {
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f2891a = cls;
        this.f2892b = cls2;
        this.f2893c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f2891a.equals(iVar.f2891a) && this.f2892b.equals(iVar.f2892b) && j.b(this.f2893c, iVar.f2893c);
    }

    public int hashCode() {
        int iHashCode = (this.f2892b.hashCode() + (this.f2891a.hashCode() * 31)) * 31;
        Class<?> cls = this.f2893c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("MultiClassKey{first=");
        sbJ.append(this.f2891a);
        sbJ.append(", second=");
        sbJ.append(this.f2892b);
        sbJ.append('}');
        return sbJ.toString();
    }
}
