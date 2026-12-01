package c.d.e.a0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public class j<T> implements t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Type f10502a;

    public j(g gVar, Type type) {
        this.f10502a = type;
    }

    @Override // c.d.e.a0.t
    public T a() {
        Type type = this.f10502a;
        if (!(type instanceof ParameterizedType)) {
            StringBuilder sbJ = c.a.a.a.a.j("Invalid EnumSet type: ");
            sbJ.append(this.f10502a.toString());
            throw new c.d.e.o(sbJ.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return (T) EnumSet.noneOf((Class) type2);
        }
        StringBuilder sbJ2 = c.a.a.a.a.j("Invalid EnumSet type: ");
        sbJ2.append(this.f10502a.toString());
        throw new c.d.e.o(sbJ2.toString());
    }
}
