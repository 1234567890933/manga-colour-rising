package c.d.e.a0.z;

import c.d.e.x;
import c.d.e.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h extends x<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f10548b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.e.i f10549a;

    public class a implements y {
        @Override // c.d.e.y
        public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
            if (aVar.f10594a == Object.class) {
                return new h(iVar);
            }
            return null;
        }
    }

    public h(c.d.e.i iVar) {
        this.f10549a = iVar;
    }

    @Override // c.d.e.x
    public Object a(c.d.e.c0.a aVar) {
        int iOrdinal = aVar.x().ordinal();
        if (iOrdinal == 0) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.k()) {
                arrayList.add(a(aVar));
            }
            aVar.g();
            return arrayList;
        }
        if (iOrdinal == 2) {
            c.d.e.a0.s sVar = new c.d.e.a0.s();
            aVar.c();
            while (aVar.k()) {
                sVar.put(aVar.r(), a(aVar));
            }
            aVar.h();
            return sVar;
        }
        if (iOrdinal == 5) {
            return aVar.v();
        }
        if (iOrdinal == 6) {
            return Double.valueOf(aVar.o());
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(aVar.n());
        }
        if (iOrdinal != 8) {
            throw new IllegalStateException();
        }
        aVar.t();
        return null;
    }

    @Override // c.d.e.x
    public void b(c.d.e.c0.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.k();
            return;
        }
        c.d.e.i iVar = this.f10549a;
        Class<?> cls = obj.getClass();
        Objects.requireNonNull(iVar);
        x xVarC = iVar.c(new c.d.e.b0.a(cls));
        if (!(xVarC instanceof h)) {
            xVarC.b(cVar, obj);
        } else {
            cVar.d();
            cVar.h();
        }
    }
}
