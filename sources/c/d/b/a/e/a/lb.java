package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class lb implements hn<ha> {
    public lb(mb mbVar) {
    }

    @Override // c.d.b.a.e.a.hn
    public final /* bridge */ /* synthetic */ void a(ha haVar) {
        final ha haVar2 = haVar;
        zm.f8795e.execute(new Runnable(this, haVar2) { // from class: c.d.b.a.e.a.kb

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ha f5585b;

            {
                this.f5585b = haVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ha haVar3 = this.f5585b;
                haVar3.x0("/result", e8.p);
                haVar3.i();
            }
        });
    }
}
