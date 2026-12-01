package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p41 implements tp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tp1 f6605a = new p41();

    @Override // c.d.b.a.e.a.tp1
    public final Object a(Object obj) {
        final ArrayList arrayList = (ArrayList) obj;
        if (arrayList.isEmpty()) {
            return null;
        }
        return new n81(arrayList) { // from class: c.d.b.a.e.a.q41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList f6810a;

            {
                this.f6810a = arrayList;
            }

            @Override // c.d.b.a.e.a.n81
            public final void c(Object obj2) {
                ((Bundle) obj2).putStringArrayList("android_permissions", this.f6810a);
            }
        };
    }
}
