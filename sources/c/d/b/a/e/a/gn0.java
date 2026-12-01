package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gn0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4819e;
    public final cn0 f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Map<String, String>> f4816b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4817c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4818d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f4815a = c.d.b.a.a.v.u.B.g.e();

    public gn0(String str, cn0 cn0Var) {
        this.f4819e = str;
        this.f = cn0Var;
    }

    public final synchronized void a(String str) {
        o2<Boolean> o2Var = w2.g1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (!((Boolean) ct2Var.f.a(w2.Z4)).booleanValue()) {
                Map<String, String> mapE = e();
                HashMap map = (HashMap) mapE;
                map.put("action", "adapter_init_started");
                map.put("ancn", str);
                this.f4816b.add(mapE);
            }
        }
    }

    public final synchronized void b(String str) {
        o2<Boolean> o2Var = w2.g1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (!((Boolean) ct2Var.f.a(w2.Z4)).booleanValue()) {
                Map<String, String> mapE = e();
                HashMap map = (HashMap) mapE;
                map.put("action", "adapter_init_finished");
                map.put("ancn", str);
                this.f4816b.add(mapE);
            }
        }
    }

    public final synchronized void c(String str, String str2) {
        o2<Boolean> o2Var = w2.g1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (!((Boolean) ct2Var.f.a(w2.Z4)).booleanValue()) {
                Map<String, String> mapE = e();
                HashMap map = (HashMap) mapE;
                map.put("action", "adapter_init_finished");
                map.put("ancn", str);
                map.put("rqe", str2);
                this.f4816b.add(mapE);
            }
        }
    }

    public final synchronized void d() {
        o2<Boolean> o2Var = w2.g1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (!((Boolean) ct2Var.f.a(w2.Z4)).booleanValue()) {
                if (this.f4817c) {
                    return;
                }
                Map<String, String> mapE = e();
                ((HashMap) mapE).put("action", "init_started");
                this.f4816b.add(mapE);
                this.f4817c = true;
            }
        }
    }

    public final Map<String, String> e() {
        cn0 cn0Var = this.f;
        Objects.requireNonNull(cn0Var);
        HashMap map = new HashMap(cn0Var.f4374a);
        map.put("tms", Long.toString(c.d.b.a.a.v.u.B.j.c(), 10));
        map.put("tid", this.f4815a.C() ? "" : this.f4819e);
        return map;
    }
}
