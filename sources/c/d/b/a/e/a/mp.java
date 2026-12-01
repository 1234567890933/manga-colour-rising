package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class mp implements jj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vj2<jj2> f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jj2 f6113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wp f6114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6115e;
    public final int f;
    public InputStream h;
    public boolean i;
    public Uri j;
    public volatile jn2 k;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public long p = 0;
    public final AtomicLong r = new AtomicLong(-1);
    public ct1<Long> q = null;
    public final boolean g = ((Boolean) ct2.j.f.a(w2.d1)).booleanValue();

    public mp(Context context, jj2 jj2Var, String str, int i, vj2<jj2> vj2Var, wp wpVar) {
        this.f6112b = context;
        this.f6113c = jj2Var;
        this.f6111a = vj2Var;
        this.f6114d = wpVar;
        this.f6115e = str;
        this.f = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [c.d.b.a.e.a.dn, c.d.b.a.e.a.nn2] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v30, types: [long] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [c.d.b.a.e.a.wp] */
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
    @Override // c.d.b.a.e.a.jj2
    public final long a(lj2 lj2Var) throws Throwable {
        gn2 gn2VarB;
        vj2<jj2> vj2Var;
        boolean z;
        boolean z2;
        long jC;
        StringBuilder sb;
        vj2<jj2> vj2Var2;
        vj2<jj2> vj2Var3;
        lj2 lj2Var2 = lj2Var;
        if (this.i) {
            throw new IOException("Attempt to open an already open CacheDataSource.");
        }
        ?? r2 = 1;
        this.i = true;
        this.j = lj2Var2.f5870a;
        if (!this.g && (vj2Var3 = this.f6111a) != null) {
            ((yp) vj2Var3).e(this, lj2Var2);
        }
        this.k = jn2.t(lj2Var2.f5870a);
        o2<Boolean> o2Var = w2.f2;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (this.k != null) {
                this.k.i = lj2Var2.f5872c;
                this.k.j = wh1.F(this.f6115e);
                this.k.k = this.f;
                gn2VarB = c.d.b.a.a.v.u.B.i.b(this.k);
            } else {
                gn2VarB = null;
            }
            if (gn2VarB != null && gn2VarB.zza()) {
                this.l = gn2VarB.u();
                this.n = gn2VarB.x();
                this.o = gn2VarB.v();
                this.p = gn2VarB.w();
                this.m = true;
                if (!f()) {
                    this.h = gn2VarB.t();
                    if (!this.g || (vj2Var = this.f6111a) == null) {
                        return -1L;
                    }
                    ((yp) vj2Var).e(this, lj2Var2);
                    return -1L;
                }
            }
        } else if (this.k != null) {
            this.k.i = lj2Var2.f5872c;
            this.k.j = wh1.F(this.f6115e);
            this.k.k = this.f;
            ?? LongValue = ((Long) ct2Var.f.a(this.k.h ? w2.h2 : w2.g2)).longValue();
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            long jC2 = uVar.j.c();
            vn2 vn2Var = uVar.w;
            Context context = this.f6112b;
            jn2 jn2Var = this.k;
            un2 un2Var = new un2(context);
            ?? nn2Var = new nn2(un2Var);
            rn2 rn2Var = new rn2(un2Var, jn2Var, nn2Var);
            tn2 tn2Var = new tn2(un2Var, nn2Var);
            synchronized (un2Var.f7752d) {
                in2 in2Var = new in2(un2Var.f7751c, uVar.q.a(), rn2Var, tn2Var);
                un2Var.f7749a = in2Var;
                in2Var.a();
            }
            try {
                try {
                    wn2 wn2Var = (wn2) nn2Var.get(LongValue, TimeUnit.MILLISECONDS);
                    try {
                        this.l = wn2Var.f8197b;
                        this.n = wn2Var.f8198c;
                        this.o = wn2Var.f8200e;
                        this.p = wn2Var.f8199d;
                        if (!f()) {
                            this.h = wn2Var.f8196a;
                            if (this.g && (vj2Var2 = this.f6111a) != null) {
                                ((yp) vj2Var2).e(this, lj2Var2);
                            }
                            long jC3 = uVar.j.c() - jC2;
                            this.f6114d.a(true, jC3);
                            this.m = true;
                            StringBuilder sb2 = new StringBuilder(44);
                            sb2.append("Cache connection took ");
                            sb2.append(jC3);
                            sb2.append("ms");
                            b.v.c.w0(sb2.toString());
                            return -1L;
                        }
                        long jC4 = uVar.j.c() - jC2;
                        this.f6114d.a(true, jC4);
                        this.m = true;
                        sb = new StringBuilder(44);
                        sb.append("Cache connection took ");
                        sb.append(jC4);
                    } catch (InterruptedException unused) {
                        z2 = true;
                        nn2Var.cancel(true);
                        Thread.currentThread().interrupt();
                        jC = c.d.b.a.a.v.u.B.j.c() - jC2;
                        this.f6114d.a(z2, jC);
                        this.m = z2;
                        sb = new StringBuilder(44);
                        LongValue = "Cache connection took ";
                        sb.append("Cache connection took ");
                        sb.append(jC);
                    } catch (ExecutionException | TimeoutException unused2) {
                        z = true;
                        nn2Var.cancel(true);
                        jC = c.d.b.a.a.v.u.B.j.c() - jC2;
                        this.f6114d.a(z, jC);
                        this.m = z;
                        sb = new StringBuilder(44);
                        LongValue = "Cache connection took ";
                        sb.append("Cache connection took ");
                        sb.append(jC);
                    } catch (Throwable th) {
                        th = th;
                        long jC5 = c.d.b.a.a.v.u.B.j.c() - jC2;
                        this.f6114d.a(r2, jC5);
                        this.m = r2;
                        StringBuilder sb3 = new StringBuilder(44);
                        sb3.append("Cache connection took ");
                        sb3.append(jC5);
                        sb3.append("ms");
                        b.v.c.w0(sb3.toString());
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r2 = LongValue;
                }
            } catch (InterruptedException unused3) {
                z2 = false;
            } catch (ExecutionException | TimeoutException unused4) {
                z = false;
            } catch (Throwable th3) {
                th = th3;
                r2 = 0;
            }
            sb.append("ms");
            b.v.c.w0(sb.toString());
        }
        this.m = false;
        if (this.k != null) {
            lj2Var2 = new lj2(Uri.parse(this.k.f5450b), null, lj2Var2.f5871b, lj2Var2.f5872c, lj2Var2.f5873d);
        }
        return this.f6113c.a(lj2Var2);
    }

    @Override // c.d.b.a.e.a.jj2
    public final Uri b() {
        return this.j;
    }

    @Override // c.d.b.a.e.a.jj2
    public final int d(byte[] bArr, int i, int i2) throws IOException {
        vj2<jj2> vj2Var;
        if (!this.i) {
            throw new IOException("Attempt to read closed CacheDataSource.");
        }
        InputStream inputStream = this.h;
        int iD = inputStream != null ? inputStream.read(bArr, i, i2) : this.f6113c.d(bArr, i, i2);
        if ((!this.g || this.h != null) && (vj2Var = this.f6111a) != null) {
            ((yp) vj2Var).j(iD);
        }
        return iD;
    }

    @Override // c.d.b.a.e.a.jj2
    public final void e() throws IOException {
        if (!this.i) {
            throw new IOException("Attempt to close an already closed CacheDataSource.");
        }
        this.i = false;
        this.j = null;
        InputStream inputStream = this.h;
        if (inputStream == null) {
            this.f6113c.e();
        } else {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            this.h = null;
        }
    }

    public final boolean f() {
        if (!this.g) {
            return false;
        }
        o2<Boolean> o2Var = w2.i2;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue() || this.n) {
            return ((Boolean) ct2Var.f.a(w2.j2)).booleanValue() && !this.o;
        }
        return true;
    }
}
