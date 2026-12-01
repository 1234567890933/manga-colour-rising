package c.b.a.q;

import c.b.a.l.m;
import c.b.a.r.j;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f2865d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2867c;

    public a(int i, m mVar) {
        this.f2866b = i;
        this.f2867c = mVar;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        this.f2867c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f2866b).array());
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2866b == aVar.f2866b && this.f2867c.equals(aVar.f2867c);
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return j.f(this.f2867c, this.f2866b);
    }
}
