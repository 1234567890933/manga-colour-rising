package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends uc2 implements j {
    public i() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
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
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        AdT adt;
        if (i == 1) {
            as2 as2Var = (as2) this;
            c.d.b.a.a.w.b<AdT> bVar = as2Var.f3572b;
            if (bVar != 0 && (adt = as2Var.f3573c) != 0) {
                bVar.b(adt);
            }
        } else {
            if (i != 2) {
                return false;
            }
            xr2 xr2Var = (xr2) vc2.a(parcel, xr2.CREATOR);
            c.d.b.a.a.w.b<AdT> bVar2 = ((as2) this).f3572b;
            if (bVar2 != 0) {
                bVar2.a(xr2Var.u());
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
