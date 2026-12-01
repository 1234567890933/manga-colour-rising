package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class m6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f9594e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;
    public final /* synthetic */ e6 j;

    public m6(e6 e6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.j = e6Var;
        this.f9591b = str;
        this.f9592c = str2;
        this.f9593d = j;
        this.f9594e = bundle;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.F(this.f9591b, this.f9592c, this.f9593d, this.f9594e, this.f, this.g, this.h, this.i);
    }
}
