package c.d.b.a.e.a;

import android.view.View;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ym1 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        cn1 cn1Var = cn1.g;
        cn1Var.f3942b = 0;
        cn1Var.f = System.nanoTime();
        vm1 vm1Var = cn1Var.f3944d;
        Objects.requireNonNull(vm1Var);
        bm1 bm1Var = bm1.f3751c;
        if (bm1Var != null) {
            for (ql1 ql1Var : bm1Var.b()) {
                View viewG = ql1Var.g();
                if (ql1Var.f6911e && !ql1Var.f) {
                    String str2 = ql1Var.g;
                    if (viewG != null) {
                        if (viewG.hasWindowFocus()) {
                            HashSet hashSet = new HashSet();
                            View view = viewG;
                            while (true) {
                                if (view == null) {
                                    vm1Var.f7977d.addAll(hashSet);
                                    str = null;
                                    break;
                                }
                                String strT0 = wh1.t0(view);
                                if (strT0 != null) {
                                    str = strT0;
                                    break;
                                } else {
                                    hashSet.add(view);
                                    Object parent = view.getParent();
                                    view = parent instanceof View ? (View) parent : null;
                                }
                            }
                        } else {
                            str = "noWindowFocus";
                        }
                        if (str == null) {
                            vm1Var.f7978e.add(str2);
                            vm1Var.f7974a.put(viewG, str2);
                            for (em1 em1Var : ql1Var.f6908b) {
                                View view2 = em1Var.f4366a.get();
                                if (view2 != null) {
                                    um1 um1Var = vm1Var.f7975b.get(view2);
                                    if (um1Var != null) {
                                        um1Var.f7740b.add(ql1Var.g);
                                    } else {
                                        vm1Var.f7975b.put(view2, new um1(em1Var, ql1Var.g));
                                    }
                                }
                            }
                        } else {
                            vm1Var.f.add(str2);
                            vm1Var.f7976c.put(str2, viewG);
                            vm1Var.g.put(str2, str);
                        }
                    } else {
                        vm1Var.f.add(str2);
                        vm1Var.g.put(str2, "noAdView");
                    }
                }
            }
        }
        long jNanoTime = System.nanoTime();
        nm1 nm1Var = cn1Var.f3943c.f6090b;
        if (cn1Var.f3944d.f.size() > 0) {
            for (String str3 : cn1Var.f3944d.f) {
                JSONObject jSONObjectA = tm1.a(0, 0, 0, 0);
                View view3 = cn1Var.f3944d.f7976c.get(str3);
                om1 om1Var = cn1Var.f3943c.f6089a;
                String str4 = cn1Var.f3944d.g.get(str3);
                if (str4 != null) {
                    JSONObject jSONObjectC = om1Var.c(view3);
                    try {
                        jSONObjectC.put("adSessionId", str3);
                    } catch (JSONException e2) {
                        wh1.V("Error with setting ad session id", e2);
                    }
                    try {
                        jSONObjectC.put("notVisibleReason", str4);
                    } catch (JSONException e3) {
                        wh1.V("Error with setting not visible reason", e3);
                    }
                    tm1.c(jSONObjectA, jSONObjectC);
                }
                tm1.d(jSONObjectA);
                HashSet hashSet2 = new HashSet();
                hashSet2.add(str3);
                wm1 wm1Var = cn1Var.f3945e;
                wm1Var.f8192b.a(new hn1(wm1Var, hashSet2, jSONObjectA, jNanoTime));
            }
        }
        if (cn1Var.f3944d.f7978e.size() > 0) {
            JSONObject jSONObjectA2 = tm1.a(0, 0, 0, 0);
            nm1Var.a(null, jSONObjectA2, cn1Var, true);
            tm1.d(jSONObjectA2);
            wm1 wm1Var2 = cn1Var.f3945e;
            wm1Var2.f8192b.a(new in1(wm1Var2, cn1Var.f3944d.f7978e, jSONObjectA2, jNanoTime));
        } else {
            wm1 wm1Var3 = cn1Var.f3945e;
            wm1Var3.f8192b.a(new gn1(wm1Var3));
        }
        vm1 vm1Var2 = cn1Var.f3944d;
        vm1Var2.f7974a.clear();
        vm1Var2.f7975b.clear();
        vm1Var2.f7976c.clear();
        vm1Var2.f7977d.clear();
        vm1Var2.f7978e.clear();
        vm1Var2.f.clear();
        vm1Var2.g.clear();
        vm1Var2.h = false;
        long jNanoTime2 = System.nanoTime() - cn1Var.f;
        if (cn1Var.f3941a.size() > 0) {
            for (bn1 bn1Var : cn1Var.f3941a) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                bn1Var.a();
                if (bn1Var instanceof an1) {
                    ((an1) bn1Var).zza();
                }
            }
        }
    }
}
