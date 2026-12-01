package c.b.a.l.u;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class y implements c.b.a.l.m {
    public static final c.b.a.r.g<Class<?>, byte[]> j = new c.b.a.r.g<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.m f2572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.b.a.l.m f2573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2574e;
    public final int f;
    public final Class<?> g;
    public final c.b.a.l.o h;
    public final c.b.a.l.s<?> i;

    public y(c.b.a.l.u.c0.b bVar, c.b.a.l.m mVar, c.b.a.l.m mVar2, int i, int i2, c.b.a.l.s<?> sVar, Class<?> cls, c.b.a.l.o oVar) {
        this.f2571b = bVar;
        this.f2572c = mVar;
        this.f2573d = mVar2;
        this.f2574e = i;
        this.f = i2;
        this.i = sVar;
        this.g = cls;
        this.h = oVar;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f2571b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f2574e).putInt(this.f).array();
        this.f2573d.b(messageDigest);
        this.f2572c.b(messageDigest);
        messageDigest.update(bArr);
        c.b.a.l.s<?> sVar = this.i;
        if (sVar != null) {
            sVar.b(messageDigest);
        }
        this.h.b(messageDigest);
        c.b.a.r.g<Class<?>, byte[]> gVar = j;
        byte[] bArrA = gVar.a(this.g);
        if (bArrA == null) {
            bArrA = this.g.getName().getBytes(c.b.a.l.m.f2340a);
            gVar.d(this.g, bArrA);
        }
        messageDigest.update(bArrA);
        this.f2571b.d(bArr);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f == yVar.f && this.f2574e == yVar.f2574e && c.b.a.r.j.b(this.i, yVar.i) && this.g.equals(yVar.g) && this.f2572c.equals(yVar.f2572c) && this.f2573d.equals(yVar.f2573d) && this.h.equals(yVar.h);
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        int iHashCode = ((((this.f2573d.hashCode() + (this.f2572c.hashCode() * 31)) * 31) + this.f2574e) * 31) + this.f;
        c.b.a.l.s<?> sVar = this.i;
        if (sVar != null) {
            iHashCode = (iHashCode * 31) + sVar.hashCode();
        }
        return this.h.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("ResourceCacheKey{sourceKey=");
        sbJ.append(this.f2572c);
        sbJ.append(", signature=");
        sbJ.append(this.f2573d);
        sbJ.append(", width=");
        sbJ.append(this.f2574e);
        sbJ.append(", height=");
        sbJ.append(this.f);
        sbJ.append(", decodedResourceClass=");
        sbJ.append(this.g);
        sbJ.append(", transformation='");
        sbJ.append(this.i);
        sbJ.append('\'');
        sbJ.append(", options=");
        sbJ.append(this.h);
        sbJ.append('}');
        return sbJ.toString();
    }
}
