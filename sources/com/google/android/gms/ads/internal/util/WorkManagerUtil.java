package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import b.a0.c;
import b.a0.d;
import b.a0.f;
import b.a0.n;
import b.a0.o;
import b.a0.y.l;
import b.a0.y.s.p;
import c.d.b.a.a.v.b.f0;
import c.d.b.a.c.a;
import c.d.b.a.c.b;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WorkManagerUtil extends f0 {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    @Override // c.d.b.a.a.v.b.g0
    public final boolean zze(@RecentlyNonNull a aVar, @RecentlyNonNull String str, @RecentlyNonNull String str2) throws Throwable {
        Context context = (Context) b.J1(aVar);
        try {
            l.c(context.getApplicationContext(), new c(new c.a()));
        } catch (IllegalStateException unused) {
        }
        d.a aVar2 = new d.a();
        aVar2.f399a = n.CONNECTED;
        d dVar = new d(aVar2);
        HashMap map = new HashMap();
        map.put("uri", str);
        map.put("gws_query_id", str2);
        f fVar = new f(map);
        f.c(fVar);
        o.a aVar3 = new o.a(OfflineNotificationPoster.class);
        p pVar = aVar3.f436b;
        pVar.j = dVar;
        pVar.f592e = fVar;
        aVar3.f437c.add("offline_notification_work");
        try {
            l.b(context).a(aVar3.a());
            return true;
        } catch (IllegalStateException e2) {
            b.v.c.w1("Failed to instantiate WorkManager.", e2);
            return false;
        }
    }

    @Override // c.d.b.a.a.v.b.g0
    public final void zzf(@RecentlyNonNull a aVar) {
        Context context = (Context) b.J1(aVar);
        try {
            l.c(context.getApplicationContext(), new c(new c.a()));
        } catch (IllegalStateException unused) {
        }
        try {
            l lVarB = l.b(context);
            Objects.requireNonNull(lVarB);
            ((b.a0.y.t.t.b) lVarB.f468d).f690a.execute(new b.a0.y.t.b(lVarB, "offline_ping_sender_work"));
            d.a aVar2 = new d.a();
            aVar2.f399a = n.CONNECTED;
            d dVar = new d(aVar2);
            o.a aVar3 = new o.a(OfflinePingSender.class);
            aVar3.f436b.j = dVar;
            aVar3.f437c.add("offline_ping_sender_work");
            lVarB.a(aVar3.a());
        } catch (IllegalStateException e2) {
            b.v.c.w1("Failed to instantiate WorkManager.", e2);
        }
    }
}
