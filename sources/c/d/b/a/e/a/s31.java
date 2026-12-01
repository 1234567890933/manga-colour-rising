package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s31 implements is1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final is1 f7210a = new s31();

    @Override // c.d.b.a.e.a.is1
    public final ct1 a(Object obj) {
        final String str = (String) obj;
        return hu0.a(new n81(str) { // from class: c.d.b.a.e.a.t31

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f7407a;

            {
                this.f7407a = str;
            }

            @Override // c.d.b.a.e.a.n81
            public final void c(Object obj2) {
                ((Bundle) obj2).putString("ms", this.f7407a);
            }
        });
    }
}
