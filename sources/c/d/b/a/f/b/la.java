package c.d.b.a.f.b;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class la extends ia {
    public c.d.b.a.e.d.o0 g;
    public final /* synthetic */ fa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(fa faVar, String str, int i, c.d.b.a.e.d.o0 o0Var) {
        super(str, i);
        this.h = faVar;
        this.g = o0Var;
    }

    @Override // c.d.b.a.f.b.ia
    public final int a() {
        return this.g.t();
    }

    @Override // c.d.b.a.f.b.ia
    public final boolean g() {
        return true;
    }

    @Override // c.d.b.a.f.b.ia
    public final boolean h() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final boolean i(Long l, Long l2, c.d.b.a.e.d.i1 i1Var, boolean z) {
        u3 u3Var;
        String strY;
        String str;
        Object[] objArr = c.d.b.a.e.d.h9.a() && this.h.f9757a.g.t(this.f9488a, r.a0);
        boolean zW = this.g.w();
        boolean zX = this.g.x();
        boolean z2 = this.g.z();
        Object[] objArr2 = zW || zX || z2;
        Boolean boolC = null;
        Boolean boolE = null;
        boolC = null;
        if (z && objArr2 != true) {
            this.h.l().n.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f9489b), this.g.s() ? Integer.valueOf(this.g.t()) : null);
            return true;
        }
        c.d.b.a.e.d.m0 m0VarV = this.g.v();
        boolean zX2 = m0VarV.x();
        if (i1Var.E()) {
            if (m0VarV.u()) {
                boolE = ia.b(i1Var.F(), m0VarV.v());
                boolC = ia.c(boolE, zX2);
            } else {
                u3Var = this.h.l().i;
                strY = this.h.e().y(i1Var.A());
                str = "No number filter for long property. property";
                u3Var.b(str, strY);
            }
        } else if (!i1Var.G()) {
            if (i1Var.C()) {
                if (m0VarV.s()) {
                    boolE = ia.e(i1Var.D(), m0VarV.t(), this.h.l());
                } else if (!m0VarV.u()) {
                    u3Var = this.h.l().i;
                    strY = this.h.e().y(i1Var.A());
                    str = "No string or number filter defined. property";
                } else if (s9.P(i1Var.D())) {
                    boolE = ia.d(i1Var.D(), m0VarV.v());
                } else {
                    this.h.l().i.c("Invalid user property value for Numeric number filter. property, value", this.h.e().y(i1Var.A()), i1Var.D());
                }
                boolC = ia.c(boolE, zX2);
            } else {
                u3Var = this.h.l().i;
                strY = this.h.e().y(i1Var.A());
                str = "User property has no value, property";
            }
            u3Var.b(str, strY);
        } else if (m0VarV.u()) {
            double dH = i1Var.H();
            try {
                boolE = ia.f(new BigDecimal(dH), m0VarV.v(), Math.ulp(dH));
            } catch (NumberFormatException unused) {
            }
            boolC = ia.c(boolE, zX2);
        } else {
            u3Var = this.h.l().i;
            strY = this.h.e().y(i1Var.A());
            str = "No number filter for double property. property";
            u3Var.b(str, strY);
        }
        this.h.l().n.b("Property filter result", boolC == null ? "null" : boolC);
        if (boolC == null) {
            return false;
        }
        this.f9490c = Boolean.TRUE;
        if (z2 && !boolC.booleanValue()) {
            return true;
        }
        if (!z || this.g.w()) {
            this.f9491d = boolC;
        }
        if (boolC.booleanValue() && objArr2 != false && i1Var.v()) {
            long jW = i1Var.w();
            if (l != null) {
                jW = l.longValue();
            }
            if (objArr != false && this.g.w() && !this.g.x() && l2 != null) {
                jW = l2.longValue();
            }
            if (this.g.x()) {
                this.f = Long.valueOf(jW);
            } else {
                this.f9492e = Long.valueOf(jW);
            }
        }
        return true;
    }
}
