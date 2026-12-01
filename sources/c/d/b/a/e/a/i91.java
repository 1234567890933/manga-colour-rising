package c.d.b.a.e.a;

import android.content.pm.PackageInfo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class i91 implements o81<j91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f5144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5145b;

    public i91(tl tlVar, Executor executor, String str, PackageInfo packageInfo) {
        this.f5144a = executor;
        this.f5145b = str;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<j91> zza() {
        return hu0.q(hu0.t(hu0.a(this.f5145b), g91.f4728a, this.f5144a), Throwable.class, new is1(this) { // from class: c.d.b.a.e.a.h91

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i91 f4943a;

            {
                this.f4943a = this;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return hu0.a(new j91(this.f4943a.f5145b));
            }
        }, this.f5144a);
    }
}
