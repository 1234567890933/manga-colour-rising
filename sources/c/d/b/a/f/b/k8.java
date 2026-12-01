package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.RemoteException;
import c.d.b.a.e.d.hc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f9540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hc f9541e;
    public final /* synthetic */ s7 f;

    public k8(s7 s7Var, String str, String str2, ba baVar, hc hcVar) {
        this.f = s7Var;
        this.f9538b = str;
        this.f9539c = str2;
        this.f9540d = baVar;
        this.f9541e = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                s7 s7Var = this.f;
                k3 k3Var = s7Var.f9721d;
                if (k3Var == null) {
                    s7Var.l().f.c("Failed to get conditional properties; not connected to service", this.f9538b, this.f9539c);
                } else {
                    arrayList = w9.j0(k3Var.j3(this.f9538b, this.f9539c, this.f9540d));
                    this.f.F();
                }
            } catch (RemoteException e2) {
                this.f.l().f.d("Failed to get conditional properties; remote exception", this.f9538b, this.f9539c, e2);
            }
        } finally {
            this.f.f().N(this.f9541e, arrayList);
        }
    }
}
