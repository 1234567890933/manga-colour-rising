package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class gg implements ig {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f4763b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public static boolean f4764c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public static boolean f4765d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public il1 f4766a;

    @Override // c.d.b.a.e.a.ig
    public final void D(c.d.b.a.c.a aVar) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && f4764c) {
                try {
                    this.f4766a.D(aVar);
                } catch (RemoteException | NullPointerException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final void Z(c.d.b.a.c.a aVar) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && f4764c) {
                try {
                    this.f4766a.zzf(aVar);
                } catch (RemoteException | NullPointerException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    public final void a(Context context) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && !f4765d) {
                try {
                    f4765d = true;
                    this.f4766a = (il1) b.v.c.n0(context, "com.google.android.gms.ads.omid.DynamiteOmid", fg.f4545a);
                } catch (rm e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a a0(String str, WebView webView, String str2, String str3, String str4, kg kgVar, jg jgVar, String str5) throws Throwable {
        synchronized (f4763b) {
            try {
                try {
                    o2<Boolean> o2Var = w2.O2;
                    ct2 ct2Var = ct2.j;
                    if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && f4764c) {
                        if (!((Boolean) ct2Var.f.a(w2.R2)).booleanValue()) {
                            return f0(str, webView, "", "javascript", str4, "Google");
                        }
                        try {
                            return this.f4766a.T2(str, new c.d.b.a.c.b(webView), "", "javascript", str4, "Google", kgVar.f5637b, jgVar.f5398b, str5);
                        } catch (RemoteException | NullPointerException e2) {
                            b.v.c.z1("#007 Could not call remote method.", e2);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a b0(String str, WebView webView, String str2, String str3, String str4, String str5, kg kgVar, jg jgVar, String str6) throws Throwable {
        synchronized (f4763b) {
            try {
                try {
                    o2<Boolean> o2Var = w2.O2;
                    ct2 ct2Var = ct2.j;
                    if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && f4764c) {
                        if (!((Boolean) ct2Var.f.a(w2.S2)).booleanValue()) {
                            return f0(str, webView, "", "javascript", str4, str5);
                        }
                        try {
                            return this.f4766a.s0(str, new c.d.b.a.c.b(webView), "", "javascript", str4, str5, kgVar.f5637b, jgVar.f5398b, str6);
                        } catch (RemoteException | NullPointerException e2) {
                            b.v.c.z1("#007 Could not call remote method.", e2);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a c0(String str, WebView webView, String str2, String str3, String str4) {
        return f0(str, webView, "", "javascript", str4, "Google");
    }

    @Override // c.d.b.a.e.a.ig
    public final String d0(Context context) {
        if (!((Boolean) ct2.j.f.a(w2.O2)).booleanValue()) {
            return null;
        }
        try {
            a(context);
            String strValueOf = String.valueOf(this.f4766a.f());
            return strValueOf.length() != 0 ? "a.".concat(strValueOf) : new String("a.");
        } catch (RemoteException | NullPointerException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
            return null;
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final void e0(c.d.b.a.c.a aVar, View view) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && f4764c) {
                try {
                    this.f4766a.i3(aVar, new c.d.b.a.c.b(view));
                } catch (RemoteException | NullPointerException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final c.d.b.a.c.a f0(String str, WebView webView, String str2, String str3, String str4, String str5) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && f4764c) {
                try {
                    return this.f4766a.y1(str, new c.d.b.a.c.b(webView), "", "javascript", str4, str5);
                } catch (RemoteException | NullPointerException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                    return null;
                }
            }
            return null;
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final void g0(c.d.b.a.c.a aVar, View view) {
        synchronized (f4763b) {
            if (((Boolean) ct2.j.f.a(w2.O2)).booleanValue() && f4764c) {
                try {
                    this.f4766a.e2(aVar, new c.d.b.a.c.b(view));
                } catch (RemoteException | NullPointerException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ig
    public final boolean h0(Context context) {
        synchronized (f4763b) {
            try {
                if (!((Boolean) ct2.j.f.a(w2.O2)).booleanValue()) {
                    return false;
                }
                if (f4764c) {
                    return true;
                }
                try {
                    a(context);
                    boolean zV = this.f4766a.V(new c.d.b.a.c.b(context));
                    f4764c = zV;
                    return zV;
                } catch (RemoteException e2) {
                    e = e2;
                    b.v.c.z1("#007 Could not call remote method.", e);
                    return false;
                } catch (NullPointerException e3) {
                    e = e3;
                    b.v.c.z1("#007 Could not call remote method.", e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
