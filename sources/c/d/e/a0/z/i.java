package c.d.e.a0.z;

import c.d.e.x;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class i extends j.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Field f10550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f10551e;
    public final /* synthetic */ x f;
    public final /* synthetic */ c.d.e.i g;
    public final /* synthetic */ c.d.e.b0.a h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, boolean z, boolean z2, Field field, boolean z3, x xVar, c.d.e.i iVar, c.d.e.b0.a aVar, boolean z4) {
        super(str, z, z2);
        this.f10550d = field;
        this.f10551e = z3;
        this.f = xVar;
        this.g = iVar;
        this.h = aVar;
        this.i = z4;
    }

    @Override // c.d.e.a0.z.j.b
    public void a(c.d.e.c0.a aVar, Object obj) throws IllegalAccessException {
        Object objA = this.f.a(aVar);
        if (objA == null && this.i) {
            return;
        }
        this.f10550d.set(obj, objA);
    }

    @Override // c.d.e.a0.z.j.b
    public void b(c.d.e.c0.c cVar, Object obj) throws IllegalAccessException {
        (this.f10551e ? this.f : new n(this.g, this.f, this.h.f10595b)).b(cVar, this.f10550d.get(obj));
    }

    @Override // c.d.e.a0.z.j.b
    public boolean c(Object obj) {
        return this.f10559b && this.f10550d.get(obj) != obj;
    }
}
