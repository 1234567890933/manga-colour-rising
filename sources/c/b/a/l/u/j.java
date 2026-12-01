package c.b.a.l.u;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<DataType> f2505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends c.b.a.l.q<DataType, ResourceType>> f2506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.w.h.e<ResourceType, Transcode> f2507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.i.i.c<List<Throwable>> f2508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2509e;

    public interface a<ResourceType> {
    }

    public j(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends c.b.a.l.q<DataType, ResourceType>> list, c.b.a.l.w.h.e<ResourceType, Transcode> eVar, b.i.i.c<List<Throwable>> cVar) {
        this.f2505a = cls;
        this.f2506b = list;
        this.f2507c = eVar;
        this.f2508d = cVar;
        StringBuilder sbJ = c.a.a.a.a.j("Failed DecodePath{");
        sbJ.append(cls.getSimpleName());
        sbJ.append("->");
        sbJ.append(cls2.getSimpleName());
        sbJ.append("->");
        sbJ.append(cls3.getSimpleName());
        sbJ.append("}");
        this.f2509e = sbJ.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public w<Transcode> a(c.b.a.l.t.e<DataType> eVar, int i, int i2, c.b.a.l.o oVar, a<ResourceType> aVar) {
        w<ResourceType> wVarA;
        c.b.a.l.s sVar;
        c.b.a.l.c cVarB;
        c.b.a.l.m eVar2;
        List<Throwable> listB = this.f2508d.b();
        Objects.requireNonNull(listB, "Argument must not be null");
        List<Throwable> list = listB;
        try {
            w<ResourceType> wVarB = b(eVar, i, i2, oVar, list);
            this.f2508d.a(list);
            i.b bVar = (i.b) aVar;
            i iVar = i.this;
            c.b.a.l.a aVar2 = bVar.f2489a;
            Objects.requireNonNull(iVar);
            Class<?> cls = wVarB.get().getClass();
            c.b.a.l.r rVarA = null;
            if (aVar2 != c.b.a.l.a.RESOURCE_DISK_CACHE) {
                c.b.a.l.s sVarF = iVar.f2485b.f(cls);
                sVar = sVarF;
                wVarA = sVarF.a(iVar.i, wVarB, iVar.m, iVar.n);
            } else {
                wVarA = wVarB;
                sVar = null;
            }
            if (!wVarB.equals(wVarA)) {
                wVarB.d();
            }
            boolean z = false;
            if (iVar.f2485b.f2482c.f2259b.f2270d.a(wVarA.c()) != null) {
                rVarA = iVar.f2485b.f2482c.f2259b.f2270d.a(wVarA.c());
                if (rVarA == null) {
                    throw new c.b.a.f.d(wVarA.c());
                }
                cVarB = rVarA.b(iVar.p);
            } else {
                cVarB = c.b.a.l.c.NONE;
            }
            c.b.a.l.r rVar = rVarA;
            h<R> hVar = iVar.f2485b;
            c.b.a.l.m mVar = iVar.y;
            List<c.b.a.l.v.n.a<?>> listC = hVar.c();
            int size = listC.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (listC.get(i3).f2616a.equals(mVar)) {
                    z = true;
                    break;
                }
            }
            Object obj = wVarA;
            if (iVar.o.d(!z, aVar2, cVarB)) {
                if (rVar == null) {
                    throw new c.b.a.f.d(wVarA.get().getClass());
                }
                int iOrdinal = cVarB.ordinal();
                if (iOrdinal == 0) {
                    eVar2 = new e(iVar.y, iVar.j);
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalArgumentException("Unknown strategy: " + cVarB);
                    }
                    eVar2 = new y(iVar.f2485b.f2482c.f2258a, iVar.y, iVar.j, iVar.m, iVar.n, sVar, cls, iVar.p);
                }
                v<Z> vVarA = v.a(wVarA);
                i.c<?> cVar = iVar.g;
                cVar.f2491a = eVar2;
                cVar.f2492b = rVar;
                cVar.f2493c = vVarA;
                obj = vVarA;
            }
            return this.f2507c.a(obj, oVar);
        } catch (Throwable th) {
            this.f2508d.a(list);
            throw th;
        }
    }

    public final w<ResourceType> b(c.b.a.l.t.e<DataType> eVar, int i, int i2, c.b.a.l.o oVar, List<Throwable> list) throws r {
        int size = this.f2506b.size();
        w<ResourceType> wVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            c.b.a.l.q<DataType, ResourceType> qVar = this.f2506b.get(i3);
            try {
                if (qVar.b(eVar.a(), oVar)) {
                    wVarA = qVar.a(eVar.a(), i, i2, oVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + qVar, e2);
                }
                list.add(e2);
            }
            if (wVarA != null) {
                break;
            }
        }
        if (wVarA != null) {
            return wVarA;
        }
        throw new r(this.f2509e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("DecodePath{ dataClass=");
        sbJ.append(this.f2505a);
        sbJ.append(", decoders=");
        sbJ.append(this.f2506b);
        sbJ.append(", transcoder=");
        sbJ.append(this.f2507c);
        sbJ.append('}');
        return sbJ.toString();
    }
}
