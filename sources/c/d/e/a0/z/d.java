package c.d.e.a0.z;

import c.d.e.u;
import c.d.e.w;
import c.d.e.x;
import c.d.e.y;

/* JADX INFO: loaded from: classes.dex */
public final class d implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.a0.g f10541b;

    public d(c.d.e.a0.g gVar) {
        this.f10541b = gVar;
    }

    @Override // c.d.e.y
    public <T> x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        c.d.e.z.a aVar2 = (c.d.e.z.a) aVar.f10594a.getAnnotation(c.d.e.z.a.class);
        if (aVar2 == null) {
            return null;
        }
        return (x<T>) b(this.f10541b, iVar, aVar, aVar2);
    }

    public x<?> b(c.d.e.a0.g gVar, c.d.e.i iVar, c.d.e.b0.a<?> aVar, c.d.e.z.a aVar2) {
        x<?> mVar;
        Object objA = gVar.a(new c.d.e.b0.a(aVar2.value())).a();
        if (objA instanceof x) {
            mVar = (x) objA;
        } else if (objA instanceof y) {
            mVar = ((y) objA).a(iVar, aVar);
        } else {
            boolean z = objA instanceof u;
            if (!z && !(objA instanceof c.d.e.m)) {
                StringBuilder sbJ = c.a.a.a.a.j("Invalid attempt to bind an instance of ");
                sbJ.append(objA.getClass().getName());
                sbJ.append(" as a @JsonAdapter for ");
                sbJ.append(aVar.toString());
                sbJ.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(sbJ.toString());
            }
            mVar = new m<>(z ? (u) objA : null, objA instanceof c.d.e.m ? (c.d.e.m) objA : null, iVar, aVar, null);
        }
        return (mVar == null || !aVar2.nullSafe()) ? mVar : new w(mVar);
    }
}
