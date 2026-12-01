package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ka1 implements o81<la1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f5582a;

    public ka1(qg qgVar, ScheduledExecutorService scheduledExecutorService, Context context) {
        this.f5582a = scheduledExecutorService;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<la1> zza() {
        return hu0.t(hu0.r(hu0.a(new Bundle()), ((Long) ct2.j.f.a(w2.Z1)).longValue(), TimeUnit.MILLISECONDS, this.f5582a), ja1.f5350a, zm.f8791a);
    }
}
