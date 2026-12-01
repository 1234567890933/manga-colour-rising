package c.b.a.l.u;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class o implements c.b.a.l.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f2547e;
    public final Class<?> f;
    public final c.b.a.l.m g;
    public final Map<Class<?>, c.b.a.l.s<?>> h;
    public final c.b.a.l.o i;
    public int j;

    public o(Object obj, c.b.a.l.m mVar, int i, int i2, Map<Class<?>, c.b.a.l.s<?>> map, Class<?> cls, Class<?> cls2, c.b.a.l.o oVar) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f2544b = obj;
        Objects.requireNonNull(mVar, "Signature must not be null");
        this.g = mVar;
        this.f2545c = i;
        this.f2546d = i2;
        Objects.requireNonNull(map, "Argument must not be null");
        this.h = map;
        Objects.requireNonNull(cls, "Resource class must not be null");
        this.f2547e = cls;
        Objects.requireNonNull(cls2, "Transcode class must not be null");
        this.f = cls2;
        Objects.requireNonNull(oVar, "Argument must not be null");
        this.i = oVar;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2544b.equals(oVar.f2544b) && this.g.equals(oVar.g) && this.f2546d == oVar.f2546d && this.f2545c == oVar.f2545c && this.h.equals(oVar.h) && this.f2547e.equals(oVar.f2547e) && this.f.equals(oVar.f) && this.i.equals(oVar.i);
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f2544b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = this.g.hashCode() + (iHashCode * 31);
            this.j = iHashCode2;
            int i = (iHashCode2 * 31) + this.f2545c;
            this.j = i;
            int i2 = (i * 31) + this.f2546d;
            this.j = i2;
            int iHashCode3 = this.h.hashCode() + (i2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.f2547e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.i.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("EngineKey{model=");
        sbJ.append(this.f2544b);
        sbJ.append(", width=");
        sbJ.append(this.f2545c);
        sbJ.append(", height=");
        sbJ.append(this.f2546d);
        sbJ.append(", resourceClass=");
        sbJ.append(this.f2547e);
        sbJ.append(", transcodeClass=");
        sbJ.append(this.f);
        sbJ.append(", signature=");
        sbJ.append(this.g);
        sbJ.append(", hashCode=");
        sbJ.append(this.j);
        sbJ.append(", transformations=");
        sbJ.append(this.h);
        sbJ.append(", options=");
        sbJ.append(this.i);
        sbJ.append('}');
        return sbJ.toString();
    }
}
