package b.a0.y;

import b.a0.p;
import b.a0.s;
import b.a0.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g extends s {
    public static final String j = b.a0.m.e("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a0.g f452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<? extends v> f453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f454e;
    public final List<String> f;
    public final List<g> g;
    public boolean h;
    public p i;

    public g(l lVar, List<? extends v> list) {
        b.a0.g gVar = b.a0.g.KEEP;
        this.f450a = lVar;
        this.f451b = null;
        this.f452c = gVar;
        this.f453d = list;
        this.g = null;
        this.f454e = new ArrayList(list.size());
        this.f = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String strA = list.get(i).a();
            this.f454e.add(strA);
            this.f.add(strA);
        }
    }

    public static boolean a(g gVar, Set<String> set) {
        set.addAll(gVar.f454e);
        Set<String> setB = b(gVar);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (((HashSet) setB).contains(it.next())) {
                return true;
            }
        }
        List<g> list = gVar.g;
        if (list != null && !list.isEmpty()) {
            Iterator<g> it2 = list.iterator();
            while (it2.hasNext()) {
                if (a(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.f454e);
        return false;
    }

    public static Set<String> b(g gVar) {
        HashSet hashSet = new HashSet();
        List<g> list = gVar.g;
        if (list != null && !list.isEmpty()) {
            Iterator<g> it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().f454e);
            }
        }
        return hashSet;
    }
}
