package c.b.a.q;

import c.b.a.l.m;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2870b;

    public d(Object obj) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f2870b = obj;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f2870b.toString().getBytes(m.f2340a));
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f2870b.equals(((d) obj).f2870b);
        }
        return false;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return this.f2870b.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("ObjectKey{object=");
        sbJ.append(this.f2870b);
        sbJ.append('}');
        return sbJ.toString();
    }
}
