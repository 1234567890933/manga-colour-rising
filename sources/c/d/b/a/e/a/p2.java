package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection<o2<?>> f6593a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Collection<o2<String>> f6594b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection<o2<String>> f6595c = new ArrayList();

    public final List<String> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<o2<String>> it = this.f6594b.iterator();
        while (it.hasNext()) {
            String str = (String) ct2.j.f.a(it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        b.v.c.Z0(arrayList2, v3.c("gad:dynamite_module:experiment_id", ""));
        b.v.c.Z0(arrayList2, f4.f4475a);
        b.v.c.Z0(arrayList2, f4.f4476b);
        b.v.c.Z0(arrayList2, f4.f4477c);
        b.v.c.Z0(arrayList2, f4.f4478d);
        b.v.c.Z0(arrayList2, f4.f4479e);
        b.v.c.Z0(arrayList2, f4.k);
        b.v.c.Z0(arrayList2, f4.f);
        b.v.c.Z0(arrayList2, f4.g);
        b.v.c.Z0(arrayList2, f4.h);
        b.v.c.Z0(arrayList2, f4.i);
        b.v.c.Z0(arrayList2, f4.j);
        arrayList.addAll(arrayList2);
        return arrayList;
    }
}
