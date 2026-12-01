package c.d.b.a.e.a;

import android.app.AlertDialog;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class cv0 extends TimerTask {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f3988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Timer f3989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.d.b.a.a.v.a.o f3990d;

    public cv0(AlertDialog alertDialog, Timer timer, c.d.b.a.a.v.a.o oVar) {
        this.f3988b = alertDialog;
        this.f3989c = timer;
        this.f3990d = oVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f3988b.dismiss();
        this.f3989c.cancel();
        c.d.b.a.a.v.a.o oVar = this.f3990d;
        if (oVar != null) {
            oVar.a();
        }
    }
}
