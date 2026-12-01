package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f41 implements o81<g41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f4481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uk0 f4482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uo0 f4483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h41 f4484d;

    public f41(dt1 dt1Var, uk0 uk0Var, uo0 uo0Var, h41 h41Var) {
        this.f4481a = dt1Var;
        this.f4482b = uk0Var;
        this.f4483c = uo0Var;
        this.f4484d = h41Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<g41> zza() {
        String str = (String) ct2.j.f.a(w2.Q0);
        int i = wp1.f8213a;
        if ((str == null || str.isEmpty()) || this.f4484d.f4920a.get() || !this.f4483c.f7756b) {
            return hu0.a(new g41(new Bundle()));
        }
        this.f4484d.f4920a.set(true);
        return this.f4481a.d(new Callable(this) { // from class: c.d.b.a.e.a.e41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f41 f4250a;

            {
                this.f4250a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                f41 f41Var = this.f4250a;
                Objects.requireNonNull(f41Var);
                List<String> listAsList = Arrays.asList(((String) ct2.j.f.a(w2.Q0)).split(";"));
                Bundle bundle = new Bundle();
                for (String str2 : listAsList) {
                    try {
                        zg1 zg1VarA = f41Var.f4482b.a(str2, new JSONObject());
                        zg1VarA.a();
                        Bundle bundle2 = new Bundle();
                        try {
                            gf gfVarJ0 = zg1VarA.f8751a.j0();
                            if (gfVarJ0 != null) {
                                try {
                                    bundle2.putString("sdk_version", gfVarJ0.toString());
                                } catch (qg1 unused) {
                                }
                            }
                            try {
                                gf gfVarJ = zg1VarA.f8751a.J();
                                if (gfVarJ != null) {
                                    try {
                                        bundle2.putString("adapter_version", gfVarJ.toString());
                                    } catch (qg1 unused2) {
                                    }
                                }
                                bundle.putBundle(str2, bundle2);
                            } catch (Throwable th) {
                                throw new qg1(th);
                            }
                        } catch (Throwable th2) {
                            throw new qg1(th2);
                        }
                    } catch (qg1 unused3) {
                    }
                }
                return new g41(bundle);
            }
        });
    }
}
