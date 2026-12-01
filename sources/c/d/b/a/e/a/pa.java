package c.d.b.a.e.a;

import android.content.Context;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class pa implements ha, ga {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ir f6636b;

    public pa(Context context, tm tmVar) throws tr {
        ur urVar = c.d.b.a.a.v.u.B.f3185d;
        ir irVarA = ur.a(context, ws.b(), "", false, false, null, null, tmVar, null, null, null, new yn2(), null, null);
        this.f6636b = irVarA;
        irVarA.J().setWillNotDraw(true);
    }

    public static final void a(Runnable runnable) {
        im imVar = ct2.j.f3976a;
        if (im.h()) {
            runnable.run();
        } else {
            c.d.b.a.a.v.b.g1.i.post(runnable);
        }
    }

    @Override // c.d.b.a.e.a.qa
    public final void K(String str, String str2) {
        b.v.c.M0(this, str, str2);
    }

    @Override // c.d.b.a.e.a.ob
    public final void M0(String str, f8<? super ob> f8Var) {
        this.f6636b.G(str, new oa(this, f8Var));
    }

    @Override // c.d.b.a.e.a.fa
    public final void c(String str, Map map) {
        try {
            b.v.c.Y0(this, str, c.d.b.a.a.v.u.B.f3184c.C(map));
        } catch (JSONException unused) {
            b.v.c.t1("Could not convert parameters to JSON.");
        }
    }

    @Override // c.d.b.a.e.a.qa
    public final void g(final String str) {
        a(new Runnable(this, str) { // from class: c.d.b.a.e.a.ia

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final pa f5148b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f5149c;

            {
                this.f5148b = this;
                this.f5149c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                pa paVar = this.f5148b;
                paVar.f6636b.g(this.f5149c);
            }
        });
    }

    @Override // c.d.b.a.e.a.ha
    public final boolean h() {
        return this.f6636b.f0();
    }

    @Override // c.d.b.a.e.a.fa
    public final void h0(String str, JSONObject jSONObject) {
        b.v.c.Y0(this, str, jSONObject);
    }

    @Override // c.d.b.a.e.a.ha
    public final void i() {
        this.f6636b.destroy();
    }

    @Override // c.d.b.a.e.a.ha
    public final pb j() {
        return new pb(this);
    }

    @Override // c.d.b.a.e.a.qa
    public final void t(String str, JSONObject jSONObject) {
        b.v.c.M0(this, str, jSONObject.toString());
    }

    @Override // c.d.b.a.e.a.ob
    public final void x0(String str, f8<? super ob> f8Var) {
        this.f6636b.m0(str, new ma(f8Var));
    }
}
