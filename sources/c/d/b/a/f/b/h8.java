package c.d.b.a.f.b;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9462e;
    public final /* synthetic */ ba f;
    public final /* synthetic */ s7 g;

    public h8(s7 s7Var, AtomicReference atomicReference, String str, String str2, String str3, ba baVar) {
        this.g = s7Var;
        this.f9459b = atomicReference;
        this.f9460c = str;
        this.f9461d = str2;
        this.f9462e = str3;
        this.f = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List<na> listE3;
        synchronized (this.f9459b) {
            try {
                try {
                    s7 s7Var = this.g;
                    k3 k3Var = s7Var.f9721d;
                    if (k3Var == null) {
                        s7Var.l().f.d("(legacy) Failed to get conditional properties; not connected to service", s3.s(this.f9460c), this.f9461d, this.f9462e);
                        this.f9459b.set(Collections.emptyList());
                        this.f9459b.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(this.f9460c)) {
                        atomicReference2 = this.f9459b;
                        listE3 = k3Var.j3(this.f9461d, this.f9462e, this.f);
                    } else {
                        atomicReference2 = this.f9459b;
                        listE3 = k3Var.e3(this.f9460c, this.f9461d, this.f9462e);
                    }
                    atomicReference2.set(listE3);
                    this.g.F();
                    atomicReference = this.f9459b;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.g.l().f.d("(legacy) Failed to get conditional properties; remote exception", s3.s(this.f9460c), this.f9461d, e2);
                    this.f9459b.set(Collections.emptyList());
                    atomicReference = this.f9459b;
                }
            } catch (Throwable th) {
                this.f9459b.notify();
                throw th;
            }
        }
    }
}
