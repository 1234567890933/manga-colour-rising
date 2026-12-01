package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class y31 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hs2 f8481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8485e;
    public final int f;
    public final int g;
    public final String h;
    public final boolean i;

    public y31(hs2 hs2Var, String str, boolean z, String str2, float f, int i, int i2, String str3, boolean z2) {
        b.v.c.h(hs2Var, "the adSize must not be null");
        this.f8481a = hs2Var;
        this.f8482b = str;
        this.f8483c = z;
        this.f8484d = str2;
        this.f8485e = f;
        this.f = i;
        this.g = i2;
        this.h = str3;
        this.i = z2;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (this.f8481a.f == -1) {
            bundle2.putString("smart_w", "full");
        }
        if (this.f8481a.f5074c == -2) {
            bundle2.putString("smart_h", "auto");
        }
        Boolean bool = Boolean.TRUE;
        b.v.c.g1(bundle2, "ene", bool, this.f8481a.k);
        if (this.f8481a.n) {
            bundle2.putString("rafmt", "102");
        }
        if (this.f8481a.o) {
            bundle2.putString("rafmt", "103");
        }
        if (this.f8481a.p) {
            bundle2.putString("rafmt", "105");
        }
        b.v.c.g1(bundle2, "inline_adaptive_slot", bool, this.i);
        b.v.c.g1(bundle2, "interscroller_slot", bool, this.f8481a.p);
        String str = this.f8482b;
        if (str != null) {
            bundle2.putString("format", str);
        }
        if (this.f8483c) {
            bundle2.putString("fluid", "height");
        }
        String str2 = this.f8484d;
        if (!TextUtils.isEmpty(str2)) {
            bundle2.putString("sz", str2);
        }
        bundle2.putFloat("u_sd", this.f8485e);
        bundle2.putInt("sw", this.f);
        bundle2.putInt("sh", this.g);
        String str3 = this.h;
        if (true ^ TextUtils.isEmpty(str3)) {
            bundle2.putString("sc", str3);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        hs2[] hs2VarArr = this.f8481a.h;
        if (hs2VarArr == null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("height", this.f8481a.f5074c);
            bundle3.putInt("width", this.f8481a.f);
            bundle3.putBoolean("is_fluid_height", this.f8481a.j);
            arrayList.add(bundle3);
        } else {
            for (hs2 hs2Var : hs2VarArr) {
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("is_fluid_height", hs2Var.j);
                bundle4.putInt("height", hs2Var.f5074c);
                bundle4.putInt("width", hs2Var.f);
                arrayList.add(bundle4);
            }
        }
        bundle2.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
