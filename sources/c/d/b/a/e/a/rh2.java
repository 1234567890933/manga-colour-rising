package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rh2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yh2 f7097b;

    public rh2(yh2 yh2Var) {
        this.f7097b = yh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh2 yh2Var = this.f7097b;
        if (yh2Var.G || yh2Var.s || yh2Var.q == null || !yh2Var.r) {
            return;
        }
        int size = yh2Var.o.size();
        for (int i = 0; i < size; i++) {
            if (yh2Var.o.valueAt(i).g() == null) {
                return;
            }
        }
        xj2 xj2Var = yh2Var.k;
        synchronized (xj2Var) {
            xj2Var.f8390a = false;
        }
        qi2[] qi2VarArr = new qi2[size];
        yh2Var.z = new boolean[size];
        yh2Var.y = new boolean[size];
        yh2Var.x = yh2Var.q.a();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= size) {
                yh2Var.w = new ri2(qi2VarArr);
                yh2Var.s = true;
                di2 di2Var = yh2Var.g;
                long j = yh2Var.x;
                yh2Var.q.zza();
                di2Var.f(new pi2(j), null);
                yh2Var.p.b(yh2Var);
                return;
            }
            nd2 nd2VarG = yh2Var.o.valueAt(i2).g();
            qi2VarArr[i2] = new qi2(nd2VarG);
            String str = nd2VarG.g;
            if (!wh1.A0(str) && !wh1.e0(str)) {
                z = false;
            }
            yh2Var.z[i2] = z;
            yh2Var.A = z | yh2Var.A;
            i2++;
        }
    }
}
