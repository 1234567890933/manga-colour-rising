package c.d.d.m;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10478b;

    public c(Set<e> set, d dVar) {
        this.f10477a = b(set);
        this.f10478b = dVar;
    }

    public static String b(Set<e> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<e> it = set.iterator();
        while (it.hasNext()) {
            e next = it.next();
            sb.append(next.a());
            sb.append('/');
            sb.append(next.b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // c.d.d.m.f
    public String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        d dVar = this.f10478b;
        synchronized (dVar.f10480a) {
            setUnmodifiableSet = Collections.unmodifiableSet(dVar.f10480a);
        }
        if (setUnmodifiableSet.isEmpty()) {
            return this.f10477a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10477a);
        sb.append(' ');
        d dVar2 = this.f10478b;
        synchronized (dVar2.f10480a) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(dVar2.f10480a);
        }
        sb.append(b(setUnmodifiableSet2));
        return sb.toString();
    }
}
