package c.d.b.a.e.a;

import android.net.Uri;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vh2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f7940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jj2 f7941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wh2 f7942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xj2 f7943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mf2 f7944e;
    public volatile boolean f;
    public boolean g;
    public long h;
    public long i;
    public final /* synthetic */ yh2 j;

    public vh2(yh2 yh2Var, Uri uri, jj2 jj2Var, wh2 wh2Var, xj2 xj2Var) {
        this.j = yh2Var;
        Objects.requireNonNull(uri);
        this.f7940a = uri;
        Objects.requireNonNull(jj2Var);
        this.f7941b = jj2Var;
        Objects.requireNonNull(wh2Var);
        this.f7942c = wh2Var;
        this.f7943d = xj2Var;
        this.f7944e = new mf2();
        this.g = true;
        this.i = -1L;
    }

    public final void a() throws Throwable {
        if2 if2Var;
        while (!this.f) {
            int i = 0;
            try {
                long j = this.f7944e.f6040a;
                long jA = this.f7941b.a(new lj2(this.f7940a, null, j, j, -1L));
                this.i = jA;
                if (jA != -1) {
                    jA += j;
                    this.i = jA;
                }
                jj2 jj2Var = this.f7941b;
                if2Var = new if2(jj2Var, j, jA);
                try {
                    jf2 jf2VarA = this.f7942c.a(if2Var, jj2Var.b());
                    if (this.g) {
                        jf2VarA.b(j, this.h);
                        this.g = false;
                    }
                    int iE = 0;
                    while (iE == 0) {
                        try {
                            if (this.f) {
                                iE = 0;
                                break;
                            }
                            xj2 xj2Var = this.f7943d;
                            synchronized (xj2Var) {
                                while (!xj2Var.f8390a) {
                                    xj2Var.wait();
                                }
                            }
                            iE = jf2VarA.e(if2Var, this.f7944e);
                            long j2 = if2Var.f5175c;
                            if (j2 > this.j.h + j) {
                                xj2 xj2Var2 = this.f7943d;
                                synchronized (xj2Var2) {
                                    xj2Var2.f8390a = false;
                                }
                                yh2 yh2Var = this.j;
                                yh2Var.n.post(yh2Var.m);
                                j = j2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            i = iE;
                            if (i != 1 && if2Var != null) {
                                this.f7944e.f6040a = if2Var.f5175c;
                            }
                            jj2 jj2Var2 = this.f7941b;
                            int i2 = hk2.f5025a;
                            if (jj2Var2 != null) {
                                try {
                                    jj2Var2.e();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    if (iE != 1) {
                        this.f7944e.f6040a = if2Var.f5175c;
                        i = iE;
                    }
                    jj2 jj2Var3 = this.f7941b;
                    int i3 = hk2.f5025a;
                    if (jj2Var3 != null) {
                        try {
                            jj2Var3.e();
                        } catch (IOException unused2) {
                        }
                    }
                    if (i != 0) {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if2Var = null;
            }
        }
    }
}
