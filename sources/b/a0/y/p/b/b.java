package b.a0.y.p.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b.a0.m;
import b.a0.n;
import b.a0.y.l;
import b.a0.y.s.g;
import b.a0.y.s.i;
import b.a0.y.s.p;
import b.a0.y.s.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements b.a0.y.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f496e = m.e("CommandHandler");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, b.a0.y.b> f498c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f499d = new Object();

    public b(Context context) {
        this.f497b = context;
    }

    public static Intent b(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    public static Intent c(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        synchronized (this.f499d) {
            b.a0.y.b bVarRemove = this.f498c.remove(str);
            if (bVarRemove != null) {
                bVarRemove.a(str, z);
            }
        }
    }

    public void e(Intent intent, int i, e eVar) {
        boolean z;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m.c().a(f496e, String.format("Handling constraints changed %s", intent), new Throwable[0]);
            c cVar = new c(this.f497b, i, eVar);
            List<p> listE = ((r) eVar.f.f467c.q()).e();
            Context context = cVar.f501a;
            String str = ConstraintProxy.f343a;
            ArrayList<p> arrayList = (ArrayList) listE;
            Iterator it = arrayList.iterator();
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            while (it.hasNext()) {
                b.a0.d dVar = ((p) it.next()).j;
                z2 |= dVar.f397d;
                z3 |= dVar.f395b;
                z4 |= dVar.f398e;
                z5 |= dVar.f394a != n.NOT_REQUIRED;
                if (z2 && z3 && z4 && z5) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f344a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z2).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z3).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z4).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z5);
            context.sendBroadcast(intent2);
            cVar.f504d.b(listE);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (p pVar : arrayList) {
                String str3 = pVar.f588a;
                if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || cVar.f504d.a(str3))) {
                    arrayList2.add(pVar);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str4 = ((p) it2.next()).f588a;
                Intent intentC = c(cVar.f501a, str4);
                m.c().a(c.f500e, String.format("Creating a delay_met command for workSpec with id (%s)", str4), new Throwable[0]);
                e eVar2 = cVar.f503c;
                eVar2.h.post(new e.b(eVar2, intentC, cVar.f502b));
            }
            cVar.f504d.c();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m.c().a(f496e, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
            eVar.f.e();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty()) {
            z = false;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 1) {
                z = true;
                break;
            } else {
                if (extras.get(strArr[i2]) == null) {
                    z = false;
                    break;
                }
                i2++;
            }
        }
        if (!z) {
            m.c().b(f496e, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
            m mVarC = m.c();
            String str5 = f496e;
            mVarC.a(str5, String.format("Handling schedule work for %s", string), new Throwable[0]);
            WorkDatabase workDatabase = eVar.f.f467c;
            workDatabase.c();
            try {
                p pVarI = ((r) workDatabase.q()).i(string);
                if (pVarI == null) {
                    m.c().f(str5, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                } else if (pVarI.f589b.d()) {
                    m.c().f(str5, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                } else {
                    long jA = pVarI.a();
                    if (pVarI.b()) {
                        m.c().a(str5, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        a.b(this.f497b, eVar.f, string, jA);
                        eVar.h.post(new e.b(eVar, b(this.f497b), i));
                    } else {
                        m.c().a(str5, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        a.b(this.f497b, eVar.f, string, jA);
                    }
                    workDatabase.k();
                }
                return;
            } finally {
                workDatabase.g();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            Bundle extras2 = intent.getExtras();
            synchronized (this.f499d) {
                String string2 = extras2.getString("KEY_WORKSPEC_ID");
                m mVarC2 = m.c();
                String str6 = f496e;
                mVarC2.a(str6, String.format("Handing delay met for %s", string2), new Throwable[0]);
                if (this.f498c.containsKey(string2)) {
                    m.c().a(str6, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string2), new Throwable[0]);
                } else {
                    d dVar2 = new d(this.f497b, i, string2, eVar);
                    this.f498c.put(string2, dVar2);
                    dVar2.f();
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                m.c().f(f496e, String.format("Ignoring intent %s", intent), new Throwable[0]);
                return;
            }
            Bundle extras3 = intent.getExtras();
            String string3 = extras3.getString("KEY_WORKSPEC_ID");
            boolean z6 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
            m.c().a(f496e, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
            a(string3, z6);
            return;
        }
        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
        m.c().a(f496e, String.format("Handing stopWork work for %s", string4), new Throwable[0]);
        eVar.f.f(string4);
        Context context2 = this.f497b;
        l lVar = eVar.f;
        String str7 = a.f495a;
        i iVar = (i) lVar.f467c.n();
        g gVarA = iVar.a(string4);
        if (gVarA != null) {
            a.a(context2, string4, gVarA.f574b);
            m.c().a(a.f495a, String.format("Removing SystemIdInfo for workSpecId (%s)", string4), new Throwable[0]);
            iVar.c(string4);
        }
        eVar.a(string4, false);
    }
}
