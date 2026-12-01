package c.d.b.a.e.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ql1 extends ml1 {
    public static final Pattern h = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ol1 f6907a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public pm1 f6910d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<em1> f6908b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6911e = false;
    public boolean f = false;
    public final String g = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jn1 f6909c = new jn1(null);

    public ql1(nl1 nl1Var, ol1 ol1Var) {
        Object obj;
        String str;
        this.f6907a = ol1Var;
        pl1 pl1Var = ol1Var.g;
        pm1 qm1Var = (pl1Var == pl1.HTML || pl1Var == pl1.JAVASCRIPT) ? new qm1(ol1Var.f6501b) : new sm1(Collections.unmodifiableMap(ol1Var.f6503d));
        this.f6910d = qm1Var;
        qm1Var.a();
        bm1.f3751c.f3752a.add(this);
        WebView webViewC = this.f6910d.c();
        Objects.requireNonNull(nl1Var);
        JSONObject jSONObject = new JSONObject();
        tm1.b(jSONObject, "impressionOwner", nl1Var.f6299a);
        if (nl1Var.f6301c == null || nl1Var.f6302d == null) {
            obj = nl1Var.f6300b;
            str = "videoEventsOwner";
        } else {
            tm1.b(jSONObject, "mediaEventsOwner", nl1Var.f6300b);
            tm1.b(jSONObject, "creativeType", nl1Var.f6301c);
            obj = nl1Var.f6302d;
            str = "impressionType";
        }
        tm1.b(jSONObject, str, obj);
        tm1.b(jSONObject, "isolateVerificationScripts", Boolean.TRUE);
        hm1.a(webViewC, "init", jSONObject);
    }

    @Override // c.d.b.a.e.a.ml1
    public final void a() {
        if (this.f6911e) {
            return;
        }
        this.f6911e = true;
        bm1 bm1Var = bm1.f3751c;
        boolean zC = bm1Var.c();
        bm1Var.f3753b.add(this);
        if (!zC) {
            im1 im1VarA = im1.a();
            Objects.requireNonNull(im1VarA);
            dm1 dm1Var = dm1.f;
            dm1Var.f4145e = im1VarA;
            dm1Var.f4142b = new cm1(dm1Var);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            dm1Var.f4141a.registerReceiver(dm1Var.f4142b, intentFilter);
            dm1Var.f4143c = true;
            dm1Var.b();
            if (!dm1Var.f4144d) {
                cn1.g.b();
            }
            zl1 zl1Var = im1VarA.f5229b;
            zl1Var.f8786c = zl1Var.a();
            zl1Var.b();
            zl1Var.f8784a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, zl1Var);
        }
        this.f6910d.f(im1.a().f5228a);
        this.f6910d.d(this, this.f6907a);
    }

    @Override // c.d.b.a.e.a.ml1
    public final void b(View view) {
        if (this.f || g() == view) {
            return;
        }
        this.f6909c = new jn1(view);
        pm1 pm1Var = this.f6910d;
        Objects.requireNonNull(pm1Var);
        pm1Var.f6709b = System.nanoTime();
        pm1Var.f6710c = 1;
        Collection<ql1> collectionA = bm1.f3751c.a();
        if (collectionA == null || collectionA.size() <= 0) {
            return;
        }
        for (ql1 ql1Var : collectionA) {
            if (ql1Var != this && ql1Var.g() == view) {
                ql1Var.f6909c.clear();
            }
        }
    }

    @Override // c.d.b.a.e.a.ml1
    public final void c() {
        BroadcastReceiver broadcastReceiver;
        if (this.f) {
            return;
        }
        this.f6909c.clear();
        if (!this.f) {
            this.f6908b.clear();
        }
        this.f = true;
        hm1.a(this.f6910d.c(), "finishSession", new Object[0]);
        bm1 bm1Var = bm1.f3751c;
        boolean zC = bm1Var.c();
        bm1Var.f3752a.remove(this);
        bm1Var.f3753b.remove(this);
        if (zC && !bm1Var.c()) {
            im1 im1VarA = im1.a();
            Objects.requireNonNull(im1VarA);
            cn1 cn1Var = cn1.g;
            Objects.requireNonNull(cn1Var);
            Handler handler = cn1.i;
            if (handler != null) {
                handler.removeCallbacks(cn1.k);
                cn1.i = null;
            }
            cn1Var.f3941a.clear();
            cn1.h.post(new xm1(cn1Var));
            dm1 dm1Var = dm1.f;
            Context context = dm1Var.f4141a;
            if (context != null && (broadcastReceiver = dm1Var.f4142b) != null) {
                context.unregisterReceiver(broadcastReceiver);
                dm1Var.f4142b = null;
            }
            dm1Var.f4143c = false;
            dm1Var.f4144d = false;
            dm1Var.f4145e = null;
            zl1 zl1Var = im1VarA.f5229b;
            zl1Var.f8784a.getContentResolver().unregisterContentObserver(zl1Var);
        }
        this.f6910d.b();
        this.f6910d = null;
    }

    @Override // c.d.b.a.e.a.ml1
    public final void d(View view, sl1 sl1Var, String str) {
        em1 next;
        if (this.f) {
            return;
        }
        if (str != null && (str.length() > 50 || !h.matcher(str).matches())) {
            throw new IllegalArgumentException("FriendlyObstruction has improperly formatted detailed reason");
        }
        Iterator<em1> it = this.f6908b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.f4366a.get() != view);
        if (next == null) {
            this.f6908b.add(new em1(view, sl1Var, str));
        }
    }

    @Override // c.d.b.a.e.a.ml1
    @Deprecated
    public final void e(View view) {
        d(view, sl1.OTHER, null);
    }

    public final View g() {
        return this.f6909c.get();
    }
}
