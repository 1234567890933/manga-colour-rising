package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ux implements gl2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ir f7810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f7811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gx f7812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7813e;
    public boolean f = false;
    public boolean g = false;
    public final jx h = new jx();

    public ux(Executor executor, gx gxVar, c.d.b.a.b.k.b bVar) {
        this.f7811c = executor;
        this.f7812d = gxVar;
        this.f7813e = bVar;
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        jx jxVar = this.h;
        jxVar.f5498a = this.g ? false : fl2Var.j;
        jxVar.f5500c = this.f7813e.c();
        this.h.f5502e = fl2Var;
        if (this.f) {
            a();
        }
    }

    public final void a() {
        try {
            final JSONObject jSONObjectB = this.f7812d.b(this.h);
            if (this.f7810b != null) {
                this.f7811c.execute(new Runnable(this, jSONObjectB) { // from class: c.d.b.a.e.a.tx

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ux f7583b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final JSONObject f7584c;

                    {
                        this.f7583b = this;
                        this.f7584c = jSONObjectB;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ux uxVar = this.f7583b;
                        uxVar.f7810b.t("AFMA_updateActiveView", this.f7584c);
                    }
                });
            }
        } catch (JSONException e2) {
            b.v.c.O0("Failed to call video active view js", e2);
        }
    }
}
