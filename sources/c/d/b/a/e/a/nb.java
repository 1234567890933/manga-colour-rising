package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class nb {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tm f6225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.d.b.a.a.v.b.t<ha> f6226e;
    public mb f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6222a = new Object();
    public int g = 1;

    public nb(Context context, tm tmVar, String str, c.d.b.a.a.v.b.t<ha> tVar, c.d.b.a.a.v.b.t<ha> tVar2) {
        this.f6224c = str;
        this.f6223b = context.getApplicationContext();
        this.f6225d = tmVar;
        this.f6226e = tVar2;
    }

    public final mb a(ga2 ga2Var) {
        final mb mbVar = new mb(this.f6226e);
        zm.f8795e.execute(new Runnable(this, mbVar) { // from class: c.d.b.a.e.a.ra

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final nb f7043b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final mb f7044c;

            {
                this.f7043b = this;
                this.f7044c = mbVar;
            }

            /* JADX WARN: Type inference failed for: r3v7, types: [T, c.d.b.a.e.a.f8, c.d.b.a.e.a.ya] */
            @Override // java.lang.Runnable
            public final void run() {
                nb nbVar = this.f7043b;
                mb mbVar2 = this.f7044c;
                Objects.requireNonNull(nbVar);
                try {
                    pa paVar = new pa(nbVar.f6223b, nbVar.f6225d);
                    ((pr) paVar.f6636b.L0()).i = new ts(new ua(nbVar, mbVar2, paVar)) { // from class: c.d.b.a.e.a.na

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final ua f6215a;

                        {
                            this.f6215a = uaVar;
                        }

                        @Override // c.d.b.a.e.a.ts
                        public final void a() {
                            ua uaVar = this.f6215a;
                            final nb nbVar2 = uaVar.f7649a;
                            final mb mbVar3 = uaVar.f7650b;
                            final ha haVar = uaVar.f7651c;
                            c.d.b.a.a.v.b.g1.i.postDelayed(new Runnable(nbVar2, mbVar3, haVar) { // from class: c.d.b.a.e.a.va

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final nb f7879b;

                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                public final mb f7880c;

                                /* JADX INFO: renamed from: d, reason: collision with root package name */
                                public final ha f7881d;

                                {
                                    this.f7879b = nbVar2;
                                    this.f7880c = mbVar3;
                                    this.f7881d = haVar;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    nb nbVar3 = this.f7879b;
                                    mb mbVar4 = this.f7880c;
                                    final ha haVar2 = this.f7881d;
                                    synchronized (nbVar3.f6222a) {
                                        if (mbVar4.c() != -1 && mbVar4.c() != 1) {
                                            mbVar4.b();
                                            zm.f8795e.execute(new Runnable(haVar2) { // from class: c.d.b.a.e.a.wa

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final ha f8116b;

                                                {
                                                    this.f8116b = haVar2;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.f8116b.i();
                                                }
                                            });
                                            b.v.c.w0("Could not receive loaded message in a timely manner. Rejecting.");
                                        }
                                    }
                                }
                            }, 10000L);
                        }
                    };
                    paVar.f6636b.G("/jsLoaded", new oa(paVar, new xa(nbVar, mbVar2, paVar)));
                    c.d.b.a.a.v.b.m0 m0Var = new c.d.b.a.a.v.b.m0();
                    ?? yaVar = new ya(nbVar, paVar, m0Var);
                    m0Var.f3091a = yaVar;
                    paVar.f6636b.G("/requestReload", new oa(paVar, yaVar));
                    if (nbVar.f6224c.endsWith(".js")) {
                        pa.a(new Runnable(paVar, String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", nbVar.f6224c)) { // from class: c.d.b.a.e.a.ja

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final pa f5348b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final String f5349c;

                            {
                                this.f5348b = paVar;
                                this.f5349c = str;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                pa paVar2 = this.f5348b;
                                paVar2.f6636b.loadData(this.f5349c, "text/html", "UTF-8");
                            }
                        });
                    } else if (nbVar.f6224c.startsWith("<html>")) {
                        pa.a(new Runnable(paVar, nbVar.f6224c) { // from class: c.d.b.a.e.a.ka

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final pa f5579b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final String f5580c;

                            {
                                this.f5579b = paVar;
                                this.f5580c = str;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                pa paVar2 = this.f5579b;
                                paVar2.f6636b.loadData(this.f5580c, "text/html", "UTF-8");
                            }
                        });
                    } else {
                        pa.a(new Runnable(paVar, nbVar.f6224c) { // from class: c.d.b.a.e.a.la

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final pa f5796b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final String f5797c;

                            {
                                this.f5796b = paVar;
                                this.f5797c = str;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                pa paVar2 = this.f5796b;
                                paVar2.f6636b.loadUrl(this.f5797c);
                            }
                        });
                    }
                    c.d.b.a.a.v.b.g1.i.postDelayed(new ab(nbVar, mbVar2, paVar), 60000L);
                } catch (Throwable th) {
                    b.v.c.p1("Error creating webview.", th);
                    am amVar = c.d.b.a.a.v.u.B.g;
                    ih.c(amVar.f3527e, amVar.f).a(th, "SdkJavascriptFactory.loadJavascriptEngine");
                    mbVar2.b();
                }
            }
        });
        mbVar.a(new cb(this, mbVar), new db(this, mbVar));
        return mbVar;
    }

    public final hb b(ga2 ga2Var) {
        synchronized (this.f6222a) {
            synchronized (this.f6222a) {
                mb mbVar = this.f;
                if (mbVar != null && this.g == 0) {
                    mbVar.a(new hn(this) { // from class: c.d.b.a.e.a.sa

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final nb f7237a;

                        {
                            this.f7237a = this;
                        }

                        @Override // c.d.b.a.e.a.hn
                        public final void a(Object obj) {
                            nb nbVar = this.f7237a;
                            Objects.requireNonNull(nbVar);
                            if (((ha) obj).h()) {
                                nbVar.g = 1;
                            }
                        }
                    }, ta.f7439a);
                }
            }
            mb mbVar2 = this.f;
            if (mbVar2 != null && mbVar2.c() != -1) {
                int i = this.g;
                if (i == 0) {
                    return this.f.d();
                }
                if (i != 1) {
                    return this.f.d();
                }
                this.g = 2;
                a(null);
                return this.f.d();
            }
            this.g = 2;
            mb mbVarA = a(null);
            this.f = mbVarA;
            return mbVarA.d();
        }
    }
}
