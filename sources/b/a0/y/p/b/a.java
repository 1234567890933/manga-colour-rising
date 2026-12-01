package b.a0.y.p.b;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import b.a0.m;
import b.a0.y.l;
import b.a0.y.s.g;
import b.a0.y.s.i;
import b.a0.y.t.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f495a = m.e("Alarms");

    public static void a(Context context, String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.c(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        m.c().a(f495a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void b(Context context, l lVar, String str, long j) {
        int iIntValue;
        WorkDatabase workDatabase = lVar.f467c;
        i iVar = (i) workDatabase.n();
        g gVarA = iVar.a(str);
        if (gVarA != null) {
            a(context, str, gVarA.f574b);
            c(context, str, gVarA.f574b, j);
            return;
        }
        synchronized (f.class) {
            workDatabase.c();
            try {
                Long lA = ((b.a0.y.s.f) workDatabase.m()).a("next_alarm_manager_id");
                int i = 0;
                iIntValue = lA != null ? lA.intValue() : 0;
                if (iIntValue != Integer.MAX_VALUE) {
                    i = iIntValue + 1;
                }
                ((b.a0.y.s.f) workDatabase.m()).b(new b.a0.y.s.d("next_alarm_manager_id", i));
                workDatabase.k();
                workDatabase.g();
            } catch (Throwable th) {
                workDatabase.g();
                throw th;
            }
        }
        iVar.b(new g(str, iIntValue));
        c(context, str, iIntValue, j);
    }

    public static void c(Context context, String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.c(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
