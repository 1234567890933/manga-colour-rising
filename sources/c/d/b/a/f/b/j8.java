package c.d.b.a.f.b;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9514e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ba g;
    public final /* synthetic */ s7 h;

    public j8(s7 s7Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z, ba baVar) {
        this.h = s7Var;
        this.f9511b = atomicReference;
        this.f9512c = str;
        this.f9513d = str2;
        this.f9514e = str3;
        this.f = z;
        this.g = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List<v9> listR1;
        synchronized (this.f9511b) {
            try {
                try {
                    s7 s7Var = this.h;
                    k3 k3Var = s7Var.f9721d;
                    if (k3Var == null) {
                        s7Var.l().f.d("(legacy) Failed to get user properties; not connected to service", s3.s(this.f9512c), this.f9513d, this.f9514e);
                        this.f9511b.set(Collections.emptyList());
                        this.f9511b.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(this.f9512c)) {
                        atomicReference2 = this.f9511b;
                        listR1 = k3Var.n0(this.f9513d, this.f9514e, this.f, this.g);
                    } else {
                        atomicReference2 = this.f9511b;
                        listR1 = k3Var.r1(this.f9512c, this.f9513d, this.f9514e, this.f);
                    }
                    atomicReference2.set(listR1);
                    this.h.F();
                    atomicReference = this.f9511b;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.h.l().f.d("(legacy) Failed to get user properties; remote exception", s3.s(this.f9512c), this.f9513d, e2);
                    this.f9511b.set(Collections.emptyList());
                    atomicReference = this.f9511b;
                }
            } catch (Throwable th) {
                this.f9511b.notify();
                throw th;
            }
        }
    }
}
