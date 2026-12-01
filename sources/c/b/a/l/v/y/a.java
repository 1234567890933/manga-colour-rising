package c.b.a.l.v.y;

import c.b.a.l.t.j;
import c.b.a.l.v.g;
import c.b.a.l.v.m;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a implements n<g, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b.a.l.n<Integer> f2655b = c.b.a.l.n.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<g, g> f2656a;

    /* JADX INFO: renamed from: c.b.a.l.v.y.a$a, reason: collision with other inner class name */
    public static class C0067a implements o<g, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m<g, g> f2657a = new m<>(500);

        @Override // c.b.a.l.v.o
        public n<g, InputStream> b(r rVar) {
            return new a(this.f2657a);
        }
    }

    public a(m<g, g> mVar) {
        this.f2656a = mVar;
    }

    @Override // c.b.a.l.v.n
    public n.a<InputStream> a(g gVar, int i, int i2, c.b.a.l.o oVar) {
        g gVar2 = gVar;
        m<g, g> mVar = this.f2656a;
        if (mVar != null) {
            m.b<g> bVarA = m.b.a(gVar2, 0, 0);
            g gVarA = mVar.f2611a.a(bVarA);
            Queue<m.b<?>> queue = m.b.f2612d;
            synchronized (queue) {
                queue.offer(bVarA);
            }
            g gVar3 = gVarA;
            if (gVar3 == null) {
                m<g, g> mVar2 = this.f2656a;
                Objects.requireNonNull(mVar2);
                mVar2.f2611a.d(m.b.a(gVar2, 0, 0), gVar2);
            } else {
                gVar2 = gVar3;
            }
        }
        return new n.a<>(gVar2, new j(gVar2, ((Integer) oVar.c(f2655b)).intValue()));
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(g gVar) {
        return true;
    }
}
