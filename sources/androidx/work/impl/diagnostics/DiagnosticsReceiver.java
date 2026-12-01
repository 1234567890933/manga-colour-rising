package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import b.a0.m;
import b.a0.o;
import b.a0.y.l;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f355a = m.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        m.c().a(f355a, "Requesting diagnostics", new Throwable[0]);
        try {
            l.b(context).a(new o.a(DiagnosticsWorker.class).a());
        } catch (IllegalStateException e2) {
            m.c().b(f355a, "WorkManager is not initialized", e2);
        }
    }
}
