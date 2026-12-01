package c.d.b.a.e.a;

import c.d.b.a.e.a.n81;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j51<S extends n81> implements o81<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<i51<S>> f5325a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.b.k.b f5326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o81<S> f5327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5328d;

    public j51(o81<S> o81Var, long j, c.d.b.a.b.k.b bVar) {
        this.f5326b = bVar;
        this.f5327c = o81Var;
        this.f5328d = j;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // c.d.b.a.e.a.o81
    public final ct1<S> zza() {
        i51<S> i51Var = this.f5325a.get();
        if (i51Var == null) {
            i51Var = new i51<>(this.f5327c.zza(), this.f5328d, this.f5326b);
            this.f5325a.set(i51Var);
        } else {
            if (i51Var.f5126b < i51Var.f5127c.c()) {
                i51Var = new i51<>(this.f5327c.zza(), this.f5328d, this.f5326b);
                this.f5325a.set(i51Var);
            }
        }
        return i51Var.f5125a;
    }
}
