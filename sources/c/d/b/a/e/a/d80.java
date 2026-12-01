package c.d.b.a.e.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d80 extends q80<zc2> implements l7 {
    public d80(Set<la0<zc2>> set) {
        super(set);
    }

    @Override // c.d.b.a.e.a.l7
    public final synchronized void Z(final String str, final String str2) {
        K0(new p80(str, str2) { // from class: c.d.b.a.e.a.c80

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f3849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f3850b;

            {
                this.f3849a = str;
                this.f3850b = str2;
            }

            @Override // c.d.b.a.e.a.p80
            public final void a(Object obj) {
                ((zc2) obj).d(this.f3849a, this.f3850b);
            }
        });
    }
}
