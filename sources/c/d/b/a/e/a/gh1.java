package c.d.b.a.e.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class gh1 implements u40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final HashSet<vl> f4780b = new HashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final em f4782d;

    public gh1(Context context, em emVar) {
        this.f4781c = context;
        this.f4782d = emVar;
    }

    @Override // c.d.b.a.e.a.u40
    public final synchronized void Q(xr2 xr2Var) {
        if (xr2Var.f8422b != 3) {
            em emVar = this.f4782d;
            HashSet<vl> hashSet = this.f4780b;
            synchronized (emVar.f4358a) {
                emVar.f4362e.addAll(hashSet);
            }
        }
    }

    public final Bundle a() {
        String str;
        Bundle bundle;
        em emVar = this.f4782d;
        Context context = this.f4781c;
        Objects.requireNonNull(emVar);
        HashSet hashSet = new HashSet();
        synchronized (emVar.f4358a) {
            hashSet.addAll(emVar.f4362e);
            emVar.f4362e.clear();
        }
        Bundle bundle2 = new Bundle();
        bm bmVar = emVar.f4361d;
        cm cmVar = emVar.f4360c;
        synchronized (cmVar) {
            str = cmVar.f3935b;
        }
        synchronized (bmVar.f) {
            bundle = new Bundle();
            bundle.putString("session_id", bmVar.h.C() ? "" : bmVar.g);
            bundle.putLong("basets", bmVar.f3747b);
            bundle.putLong("currts", bmVar.f3746a);
            bundle.putString("seq_num", str);
            bundle.putInt("preqs", bmVar.f3748c);
            bundle.putInt("preqs_in_session", bmVar.f3749d);
            bundle.putLong("time_in_session", bmVar.f3750e);
            bundle.putInt("pclick", bmVar.i);
            bundle.putInt("pimp", bmVar.j);
            Context contextA = li.a(context);
            int identifier = contextA.getResources().getIdentifier("Theme.Translucent", "style", "android");
            boolean z = false;
            if (identifier != 0) {
                try {
                    if (identifier == contextA.getPackageManager().getActivityInfo(new ComponentName(contextA.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                        z = true;
                    } else {
                        b.v.c.s1("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    b.v.c.t1("Fail to fetch AdActivity theme");
                    b.v.c.s1("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                }
                bundle.putBoolean("support_transparent_background", z);
            }
            b.v.c.s1("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            bundle.putBoolean("support_transparent_background", z);
        }
        bundle2.putBundle("app", bundle);
        Bundle bundle3 = new Bundle();
        Iterator<dm> it = emVar.f.iterator();
        if (it.hasNext()) {
            it.next();
            throw null;
        }
        bundle2.putBundle("slots", bundle3);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((vl) it2.next()).a());
        }
        bundle2.putParcelableArrayList("ads", arrayList);
        synchronized (this) {
            this.f4780b.clear();
            this.f4780b.addAll(hashSet);
        }
        return bundle2;
    }
}
