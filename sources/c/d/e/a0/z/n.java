package c.d.e.a0.z;

import c.d.e.x;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
public final class n<T> extends x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.e.i f10570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x<T> f10571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f10572c;

    public n(c.d.e.i iVar, x<T> xVar, Type type) {
        this.f10570a = iVar;
        this.f10571b = xVar;
        this.f10572c = type;
    }

    @Override // c.d.e.x
    public T a(c.d.e.c0.a aVar) {
        return this.f10571b.a(aVar);
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, T t) {
        x<T> xVarC = this.f10571b;
        Type type = this.f10572c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f10572c) {
            xVarC = this.f10570a.c(new c.d.e.b0.a<>(type));
            if (xVarC instanceof j.a) {
                x<T> xVar = this.f10571b;
                if (!(xVar instanceof j.a)) {
                    xVarC = xVar;
                }
            }
        }
        xVarC.b(cVar, t);
    }
}
