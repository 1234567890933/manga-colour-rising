package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class r8 implements o8 {
    public static final l2<Long> A;
    public static final l2<Long> B;
    public static final l2<Long> C;
    public static final l2<Long> D;
    public static final l2<Long> E;
    public static final l2<String> F;
    public static final l2<Long> G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Long> f9148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Long> f9149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<String> f9150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l2<String> f9151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l2<Long> f9152e;
    public static final l2<Long> f;
    public static final l2<Long> g;
    public static final l2<Long> h;
    public static final l2<Long> i;
    public static final l2<Long> j;
    public static final l2<Long> k;
    public static final l2<Long> l;
    public static final l2<Long> m;
    public static final l2<Long> n;
    public static final l2<Long> o;
    public static final l2<Long> p;
    public static final l2<Long> q;
    public static final l2<Long> r;
    public static final l2<Long> s;
    public static final l2<Long> t;
    public static final l2<Long> u;
    public static final l2<Long> v;
    public static final l2<Long> w;
    public static final l2<Long> x;
    public static final l2<Long> y;
    public static final l2<Long> z;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9148a = q2Var.a("measurement.ad_id_cache_time", 10000L);
        f9149b = q2Var.a("measurement.config.cache_time", 86400000L);
        q2Var.b("measurement.log_tag", "FA");
        f9150c = q2Var.b("measurement.config.url_authority", "app-measurement.com");
        f9151d = q2Var.b("measurement.config.url_scheme", "https");
        f9152e = q2Var.a("measurement.upload.debug_upload_interval", 1000L);
        f = q2Var.a("measurement.lifetimevalue.max_currency_tracked", 4L);
        g = q2Var.a("measurement.store.max_stored_events_per_app", 100000L);
        h = q2Var.a("measurement.experiment.max_ids", 50L);
        i = q2Var.a("measurement.audience.filter_result_max_count", 200L);
        j = q2Var.a("measurement.alarm_manager.minimum_interval", 60000L);
        k = q2Var.a("measurement.upload.minimum_delay", 500L);
        l = q2Var.a("measurement.monitoring.sample_period_millis", 86400000L);
        m = q2Var.a("measurement.upload.realtime_upload_interval", 10000L);
        n = q2Var.a("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        q2Var.a("measurement.config.cache_time.service", 3600000L);
        o = q2Var.a("measurement.service_client.idle_disconnect_millis", 5000L);
        q2Var.b("measurement.log_tag.service", "FA-SVC");
        p = q2Var.a("measurement.upload.stale_data_deletion_interval", 86400000L);
        q = q2Var.a("measurement.upload.backoff_period", 43200000L);
        r = q2Var.a("measurement.upload.initial_upload_delay_time", 15000L);
        s = q2Var.a("measurement.upload.interval", 3600000L);
        t = q2Var.a("measurement.upload.max_bundle_size", 65536L);
        u = q2Var.a("measurement.upload.max_bundles", 100L);
        v = q2Var.a("measurement.upload.max_conversions_per_day", 500L);
        w = q2Var.a("measurement.upload.max_error_events_per_day", 1000L);
        x = q2Var.a("measurement.upload.max_events_per_bundle", 1000L);
        y = q2Var.a("measurement.upload.max_events_per_day", 100000L);
        z = q2Var.a("measurement.upload.max_public_events_per_day", 50000L);
        A = q2Var.a("measurement.upload.max_queue_time", 2419200000L);
        B = q2Var.a("measurement.upload.max_realtime_events_per_day", 10L);
        C = q2Var.a("measurement.upload.max_batch_size", 65536L);
        D = q2Var.a("measurement.upload.retry_count", 6L);
        E = q2Var.a("measurement.upload.retry_time", 1800000L);
        F = q2Var.b("measurement.upload.url", "https://app-measurement.com/a");
        G = q2Var.a("measurement.upload.window_interval", 3600000L);
    }

    @Override // c.d.b.a.e.d.o8
    public final long A() {
        return w.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long B() {
        return E.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long C() {
        return A.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long D() {
        return B.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final String E() {
        return F.d();
    }

    @Override // c.d.b.a.e.d.o8
    public final long P() {
        return x.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long a() {
        return f9149b.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final String b() {
        return f9150c.d();
    }

    @Override // c.d.b.a.e.d.o8
    public final long c() {
        return f9152e.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long d() {
        return f.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final String e() {
        return f9151d.d();
    }

    @Override // c.d.b.a.e.d.o8
    public final long f() {
        return h.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long g() {
        return g.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long h() {
        return j.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long i() {
        return i.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long j() {
        return k.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long k() {
        return l.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long l() {
        return q.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long m() {
        return m.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long n() {
        return p.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long o() {
        return t.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long p() {
        return n.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long q() {
        return u.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long r() {
        return s.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long s() {
        return y.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long t() {
        return C.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long u() {
        return o.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long v() {
        return z.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long w() {
        return G.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long x() {
        return D.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long y() {
        return v.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long z() {
        return r.d().longValue();
    }

    @Override // c.d.b.a.e.d.o8
    public final long zza() {
        return f9148a.d().longValue();
    }
}
