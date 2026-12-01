package b.i.i;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f1495b;

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f1494a, this.f1494a) && Objects.equals(bVar.f1495b, this.f1495b);
    }

    public int hashCode() {
        F f = this.f1494a;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.f1495b;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Pair{");
        sbJ.append(this.f1494a);
        sbJ.append(" ");
        sbJ.append(this.f1495b);
        sbJ.append("}");
        return sbJ.toString();
    }
}
