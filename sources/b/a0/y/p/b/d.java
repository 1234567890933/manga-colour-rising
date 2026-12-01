package b.a0.y.p.b;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b.a0.m;
import b.a0.y.s.p;
import b.a0.y.t.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements b.a0.y.q.c, b.a0.y.b, r.b {
    public static final String k = m.e("DelayMetCommandHandler");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f508e;
    public final b.a0.y.q.d f;
    public PowerManager.WakeLock i;
    public boolean j = false;
    public int h = 0;
    public final Object g = new Object();

    public d(Context context, int i, String str, e eVar) {
        this.f505b = context;
        this.f506c = i;
        this.f508e = eVar;
        this.f507d = str;
        this.f = new b.a0.y.q.d(context, eVar.f510c, this);
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        m.c().a(k, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        c();
        if (z) {
            Intent intentD = b.d(this.f505b, this.f507d);
            e eVar = this.f508e;
            eVar.h.post(new e.b(eVar, intentD, this.f506c));
        }
        if (this.j) {
            Intent intentB = b.b(this.f505b);
            e eVar2 = this.f508e;
            eVar2.h.post(new e.b(eVar2, intentB, this.f506c));
        }
    }

    @Override // b.a0.y.t.r.b
    public void b(String str) {
        m.c().a(k, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    public final void c() {
        synchronized (this.g) {
            this.f.c();
            this.f508e.f511d.b(this.f507d);
            PowerManager.WakeLock wakeLock = this.i;
            if (wakeLock != null && wakeLock.isHeld()) {
                m.c().a(k, String.format("Releasing wakelock %s for WorkSpec %s", this.i, this.f507d), new Throwable[0]);
                this.i.release();
            }
        }
    }

    @Override // b.a0.y.q.c
    public void d(List<String> list) {
        g();
    }

    @Override // b.a0.y.q.c
    public void e(List<String> list) {
        if (list.contains(this.f507d)) {
            synchronized (this.g) {
                if (this.h == 0) {
                    this.h = 1;
                    m.c().a(k, String.format("onAllConstraintsMet for %s", this.f507d), new Throwable[0]);
                    if (this.f508e.f512e.g(this.f507d, null)) {
                        this.f508e.f511d.a(this.f507d, 600000L, this);
                    } else {
                        c();
                    }
                } else {
                    m.c().a(k, String.format("Already started work for %s", this.f507d), new Throwable[0]);
                }
            }
        }
    }

    public void f() {
        this.i = b.a0.y.t.m.a(this.f505b, String.format("%s (%s)", this.f507d, Integer.valueOf(this.f506c)));
        m mVarC = m.c();
        String str = k;
        mVarC.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.i, this.f507d), new Throwable[0]);
        this.i.acquire();
        p pVarI = ((b.a0.y.s.r) this.f508e.f.f467c.q()).i(this.f507d);
        if (pVarI == null) {
            g();
            return;
        }
        boolean zB = pVarI.b();
        this.j = zB;
        if (zB) {
            this.f.b(Collections.singletonList(pVarI));
        } else {
            m.c().a(str, String.format("No constraints for %s", this.f507d), new Throwable[0]);
            e(Collections.singletonList(this.f507d));
        }
    }

    public final void g() {
        synchronized (this.g) {
            if (this.h < 2) {
                this.h = 2;
                m mVarC = m.c();
                String str = k;
                mVarC.a(str, String.format("Stopping work for WorkSpec %s", this.f507d), new Throwable[0]);
                Context context = this.f505b;
                String str2 = this.f507d;
                Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                intent.putExtra("KEY_WORKSPEC_ID", str2);
                e eVar = this.f508e;
                eVar.h.post(new e.b(eVar, intent, this.f506c));
                if (this.f508e.f512e.d(this.f507d)) {
                    m.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f507d), new Throwable[0]);
                    Intent intentD = b.d(this.f505b, this.f507d);
                    e eVar2 = this.f508e;
                    eVar2.h.post(new e.b(eVar2, intentD, this.f506c));
                } else {
                    m.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f507d), new Throwable[0]);
                }
            } else {
                m.c().a(k, String.format("Already stopped work for %s", this.f507d), new Throwable[0]);
            }
        }
    }
}
