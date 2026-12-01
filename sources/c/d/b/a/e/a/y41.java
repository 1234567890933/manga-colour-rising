package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class y41 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8498e;
    public final int f;
    public final float g;
    public final boolean h;

    public y41(int i, boolean z, boolean z2, int i2, int i3, int i4, float f, boolean z3) {
        this.f8494a = i;
        this.f8495b = z;
        this.f8496c = z2;
        this.f8497d = i2;
        this.f8498e = i3;
        this.f = i4;
        this.g = f;
        this.h = z3;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(Bundle bundle) {
        Bundle bundle2 = bundle;
        bundle2.putInt("am", this.f8494a);
        bundle2.putBoolean("ma", this.f8495b);
        bundle2.putBoolean("sp", this.f8496c);
        bundle2.putInt("muv", this.f8497d);
        bundle2.putInt("rm", this.f8498e);
        bundle2.putInt("riv", this.f);
        bundle2.putFloat("android_app_volume", this.g);
        bundle2.putBoolean("android_app_muted", this.h);
    }
}
