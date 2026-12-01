package c.d.b.a.e.a;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
@TargetApi(14)
public final class gm2 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wl2 f4814e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final boolean q;

    public gm2() {
        wl2 wl2Var = new wl2();
        this.f4811b = false;
        this.f4812c = false;
        this.f4814e = wl2Var;
        this.f4813d = new Object();
        this.g = a4.f3408d.d().intValue();
        this.h = a4.f3405a.d().intValue();
        this.i = a4.f3409e.d().intValue();
        this.j = a4.f3407c.d().intValue();
        o2<Integer> o2Var = w2.K;
        ct2 ct2Var = ct2.j;
        this.k = ((Integer) ct2Var.f.a(o2Var)).intValue();
        this.l = ((Integer) ct2Var.f.a(w2.L)).intValue();
        this.m = ((Integer) ct2Var.f.a(w2.M)).intValue();
        this.f = a4.f.d().intValue();
        this.n = (String) ct2Var.f.a(w2.O);
        this.o = ((Boolean) ct2Var.f.a(w2.P)).booleanValue();
        this.p = ((Boolean) ct2Var.f.a(w2.Q)).booleanValue();
        this.q = ((Boolean) ct2Var.f.a(w2.R)).booleanValue();
        setName("ContentFetchTask");
    }

    public final fm2 a(View view, vl2 vl2Var) {
        if (view == null) {
            return new fm2(0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new fm2(0, 0);
            }
            vl2Var.c(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new fm2(1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof ir)) {
            WebView webView = (WebView) view;
            synchronized (vl2Var.g) {
                vl2Var.m++;
            }
            webView.post(new em2(this, vl2Var, webView, globalVisibleRect));
            return new fm2(0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new fm2(0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            fm2 fm2VarA = a(viewGroup.getChildAt(i3), vl2Var);
            i += fm2VarA.f4595a;
            i2 += fm2VarA.f4596b;
        }
        return new fm2(i, i2);
    }

    public final void b() {
        synchronized (this.f4813d) {
            this.f4812c = true;
            b.v.c.h1("ContentFetchThread: paused, mPause = true");
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0106 */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4 A[EXC_TOP_SPLITTER, LOOP:1: B:68:0x00f4->B:73:0x00f4, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                Context contextE = c.d.b.a.a.v.u.B.f.e();
                try {
                    if (contextE != null) {
                        ActivityManager activityManager = (ActivityManager) contextE.getSystemService("activity");
                        KeyguardManager keyguardManager = (KeyguardManager) contextE.getSystemService("keyguard");
                        if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (Process.myPid() == next.pid) {
                                        if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) contextE.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                            Activity activityD = c.d.b.a.a.v.u.B.f.d();
                                            if (activityD == null) {
                                                b.v.c.h1("ContentFetchThread: no activity. Sleeping.");
                                            } else {
                                                View viewFindViewById = null;
                                                try {
                                                    if (activityD.getWindow() != null && activityD.getWindow().getDecorView() != null) {
                                                        viewFindViewById = activityD.getWindow().getDecorView().findViewById(R.id.content);
                                                    }
                                                } catch (Exception e2) {
                                                    am amVar = c.d.b.a.a.v.u.B.g;
                                                    ih.c(amVar.f3527e, amVar.f).a(e2, "ContentFetchTask.extractContent");
                                                    b.v.c.h1("Failed getting root view of activity. Content not extracted.");
                                                }
                                                if (viewFindViewById != null) {
                                                    viewFindViewById.post(new cm2(this, viewFindViewById));
                                                }
                                            }
                                            Thread.sleep(this.f * 1000);
                                        }
                                        b();
                                        Thread.sleep(this.f * 1000);
                                    }
                                }
                            }
                        }
                        synchronized (this.f4813d) {
                            while (this.f4812c) {
                                try {
                                    b.v.c.h1("ContentFetchTask: waiting");
                                    this.f4813d.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                    b.v.c.h1("ContentFetchTask: sleeping");
                    b();
                    Thread.sleep(this.f * 1000);
                } catch (InterruptedException e3) {
                    b.v.c.p1("Error in ContentFetchTask", e3);
                } catch (Exception e4) {
                    b.v.c.p1("Error in ContentFetchTask", e4);
                    am amVar2 = c.d.b.a.a.v.u.B.g;
                    ih.c(amVar2.f3527e, amVar2.f).a(e4, "ContentFetchTask.run");
                }
            } catch (Throwable th) {
                am amVar3 = c.d.b.a.a.v.u.B.g;
                ih.c(amVar3.f3527e, amVar3.f).a(th, "ContentFetchTask.isInForeground");
            }
            synchronized (this.f4813d) {
                while (this.f4812c) {
                    b.v.c.h1("ContentFetchTask: waiting");
                    this.f4813d.wait();
                }
            }
        }
    }
}
