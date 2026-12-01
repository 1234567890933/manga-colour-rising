package c.d.b.a.a.v.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.ng;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.w2;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes.dex */
public final class x extends ng {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AdOverlayInfoParcel f3040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f3041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3042e = false;
    public boolean f = false;

    public x(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f3040c = adOverlayInfoParcel;
        this.f3041d = activity;
    }

    @Override // c.d.b.a.e.a.og
    public final void H(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.og
    public final void S1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f3042e);
    }

    @Override // c.d.b.a.e.a.og
    public final void Z1(int i, int i2, Intent intent) {
    }

    public final synchronized void a() {
        if (this.f) {
            return;
        }
        r rVar = this.f3040c.f10634d;
        if (rVar != null) {
            rVar.f3(4);
        }
        this.f = true;
    }

    @Override // c.d.b.a.e.a.og
    public final void a3(Bundle bundle) {
        r rVar;
        if (((Boolean) ct2.j.f.a(w2.e5)).booleanValue()) {
            this.f3041d.requestWindowFeature(1);
        }
        boolean z = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3040c;
        if (adOverlayInfoParcel != null && !z) {
            if (bundle == null) {
                tr2 tr2Var = adOverlayInfoParcel.f10633c;
                if (tr2Var != null) {
                    tr2Var.z();
                }
                if (this.f3041d.getIntent() != null && this.f3041d.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (rVar = this.f3040c.f10634d) != null) {
                    rVar.h0();
                }
            }
            a aVar = c.d.b.a.a.v.u.B.f3182a;
            Activity activity = this.f3041d;
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f3040c;
            f fVar = adOverlayInfoParcel2.f10632b;
            if (a.b(activity, fVar, adOverlayInfoParcel2.j, fVar.j)) {
                return;
            }
        }
        this.f3041d.finish();
    }

    @Override // c.d.b.a.e.a.og
    public final void c() {
    }

    @Override // c.d.b.a.e.a.og
    public final void d() {
        r rVar = this.f3040c.f10634d;
        if (rVar != null) {
            rVar.p2();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final boolean g() {
        return false;
    }

    @Override // c.d.b.a.e.a.og
    public final void h() {
    }

    @Override // c.d.b.a.e.a.og
    public final void i() {
    }

    @Override // c.d.b.a.e.a.og
    public final void j() {
        if (this.f3042e) {
            this.f3041d.finish();
            return;
        }
        this.f3042e = true;
        r rVar = this.f3040c.f10634d;
        if (rVar != null) {
            rVar.R2();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void k() {
        r rVar = this.f3040c.f10634d;
        if (rVar != null) {
            rVar.n3();
        }
        if (this.f3041d.isFinishing()) {
            a();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void l() {
        if (this.f3041d.isFinishing()) {
            a();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void n() {
        if (this.f3041d.isFinishing()) {
            a();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void r() {
    }
}
