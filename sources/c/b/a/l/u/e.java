package c.b.a.l.u;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c.b.a.l.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.m f2466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.m f2467c;

    public e(c.b.a.l.m mVar, c.b.a.l.m mVar2) {
        this.f2466b = mVar;
        this.f2467c = mVar2;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        this.f2466b.b(messageDigest);
        this.f2467c.b(messageDigest);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2466b.equals(eVar.f2466b) && this.f2467c.equals(eVar.f2467c);
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return this.f2467c.hashCode() + (this.f2466b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("DataCacheKey{sourceKey=");
        sbJ.append(this.f2466b);
        sbJ.append(", signature=");
        sbJ.append(this.f2467c);
        sbJ.append('}');
        return sbJ.toString();
    }
}
