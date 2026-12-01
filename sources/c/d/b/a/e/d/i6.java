package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i6<T> implements s6<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e6 f9003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f7<?, ?> f9004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j4<?> f9006d;

    public i6(f7<?, ?> f7Var, j4<?> j4Var, e6 e6Var) {
        this.f9004b = f7Var;
        this.f9005c = j4Var.e(e6Var);
        this.f9006d = j4Var;
        this.f9003a = e6Var;
    }

    @Override // c.d.b.a.e.d.s6
    public final int a(T t) {
        int iHashCode = this.f9004b.e(t).hashCode();
        return this.f9005c ? (iHashCode * 53) + this.f9006d.b(t).hashCode() : iHashCode;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // c.d.b.a.e.d.s6
    public final int b(T t) {
        f7<?, ?> f7Var = this.f9004b;
        int i = f7Var.i(f7Var.e(t)) + 0;
        if (!this.f9005c) {
            return i;
        }
        n4<T> n4VarB = this.f9006d.b(t);
        int iK = 0;
        for (int i2 = 0; i2 < n4VarB.f9078a.e(); i2++) {
            iK += n4.k(n4VarB.f9078a.d(i2));
        }
        Iterator<T> it = n4VarB.f9078a.g().iterator();
        while (it.hasNext()) {
            iK += n4.k((Map.Entry) it.next());
        }
        return i + iK;
    }

    @Override // c.d.b.a.e.d.s6
    public final boolean c(T t) {
        return this.f9006d.b(t).m();
    }

    @Override // c.d.b.a.e.d.s6
    public final void d(T t) {
        this.f9004b.h(t);
        this.f9006d.g(t);
    }

    @Override // c.d.b.a.e.d.s6
    public final void e(T t, x7 x7Var) {
        Iterator itL = this.f9006d.b(t).l();
        while (itL.hasNext()) {
            Map.Entry entry = (Map.Entry) itL.next();
            p4 p4Var = (p4) entry.getKey();
            if (p4Var.b() != y7.MESSAGE || p4Var.e() || p4Var.c()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            ((g4) x7Var).c(p4Var.zza(), entry instanceof h5 ? ((h5) entry).f8996b.getValue().c() : entry.getValue());
        }
        f7<?, ?> f7Var = this.f9004b;
        f7Var.f(f7Var.e(t), x7Var);
    }

    @Override // c.d.b.a.e.d.s6
    public final boolean f(T t, T t2) {
        if (!this.f9004b.e(t).equals(this.f9004b.e(t2))) {
            return false;
        }
        if (this.f9005c) {
            return this.f9006d.b(t).equals(this.f9006d.b(t2));
        }
        return true;
    }

    @Override // c.d.b.a.e.d.s6
    public final void g(T t, T t2) {
        f7<?, ?> f7Var = this.f9004b;
        Class<?> cls = u6.f9199a;
        f7Var.d(t, f7Var.g(f7Var.e(t), f7Var.e(t2)));
        if (this.f9005c) {
            u6.i(this.f9006d, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095 A[EDGE_INSN: B:56:0x0095->B:34:0x0095 BREAK  A[LOOP:1: B:18:0x0050->B:61:0x0050], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.d.s6
    public final void h(T t, byte[] bArr, int i, int i2, s3 s3Var) throws e5 {
        u4 u4Var = (u4) t;
        e7 e7VarC = u4Var.zzb;
        if (e7VarC == e7.f) {
            e7VarC = e7.c();
            u4Var.zzb = e7VarC;
        }
        ((u4.d) t).r();
        u4.f fVar = null;
        while (i < i2) {
            int iN = wh1.n(bArr, i, s3Var);
            int i3 = s3Var.f9162a;
            if (i3 == 11) {
                int i4 = 0;
                t3 t3Var = null;
                while (iN < i2) {
                    iN = wh1.n(bArr, iN, s3Var);
                    int i5 = s3Var.f9162a;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iN = wh1.c(i5, bArr, iN, i2, s3Var);
                        } else {
                            iN = wh1.n(bArr, iN, s3Var);
                            i4 = s3Var.f9162a;
                            fVar = (u4.f) this.f9006d.c(s3Var.f9165d, this.f9003a, i4);
                        }
                    } else {
                        if (i6 == 3) {
                            if (fVar != null) {
                                p6 p6Var = p6.f9106c;
                                throw new NoSuchMethodError();
                            }
                            if (i7 == 2) {
                                iN = wh1.l1(bArr, iN, s3Var);
                                t3Var = (t3) s3Var.f9164c;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            iN = wh1.c(i5, bArr, iN, i2, s3Var);
                        }
                    }
                }
                if (t3Var != null) {
                    e7VarC.a((i4 << 3) | 2, t3Var);
                }
                i = iN;
            } else if ((i3 & 7) == 2) {
                fVar = (u4.f) this.f9006d.c(s3Var.f9165d, this.f9003a, i3 >>> 3);
                if (fVar != null) {
                    p6 p6Var2 = p6.f9106c;
                    throw new NoSuchMethodError();
                }
                i = wh1.e(i3, bArr, iN, i2, e7VarC, s3Var);
            } else {
                i = wh1.c(i3, bArr, iN, i2, s3Var);
            }
        }
        if (i != i2) {
            throw e5.d();
        }
    }

    @Override // c.d.b.a.e.d.s6
    public final T zza() {
        return (T) ((u4.b) this.f9003a.c()).i();
    }
}
