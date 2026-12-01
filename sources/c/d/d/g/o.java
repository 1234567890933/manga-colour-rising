package c.d.d.g;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f10386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10388c;

    public o(Class<?> cls, int i, int i2) {
        Objects.requireNonNull(cls, "Null dependency anInterface.");
        this.f10386a = cls;
        this.f10387b = i;
        this.f10388c = i2;
    }

    public boolean a() {
        return this.f10387b == 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f10386a == oVar.f10386a && this.f10387b == oVar.f10387b && this.f10388c == oVar.f10388c;
    }

    public int hashCode() {
        return ((((this.f10386a.hashCode() ^ 1000003) * 1000003) ^ this.f10387b) * 1000003) ^ this.f10388c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f10386a);
        sb.append(", type=");
        int i = this.f10387b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", direct=");
        sb.append(this.f10388c == 0);
        sb.append("}");
        return sb.toString();
    }
}
