package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c41 implements o81<n81<Bundle>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<String> f3842a;

    public c41(Set<String> set) {
        this.f3842a = set;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<Bundle>> zza() {
        final ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f3842a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return hu0.a(new n81(arrayList) { // from class: c.d.b.a.e.a.b41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList f3630a;

            {
                this.f3630a = arrayList;
            }

            @Override // c.d.b.a.e.a.n81
            public final void c(Object obj) {
                ((Bundle) obj).putStringArrayList("ad_types", this.f3630a);
            }
        });
    }
}
