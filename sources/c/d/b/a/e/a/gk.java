package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class gk implements gl2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4797e;

    public gk(Context context, String str) {
        this.f4794b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f4796d = str;
        this.f4797e = false;
        this.f4795c = new Object();
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        a(fl2Var.j);
    }

    public final void a(boolean z) {
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        if (uVar.x.f(this.f4794b)) {
            synchronized (this.f4795c) {
                try {
                    if (this.f4797e == z) {
                        return;
                    }
                    this.f4797e = z;
                    if (TextUtils.isEmpty(this.f4796d)) {
                        return;
                    }
                    if (this.f4797e) {
                        yk ykVar = uVar.x;
                        Context context = this.f4794b;
                        final String str = this.f4796d;
                        if (ykVar.f(context)) {
                            if (yk.m(context)) {
                                ykVar.d("beginAdUnitExposure", new xk(str) { // from class: c.d.b.a.e.a.nk

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final String f6291a;

                                    {
                                        this.f6291a = str;
                                    }

                                    @Override // c.d.b.a.e.a.xk
                                    public final void a(ys ysVar) {
                                        ysVar.N2(this.f6291a);
                                    }
                                });
                            } else {
                                ykVar.p(context, str, "beginAdUnitExposure");
                            }
                        }
                    } else {
                        yk ykVar2 = uVar.x;
                        Context context2 = this.f4794b;
                        final String str2 = this.f4796d;
                        if (ykVar2.f(context2)) {
                            if (yk.m(context2)) {
                                ykVar2.d("endAdUnitExposure", new xk(str2) { // from class: c.d.b.a.e.a.ok

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final String f6494a;

                                    {
                                        this.f6494a = str2;
                                    }

                                    @Override // c.d.b.a.e.a.xk
                                    public final void a(ys ysVar) {
                                        ysVar.U(this.f6494a);
                                    }
                                });
                            } else {
                                ykVar2.p(context2, str2, "endAdUnitExposure");
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
