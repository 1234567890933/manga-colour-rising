package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jq implements Iterable<iq> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<iq> f5463b = new ArrayList();

    public static final iq d(so soVar) {
        for (iq iqVar : c.d.b.a.a.v.u.B.z) {
            if (iqVar.f5248b == soVar) {
                return iqVar;
            }
        }
        return null;
    }

    public static final boolean g(so soVar) {
        iq iqVarD = d(soVar);
        if (iqVarD == null) {
            return false;
        }
        iqVarD.f5249c.o();
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<iq> iterator() {
        return this.f5463b.iterator();
    }
}
