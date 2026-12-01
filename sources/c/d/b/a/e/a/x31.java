package c.d.b.a.e.a;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class x31 implements o81<y31> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o81<t81> f8296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg1 f8297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final am f8299d;

    public x31(j51<t81> j51Var, mg1 mg1Var, Context context, am amVar) {
        this.f8296a = j51Var;
        this.f8297b = mg1Var;
        this.f8298c = context;
        this.f8299d = amVar;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<y31> zza() {
        return hu0.t(this.f8296a.zza(), new tp1(this) { // from class: c.d.b.a.e.a.w31

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final x31 f8085a;

            {
                this.f8085a = this;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                String str;
                boolean z;
                String strJ;
                float f;
                int i;
                int i2;
                int i3;
                DisplayMetrics displayMetrics;
                x31 x31Var = this.f8085a;
                hs2 hs2Var = x31Var.f8297b.f6046e;
                hs2[] hs2VarArr = hs2Var.h;
                if (hs2VarArr != null) {
                    str = null;
                    boolean z2 = false;
                    boolean z3 = false;
                    z = false;
                    for (hs2 hs2Var2 : hs2VarArr) {
                        boolean z4 = hs2Var2.j;
                        if (!z4 && !z2) {
                            str = hs2Var2.f5073b;
                            z2 = true;
                        }
                        if (z4) {
                            if (z3) {
                                z3 = true;
                            } else {
                                z3 = true;
                                z = true;
                            }
                        }
                        if (z2 && z3) {
                            break;
                        }
                    }
                } else {
                    str = hs2Var.f5073b;
                    z = hs2Var.j;
                }
                Resources resources = x31Var.f8298c.getResources();
                if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                    strJ = null;
                    f = 0.0f;
                    i = 0;
                    i2 = 0;
                } else {
                    float f2 = displayMetrics.density;
                    int i4 = displayMetrics.widthPixels;
                    i2 = displayMetrics.heightPixels;
                    strJ = ((c.d.b.a.a.v.b.y0) x31Var.f8299d.e()).j();
                    i = i4;
                    f = f2;
                }
                StringBuilder sb = new StringBuilder();
                hs2[] hs2VarArr2 = hs2Var.h;
                if (hs2VarArr2 != null) {
                    boolean z5 = false;
                    for (hs2 hs2Var3 : hs2VarArr2) {
                        if (hs2Var3.j) {
                            z5 = true;
                        } else {
                            if (sb.length() != 0) {
                                sb.append("|");
                            }
                            int i5 = hs2Var3.f;
                            if (i5 == -1) {
                                i5 = f != 0.0f ? (int) (hs2Var3.g / f) : -1;
                            }
                            sb.append(i5);
                            sb.append("x");
                            int i6 = hs2Var3.f5074c;
                            if (i6 == -2) {
                                i6 = f != 0.0f ? (int) (hs2Var3.f5075d / f) : -2;
                            }
                            sb.append(i6);
                        }
                    }
                    if (z5) {
                        if (sb.length() != 0) {
                            i3 = 0;
                            sb.insert(0, "|");
                        } else {
                            i3 = 0;
                        }
                        sb.insert(i3, "320x50");
                    }
                }
                return new y31(hs2Var, str, z, sb.toString(), f, i, i2, strJ, x31Var.f8297b.p);
            }
        }, zm.f);
    }
}
