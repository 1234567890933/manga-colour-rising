package c.d.b.a.e.a;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import c.d.b.a.e.a.a40;
import c.d.b.a.e.a.iy;
import c.d.b.a.e.a.x00;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public abstract class lb1<AppOpenAd extends x00, AppOpenRequestComponent extends iy<AppOpenAd>, AppOpenRequestComponentBuilder extends a40<AppOpenRequestComponent>> implements d31<AppOpenAd> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f5806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f5807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yb1 f5808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pd1<AppOpenRequestComponent, AppOpenAd> f5809e;
    public final ViewGroup f;

    @GuardedBy("this")
    public final lg1 g;

    @GuardedBy("this")
    @Nullable
    public ct1<AppOpenAd> h;

    public lb1(Context context, Executor executor, ct ctVar, pd1<AppOpenRequestComponent, AppOpenAd> pd1Var, yb1 yb1Var, lg1 lg1Var) {
        this.f5805a = context;
        this.f5806b = executor;
        this.f5807c = ctVar;
        this.f5809e = pd1Var;
        this.f5808d = yb1Var;
        this.g = lg1Var;
        this.f = new FrameLayout(context);
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean a() {
        ct1<AppOpenAd> ct1Var = this.h;
        return (ct1Var == null || ct1Var.isDone()) ? false : true;
    }

    @Override // c.d.b.a.e.a.d31
    public final synchronized boolean b(ds2 ds2Var, String str, b31 b31Var, c31<? super AppOpenAd> c31Var) {
        b.v.c.e("loadAd must be called on the main UI thread.");
        if (str == null) {
            b.v.c.n1("Ad unit ID should not be null for app open ad.");
            this.f5806b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.gb1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final lb1 f4736b;

                {
                    this.f4736b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4736b.f5808d.Q(b.v.c.d1(6, null, null));
                }
            });
            return false;
        }
        if (this.h != null) {
            return false;
        }
        hu0.i(this.f5805a, ds2Var.g);
        if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue() && ds2Var.g) {
            this.f5807c.z().b(true);
        }
        lg1 lg1Var = this.g;
        lg1Var.f5847c = str;
        lg1Var.f5846b = new hs2("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
        lg1Var.f5845a = ds2Var;
        mg1 mg1VarA = lg1Var.a();
        kb1 kb1Var = new kb1(null);
        kb1Var.f5587a = mg1VarA;
        ct1<AppOpenAd> ct1VarA = this.f5809e.a(new qd1(kb1Var, null), new od1(this) { // from class: c.d.b.a.e.a.hb1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final lb1 f4951a;

            {
                this.f4951a = this;
            }

            @Override // c.d.b.a.e.a.od1
            public final a40 a(nd1 nd1Var) {
                return this.f4951a.d(nd1Var);
            }
        });
        this.h = ct1VarA;
        jb1 jb1Var = new jb1(this, c31Var, kb1Var);
        ct1VarA.d(new vs1(ct1VarA, jb1Var), this.f5806b);
        return true;
    }

    public abstract AppOpenRequestComponentBuilder c(vy vyVar, d40 d40Var, s80 s80Var);

    public final synchronized AppOpenRequestComponentBuilder d(nd1 nd1Var) {
        kb1 kb1Var = (kb1) nd1Var;
        if (((Boolean) ct2.j.f.a(w2.G4)).booleanValue()) {
            vy vyVar = new vy(this.f);
            c40 c40Var = new c40();
            c40Var.f3838a = this.f5805a;
            c40Var.f3839b = kb1Var.f5587a;
            return (AppOpenRequestComponentBuilder) c(vyVar, new d40(c40Var), new s80(new r80()));
        }
        yb1 yb1Var = this.f5808d;
        yb1 yb1Var2 = new yb1(yb1Var.f8527b);
        yb1Var2.i = yb1Var;
        r80 r80Var = new r80();
        r80Var.h.add(new la0<>(yb1Var2, this.f5806b));
        r80Var.f.add(new la0<>(yb1Var2, this.f5806b));
        r80Var.m.add(new la0<>(yb1Var2, this.f5806b));
        r80Var.l.add(new la0<>(yb1Var2, this.f5806b));
        r80Var.n = yb1Var2;
        vy vyVar2 = new vy(this.f);
        c40 c40Var2 = new c40();
        c40Var2.f3838a = this.f5805a;
        c40Var2.f3839b = kb1Var.f5587a;
        return (AppOpenRequestComponentBuilder) c(vyVar2, new d40(c40Var2), new s80(r80Var));
    }
}
