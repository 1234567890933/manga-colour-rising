package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class cy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mk1 f4002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xm0 f4003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hg1 f4004c;

    public cy(xm0 xm0Var, hg1 hg1Var, mk1 mk1Var) {
        this.f4002a = mk1Var;
        this.f4003b = xm0Var;
        this.f4004c = hg1Var;
    }

    public static String b(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return "h";
        }
        if (i2 == 1) {
            return "bb";
        }
        if (i2 == 2) {
            return "cc";
        }
        if (i2 != 3) {
            return i2 != 4 ? "u" : "ac";
        }
        return "cb";
    }

    public final void a(long j, int i) {
        if (((Boolean) ct2.j.f.a(w2.Z4)).booleanValue()) {
            mk1 mk1Var = this.f4002a;
            lk1 lk1VarA = lk1.a("ad_closed");
            lk1VarA.e(this.f4004c.f4989b.f4770b);
            lk1VarA.f5877a.put("show_time", String.valueOf(j));
            lk1VarA.f5877a.put("ad_format", "app_open_ad");
            lk1VarA.f5877a.put("acr", b(i));
            mk1Var.b(lk1VarA);
            return;
        }
        wm0 wm0VarA = this.f4003b.a();
        wm0VarA.a(this.f4004c.f4989b.f4770b);
        wm0VarA.f8189a.put("action", "ad_closed");
        wm0VarA.f8189a.put("show_time", String.valueOf(j));
        wm0VarA.f8189a.put("ad_format", "app_open_ad");
        wm0VarA.f8189a.put("acr", b(i));
        wm0VarA.b();
    }
}
