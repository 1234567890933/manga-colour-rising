package c.d.b.a.e.a;

import android.location.Location;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class yd implements c.d.b.a.a.x.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f8533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f8535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Location f8537e;
    public final int f;
    public final b5 g;
    public final boolean i;
    public final List<String> h = new ArrayList();
    public final Map<String, Boolean> j = new HashMap();

    public yd(Date date, int i, Set set, Location location, boolean z, int i2, b5 b5Var, List list, boolean z2, String str) {
        Map<String, Boolean> map;
        String str2;
        Boolean bool;
        this.f8533a = date;
        this.f8534b = i;
        this.f8535c = set;
        this.f8537e = location;
        this.f8536d = z;
        this.f = i2;
        this.g = b5Var;
        this.i = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (str3.startsWith("custom:")) {
                    String[] strArrSplit = str3.split(":", 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            map = this.j;
                            str2 = strArrSplit[1];
                            bool = Boolean.TRUE;
                        } else if ("false".equals(strArrSplit[2])) {
                            map = this.j;
                            str2 = strArrSplit[1];
                            bool = Boolean.FALSE;
                        }
                        map.put(str2, bool);
                    }
                } else {
                    this.h.add(str3);
                }
            }
        }
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final boolean a() {
        return this.i;
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final Date b() {
        return this.f8533a;
    }

    @Override // c.d.b.a.a.x.e
    public final boolean c() {
        return this.f8536d;
    }

    @Override // c.d.b.a.a.x.e
    public final Set<String> d() {
        return this.f8535c;
    }

    @Override // c.d.b.a.a.x.e
    public final int e() {
        return this.f;
    }

    @Override // c.d.b.a.a.x.e
    public final Location f() {
        return this.f8537e;
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final int g() {
        return this.f8534b;
    }
}
