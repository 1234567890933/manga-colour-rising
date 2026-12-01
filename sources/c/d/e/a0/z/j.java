package c.d.e.a0.z;

import c.d.e.a0.t;
import c.d.e.v;
import c.d.e.x;
import c.d.e.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.e.a0.g f10552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.e.d f10553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.e.a0.o f10554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f10555e;
    public final c.d.e.a0.a0.b f = c.d.e.a0.a0.b.f10488a;

    public static final class a<T> extends x<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t<T> f10556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, b> f10557b;

        public a(t<T> tVar, Map<String, b> map) {
            this.f10556a = tVar;
            this.f10557b = map;
        }

        @Override // c.d.e.x
        public T a(c.d.e.c0.a aVar) throws IOException {
            if (aVar.x() == c.d.e.c0.b.NULL) {
                aVar.t();
                return null;
            }
            T tA = this.f10556a.a();
            try {
                aVar.c();
                while (aVar.k()) {
                    b bVar = this.f10557b.get(aVar.r());
                    if (bVar == null || !bVar.f10560c) {
                        aVar.C();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                aVar.h();
                return tA;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (IllegalStateException e3) {
                throw new v(e3);
            }
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.k();
                return;
            }
            cVar.d();
            try {
                for (b bVar : this.f10557b.values()) {
                    if (bVar.c(t)) {
                        cVar.i(bVar.f10558a);
                        bVar.b(cVar, t);
                    }
                }
                cVar.h();
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10560c;

        public b(String str, boolean z, boolean z2) {
            this.f10558a = str;
            this.f10559b = z;
            this.f10560c = z2;
        }

        public abstract void a(c.d.e.c0.a aVar, Object obj);

        public abstract void b(c.d.e.c0.c cVar, Object obj);

        public abstract boolean c(Object obj);
    }

    public j(c.d.e.a0.g gVar, c.d.e.d dVar, c.d.e.a0.o oVar, d dVar2) {
        this.f10552b = gVar;
        this.f10553c = dVar;
        this.f10554d = oVar;
        this.f10555e = dVar2;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // c.d.e.y
    public <T> c.d.e.x<T> a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r35v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public boolean b(Field field, boolean z) {
        boolean z2;
        c.d.e.a0.o oVar = this.f10554d;
        Class<?> type = field.getType();
        if (oVar.c(type) || oVar.b(type, z)) {
            return false;
        }
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || oVar.c(field.getType())) {
            z2 = true;
        } else {
            List<c.d.e.a> list = z ? oVar.f10504b : oVar.f10505c;
            if (!list.isEmpty()) {
                c.d.e.b bVar = new c.d.e.b(field);
                Iterator<c.d.e.a> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().b(bVar)) {
                            z2 = true;
                        }
                    }
                }
            }
            z2 = false;
        }
        return !z2;
    }
}
