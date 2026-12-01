package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class io extends FrameLayout implements zn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final so f5235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f5236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j3 f5237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uo f5238e;
    public final long f;
    public final ao g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public String n;
    public String[] o;
    public Bitmap p;
    public final ImageView q;
    public boolean r;

    public io(Context context, so soVar, int i, boolean z, j3 j3Var, ro roVar) {
        ao ipVar;
        super(context);
        this.f5235b = soVar;
        this.f5237d = j3Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f5236c = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Objects.requireNonNull(soVar.j(), "null reference");
        bo boVar = soVar.j().f3149a;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null || applicationInfo.targetSdkVersion >= 11) {
            ipVar = i == 2 ? new ip(context, new to(context, soVar.o(), soVar.m(), j3Var, soVar.i()), soVar, z, soVar.q().d(), roVar) : new yn(context, soVar, z, soVar.q().d(), new to(context, soVar.o(), soVar.m(), j3Var, soVar.i()));
        } else {
            ipVar = null;
        }
        this.g = ipVar;
        if (ipVar != null) {
            frameLayout.addView(ipVar, new FrameLayout.LayoutParams(-1, -1, 17));
            if (((Boolean) ct2.j.f.a(w2.v)).booleanValue()) {
                a();
            }
        }
        this.q = new ImageView(context);
        o2<Long> o2Var = w2.z;
        ct2 ct2Var = ct2.j;
        this.f = ((Long) ct2Var.f.a(o2Var)).longValue();
        boolean zBooleanValue = ((Boolean) ct2Var.f.a(w2.x)).booleanValue();
        this.k = zBooleanValue;
        if (j3Var != null) {
            j3Var.c("spinner_used", true != zBooleanValue ? "0" : "1");
        }
        this.f5238e = new uo(this);
        if (ipVar != null) {
            ipVar.g(this);
        }
        if (ipVar == null) {
            h("AdVideoUnderlay Error", "Allocating player failed.");
        }
    }

    @TargetApi(14)
    public final void a() {
        ao aoVar = this.g;
        if (aoVar == null) {
            return;
        }
        TextView textView = new TextView(aoVar.getContext());
        String strValueOf = String.valueOf(this.g.e());
        textView.setText(strValueOf.length() != 0 ? "AdMob - ".concat(strValueOf) : new String("AdMob - "));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        this.f5236c.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        this.f5236c.bringChildToFront(textView);
    }

    public final void b() {
        ao aoVar = this.g;
        if (aoVar == null) {
            return;
        }
        long jN = aoVar.n();
        if (this.l == jN || jN <= 0) {
            return;
        }
        float f = jN / 1000.0f;
        if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue()) {
            c("timeupdate", "time", String.valueOf(f), "totalBytes", String.valueOf(this.g.u()), "qoeCachedBytes", String.valueOf(this.g.t()), "qoeLoadedBytes", String.valueOf(this.g.s()), "droppedFrames", String.valueOf(this.g.v()), "reportTime", String.valueOf(c.d.b.a.a.v.u.B.j.a()));
        } else {
            c("timeupdate", "time", String.valueOf(f));
        }
        this.l = jN;
    }

    public final void c(String str, String... strArr) {
        HashMap map = new HashMap();
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.f5235b.c("onVideoEvent", map);
    }

    public final void d() {
        if (this.f5235b.h() == null || !this.i || this.j) {
            return;
        }
        this.f5235b.h().getWindow().clearFlags(128);
        this.i = false;
    }

    public final void e() {
        ao aoVar = this.g;
        if (aoVar != null && this.m == 0) {
            c("canplaythrough", "duration", String.valueOf(aoVar.m() / 1000.0f), "videoWidth", String.valueOf(this.g.q()), "videoHeight", String.valueOf(this.g.r()));
        }
    }

    public final void f() {
        if (this.f5235b.h() != null && !this.i) {
            boolean z = (this.f5235b.h().getWindow().getAttributes().flags & 128) != 0;
            this.j = z;
            if (!z) {
                this.f5235b.h().getWindow().addFlags(128);
                this.i = true;
            }
        }
        this.h = true;
    }

    public final void finalize() throws Throwable {
        try {
            this.f5238e.a();
            final ao aoVar = this.g;
            if (aoVar != null) {
                zm.f8795e.execute(new Runnable(aoVar) { // from class: c.d.b.a.e.a.co

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ao f3947b;

                    {
                        this.f3947b = aoVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3947b.i();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        c("pause", new String[0]);
        d();
        this.h = false;
    }

    public final void h(String str, String str2) {
        c("error", "what", str, "extra", str2);
    }

    public final void i() {
        if (this.r && this.p != null) {
            if (!(this.q.getParent() != null)) {
                this.q.setImageBitmap(this.p);
                this.q.invalidate();
                this.f5236c.addView(this.q, new FrameLayout.LayoutParams(-1, -1));
                this.f5236c.bringChildToFront(this.q);
            }
        }
        this.f5238e.a();
        this.m = this.l;
        c.d.b.a.a.v.b.g1.i.post(new fo(this));
    }

    public final void j(int i, int i2) {
        if (this.k) {
            o2<Integer> o2Var = w2.y;
            ct2 ct2Var = ct2.j;
            int iMax = Math.max(i / ((Integer) ct2Var.f.a(o2Var)).intValue(), 1);
            int iMax2 = Math.max(i2 / ((Integer) ct2Var.f.a(o2Var)).intValue(), 1);
            Bitmap bitmap = this.p;
            if (bitmap != null && bitmap.getWidth() == iMax && this.p.getHeight() == iMax2) {
                return;
            }
            this.p = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.r = false;
        }
    }

    public final void k(int i, int i2, int i3, int i4) {
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.f5236c.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z) {
        super.onWindowFocusChanged(z);
        uo uoVar = this.f5238e;
        if (z) {
            uoVar.b();
        } else {
            uoVar.a();
            this.m = this.l;
        }
        c.d.b.a.a.v.b.g1.i.post(new Runnable(this, z) { // from class: c.d.b.a.e.a.do

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final io f4154b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f4155c;

            {
                this.f4154b = this;
                this.f4155c = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                io ioVar = this.f4154b;
                boolean z2 = this.f4155c;
                Objects.requireNonNull(ioVar);
                ioVar.c("windowFocusChanged", "hasWindowFocus", String.valueOf(z2));
            }
        });
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.f5238e.b();
            z = true;
        } else {
            this.f5238e.a();
            this.m = this.l;
            z = false;
        }
        c.d.b.a.a.v.b.g1.i.post(new go(this, z));
    }
}
