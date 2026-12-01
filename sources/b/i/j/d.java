package b.i.j;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1551a;

    public d(Object obj) {
        this.f1551a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1551a, ((d) obj).f1551a);
    }

    public int hashCode() {
        Object obj = this.f1551a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("DisplayCutoutCompat{");
        sbJ.append(this.f1551a);
        sbJ.append("}");
        return sbJ.toString();
    }
}
