package c.d.b.a.f.b;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes.dex */
public final class o8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentName f9645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m8 f9646c;

    public o8(m8 m8Var, ComponentName componentName) {
        this.f9646c = m8Var;
        this.f9645b = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7.x(this.f9646c.f9601c, this.f9645b);
    }
}
