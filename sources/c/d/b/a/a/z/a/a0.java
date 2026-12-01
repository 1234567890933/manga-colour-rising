package c.d.b.a.a.z.a;

import android.os.Binder;
import android.util.JsonReader;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.hu0;
import c.d.b.a.e.a.is1;
import c.d.b.a.e.a.lr0;
import c.d.b.a.e.a.qs1;
import c.d.b.a.e.a.vq0;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.xh;
import c.d.b.a.e.a.xr0;
import c.d.b.a.e.a.xs1;
import c.d.b.a.e.a.zm;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements is1<xh, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vq0 f3204b;

    public a0(Executor executor, vq0 vq0Var) {
        this.f3203a = executor;
        this.f3204b = vq0Var;
    }

    @Override // c.d.b.a.e.a.is1
    public final ct1<c> a(xh xhVar) {
        ct1 xs1Var;
        final xh xhVar2 = xhVar;
        final vq0 vq0Var = this.f3204b;
        Objects.requireNonNull(vq0Var);
        String str = xhVar2.f8374e;
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (g1.d(str)) {
            xs1Var = new xs1(new xr0(1));
        } else {
            final lr0 lr0Var = vq0Var.f8005c;
            synchronized (lr0Var.f5472b) {
                if (!lr0Var.f5473c) {
                    lr0Var.f5473c = true;
                    lr0Var.f5475e = xhVar2;
                    lr0Var.f.a();
                    lr0Var.f5471a.f4147b.d(new Runnable(lr0Var) { // from class: c.d.b.a.e.a.kr0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final lr0 f5703b;

                        {
                            this.f5703b = lr0Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5703b.d();
                        }
                    }, zm.f);
                }
                xs1Var = lr0Var.f5471a;
            }
        }
        final int callingUid = Binder.getCallingUid();
        return hu0.s(hu0.q((qs1) hu0.r(qs1.x(xs1Var), ((Integer) ct2.j.f.a(w2.e3)).intValue(), TimeUnit.SECONDS, vq0Var.f8003a), Throwable.class, new is1(vq0Var, xhVar2, callingUid) { // from class: c.d.b.a.e.a.tq0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final vq0 f7556a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final xh f7557b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f7558c;

            {
                this.f7556a = vq0Var;
                this.f7557b = xhVar2;
                this.f7558c = callingUid;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                vq0 vq0Var2 = this.f7556a;
                return vq0Var2.f8006d.a().G3(this.f7557b, this.f7558c);
            }
        }, vq0Var.f8004b), new is1(xhVar2) { // from class: c.d.b.a.a.z.a.z

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xh f3249a;

            {
                this.f3249a = xhVar2;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                xh xhVar3 = this.f3249a;
                c cVar = new c(new JsonReader(new InputStreamReader((InputStream) obj)));
                try {
                    cVar.f3208b = c.d.b.a.a.v.u.B.f3184c.D(xhVar3.f8371b).toString();
                } catch (JSONException unused) {
                    cVar.f3208b = "{}";
                }
                return hu0.a(cVar);
            }
        }, this.f3203a);
    }
}
