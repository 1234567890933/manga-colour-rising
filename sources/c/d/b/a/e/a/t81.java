package c.d.b.a.e.a;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class t81 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7429e;
    public final boolean f;
    public final String g;
    public final ArrayList<String> h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final String m;
    public final long n;

    public t81(boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, String str2, ArrayList<String> arrayList, @Nullable String str3, @Nullable String str4, String str5, boolean z6, String str6, long j) {
        this.f7425a = z;
        this.f7426b = z2;
        this.f7427c = str;
        this.f7428d = z3;
        this.f7429e = z4;
        this.f = z5;
        this.g = str2;
        this.h = arrayList;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = z6;
        this.m = str6;
        this.n = j;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        bundle2.putBoolean("cog", this.f7425a);
        bundle2.putBoolean("coh", this.f7426b);
        bundle2.putString("gl", this.f7427c);
        bundle2.putBoolean("simulator", this.f7428d);
        bundle2.putBoolean("is_latchsky", this.f7429e);
        bundle2.putBoolean("is_sidewinder", this.f);
        bundle2.putString("hl", this.g);
        if (!this.h.isEmpty()) {
            bundle2.putStringArrayList("hl_list", this.h);
        }
        bundle2.putString("mv", this.i);
        bundle2.putString("submodel", this.m);
        Bundle bundle3 = bundle2.getBundle("device");
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        bundle2.putBundle("device", bundle3);
        bundle3.putString("build", this.k);
        if (((Boolean) ct2.j.f.a(w2.H1)).booleanValue()) {
            bundle3.putLong("remaining_data_partition_space", this.n);
        }
        Bundle bundle4 = bundle3.getBundle("browser");
        if (bundle4 == null) {
            bundle4 = new Bundle();
        }
        bundle3.putBundle("browser", bundle4);
        bundle4.putBoolean("is_browser_custom_tabs_capable", this.l);
        if (TextUtils.isEmpty(this.j)) {
            return;
        }
        Bundle bundle5 = bundle3.getBundle("play_store");
        if (bundle5 == null) {
            bundle5 = new Bundle();
        }
        bundle3.putBundle("play_store", bundle5);
        bundle5.putString("package_version", this.j);
    }
}
