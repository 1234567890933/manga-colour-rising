package c.d.b.a.e.a;

import android.os.Parcelable;
import android.util.Log;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Stack;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class og2 implements jf2, pf2 {
    public static final int p = hk2.g("qt  ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6480e;
    public int f;
    public long g;
    public int h;
    public dk2 i;
    public int j;
    public int k;
    public yh2 l;
    public ng2[] m;
    public long n;
    public boolean o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dk2 f6478c = new dk2(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Stack<zf2> f6479d = new Stack<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dk2 f6476a = new dk2(ak2.f3511a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dk2 f6477b = new dk2(4);

    @Override // c.d.b.a.e.a.pf2
    public final long a() {
        return this.n;
    }

    @Override // c.d.b.a.e.a.jf2
    public final void b(long j, long j2) {
        this.f6479d.clear();
        this.h = 0;
        this.j = 0;
        this.k = 0;
        if (j == 0) {
            g();
            return;
        }
        ng2[] ng2VarArr = this.m;
        if (ng2VarArr != null) {
            for (ng2 ng2Var : ng2VarArr) {
                tg2 tg2Var = ng2Var.f6260b;
                int iA = tg2Var.a(j2);
                if (iA == -1) {
                    iA = tg2Var.b(j2);
                }
                ng2Var.f6262d = iA;
            }
        }
    }

    @Override // c.d.b.a.e.a.jf2
    public final void c(yh2 yh2Var) {
        this.l = yh2Var;
    }

    @Override // c.d.b.a.e.a.jf2
    public final boolean d(if2 if2Var) {
        return pg2.a(if2Var, false);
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
    @Override // c.d.b.a.e.a.jf2
    public final int e(if2 if2Var, mf2 mf2Var) throws InterruptedException, qd2, EOFException {
        ng2[] ng2VarArr;
        boolean z;
        boolean z2;
        while (true) {
            int i = this.f6480e;
            if (i == 0) {
                if (this.h == 0) {
                    if (!if2Var.a(this.f6478c.f4128a, 0, 8, true)) {
                        return -1;
                    }
                    this.h = 8;
                    this.f6478c.f(0);
                    this.g = this.f6478c.k();
                    this.f = this.f6478c.l();
                }
                if (this.g == 1) {
                    if2Var.a(this.f6478c.f4128a, 8, 8, false);
                    this.h += 8;
                    this.g = this.f6478c.o();
                }
                int i2 = this.f;
                if (i2 == bg2.C || i2 == bg2.E || i2 == bg2.F || i2 == bg2.G || i2 == bg2.H || i2 == bg2.Q) {
                    long j = (if2Var.f5175c + this.g) - ((long) this.h);
                    this.f6479d.add(new zf2(this.f, j));
                    if (this.g == this.h) {
                        h(j);
                    } else {
                        g();
                    }
                } else {
                    if (i2 == bg2.S || i2 == bg2.D || i2 == bg2.T || i2 == bg2.U || i2 == bg2.m0 || i2 == bg2.n0 || i2 == bg2.o0 || i2 == bg2.R || i2 == bg2.p0 || i2 == bg2.q0 || i2 == bg2.r0 || i2 == bg2.s0 || i2 == bg2.t0 || i2 == bg2.P || i2 == bg2.f3710b || i2 == bg2.A0) {
                        wh1.h1(this.h == 8);
                        wh1.h1(this.g <= 2147483647L);
                        dk2 dk2Var = new dk2((int) this.g);
                        this.i = dk2Var;
                        System.arraycopy(this.f6478c.f4128a, 0, dk2Var.f4128a, 0, 8);
                    } else {
                        this.i = null;
                    }
                    this.f6480e = 1;
                }
            } else {
                if (i != 1) {
                    long j2 = Long.MAX_VALUE;
                    int i3 = -1;
                    int i4 = 0;
                    while (true) {
                        ng2VarArr = this.m;
                        if (i4 >= ng2VarArr.length) {
                            break;
                        }
                        ng2 ng2Var = ng2VarArr[i4];
                        int i5 = ng2Var.f6262d;
                        tg2 tg2Var = ng2Var.f6260b;
                        if (i5 != tg2Var.f7484a) {
                            long j3 = tg2Var.f7485b[i5];
                            if (j3 < j2) {
                                i3 = i4;
                                j2 = j3;
                            }
                        }
                        i4++;
                    }
                    if (i3 == -1) {
                        return -1;
                    }
                    ng2 ng2Var2 = ng2VarArr[i3];
                    ni2 ni2Var = ng2Var2.f6261c;
                    int i6 = ng2Var2.f6262d;
                    tg2 tg2Var2 = ng2Var2.f6260b;
                    long j4 = tg2Var2.f7485b[i6];
                    int i7 = tg2Var2.f7486c[i6];
                    if (ng2Var2.f6259a.g == 1) {
                        j4 += 8;
                        i7 -= 8;
                    }
                    long j5 = (j4 - if2Var.f5175c) + ((long) this.j);
                    if (j5 < 0 || j5 >= 262144) {
                        mf2Var.f6040a = j4;
                        return 1;
                    }
                    int i8 = (int) j5;
                    boolean z3 = false;
                    if2Var.b(i8, false);
                    int i9 = ng2Var2.f6259a.k;
                    if (i9 == 0) {
                        while (true) {
                            int i10 = this.j;
                            if (i10 >= i7) {
                                break;
                            }
                            int iD = ni2Var.d(if2Var, i7 - i10, false);
                            this.j += iD;
                            this.k -= iD;
                        }
                    } else {
                        byte[] bArr = this.f6477b.f4128a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i11 = 4 - i9;
                        while (this.j < i7) {
                            int i12 = this.k;
                            if (i12 == 0) {
                                if2Var.a(this.f6477b.f4128a, i11, i9, z3);
                                this.f6477b.f(z3 ? 1 : 0);
                                this.k = this.f6477b.n();
                                this.f6476a.f(z3 ? 1 : 0);
                                ni2Var.b(this.f6476a, 4);
                                this.j += 4;
                                i7 += i11;
                            } else {
                                int iD2 = ni2Var.d(if2Var, i12, z3);
                                this.j += iD2;
                                this.k -= iD2;
                                z3 = false;
                            }
                        }
                    }
                    int i13 = i7;
                    tg2 tg2Var3 = ng2Var2.f6260b;
                    ni2Var.c(tg2Var3.f7488e[i6], tg2Var3.f[i6], i13, null);
                    ng2Var2.f6262d++;
                    this.j = 0;
                    this.k = 0;
                    return 0;
                }
                long j6 = this.g;
                int i14 = this.h;
                long j7 = j6 - ((long) i14);
                long j8 = if2Var.f5175c + j7;
                dk2 dk2Var2 = this.i;
                if (dk2Var2 != null) {
                    if2Var.a(dk2Var2.f4128a, i14, (int) j7, false);
                    if (this.f == bg2.f3710b) {
                        dk2 dk2Var3 = this.i;
                        dk2Var3.f(8);
                        if (dk2Var3.l() != p) {
                            dk2Var3.g(4);
                            while (true) {
                                if (dk2Var3.c() <= 0) {
                                    z2 = false;
                                    break;
                                }
                                if (dk2Var3.l() == p) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                        this.o = z2;
                    } else if (!this.f6479d.isEmpty()) {
                        this.f6479d.peek().Q0.add(new ag2(this.f, this.i));
                    }
                } else {
                    if (j7 < 262144) {
                        if2Var.b((int) j7, false);
                    } else {
                        mf2Var.f6040a = j8;
                        z = true;
                    }
                    h(j8);
                    if (z && this.f6480e != 2) {
                        return 1;
                    }
                }
                z = false;
                h(j8);
                if (z) {
                    continue;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.pf2
    public final long f(long j) {
        long j2 = Long.MAX_VALUE;
        for (ng2 ng2Var : this.m) {
            tg2 tg2Var = ng2Var.f6260b;
            int iA = tg2Var.a(j);
            if (iA == -1) {
                iA = tg2Var.b(j);
            }
            long j3 = tg2Var.f7485b[iA];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    public final void g() {
        this.f6480e = 0;
        this.h = 0;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x02b5 A[Catch: all -> 0x02dd, TryCatch #1 {all -> 0x02dd, blocks: (B:29:0x00a3, B:31:0x00a7, B:33:0x00ad, B:35:0x00b4, B:38:0x00bc, B:68:0x014c, B:40:0x00c7, B:46:0x00d4, B:43:0x00ce, B:47:0x00da, B:49:0x00de, B:50:0x00e6, B:52:0x00ea, B:53:0x00f2, B:55:0x00f6, B:57:0x0102, B:64:0x011a, B:65:0x012e, B:69:0x0151, B:180:0x02cc, B:72:0x0158, B:75:0x015f, B:78:0x0166, B:81:0x016d, B:84:0x0174, B:87:0x017b, B:89:0x017f, B:90:0x0187, B:92:0x018b, B:93:0x0193, B:96:0x019a, B:100:0x01a4, B:103:0x01ac, B:105:0x01b0, B:107:0x01c0, B:108:0x01c7, B:110:0x01cb, B:111:0x01d2, B:117:0x01dc, B:119:0x01e4, B:121:0x01ec, B:126:0x01f6, B:172:0x02a5, B:174:0x02b5, B:176:0x02bf, B:175:0x02ba, B:130:0x0216, B:132:0x021c, B:134:0x0228, B:135:0x023b, B:137:0x024d, B:139:0x0257, B:138:0x0252, B:141:0x025d, B:143:0x0263, B:146:0x0269, B:148:0x026d, B:151:0x0272, B:154:0x0279, B:157:0x0280, B:160:0x0287, B:163:0x028e, B:166:0x0295, B:168:0x0299, B:169:0x029e), top: B:508:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02ba A[Catch: all -> 0x02dd, TryCatch #1 {all -> 0x02dd, blocks: (B:29:0x00a3, B:31:0x00a7, B:33:0x00ad, B:35:0x00b4, B:38:0x00bc, B:68:0x014c, B:40:0x00c7, B:46:0x00d4, B:43:0x00ce, B:47:0x00da, B:49:0x00de, B:50:0x00e6, B:52:0x00ea, B:53:0x00f2, B:55:0x00f6, B:57:0x0102, B:64:0x011a, B:65:0x012e, B:69:0x0151, B:180:0x02cc, B:72:0x0158, B:75:0x015f, B:78:0x0166, B:81:0x016d, B:84:0x0174, B:87:0x017b, B:89:0x017f, B:90:0x0187, B:92:0x018b, B:93:0x0193, B:96:0x019a, B:100:0x01a4, B:103:0x01ac, B:105:0x01b0, B:107:0x01c0, B:108:0x01c7, B:110:0x01cb, B:111:0x01d2, B:117:0x01dc, B:119:0x01e4, B:121:0x01ec, B:126:0x01f6, B:172:0x02a5, B:174:0x02b5, B:176:0x02bf, B:175:0x02ba, B:130:0x0216, B:132:0x021c, B:134:0x0228, B:135:0x023b, B:137:0x024d, B:139:0x0257, B:138:0x0252, B:141:0x025d, B:143:0x0263, B:146:0x0269, B:148:0x026d, B:151:0x0272, B:154:0x0279, B:157:0x0280, B:160:0x0287, B:163:0x028e, B:166:0x0295, B:168:0x0299, B:169:0x029e), top: B:508:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x034c  */
    /* JADX WARN: Code duplicated, block: B:264:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:295:0x0584  */
    /* JADX WARN: Code duplicated, block: B:299:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:301:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:303:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:304:0x05cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:306:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:308:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:310:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:311:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:313:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:318:0x060e A[ADDED_TO_REGION, LOOP:18: B:318:0x060e->B:320:0x0612, LOOP_START, PHI: r27 r35 r42
      0x060e: PHI (r27v5 int) = (r27v3 int), (r27v9 int) binds: [B:317:0x060c, B:320:0x0612] A[DONT_GENERATE, DONT_INLINE]
      0x060e: PHI (r35v6 int) = (r35v1 int), (r35v7 int) binds: [B:317:0x060c, B:320:0x0612] A[DONT_GENERATE, DONT_INLINE]
      0x060e: PHI (r42v5 int) = (r42v1 int), (r42v6 int) binds: [B:317:0x060c, B:320:0x0612] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:319:0x0610 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x0612 A[LOOP:18: B:318:0x060e->B:320:0x0612, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:326:0x0632  */
    /* JADX WARN: Code duplicated, block: B:327:0x0635  */
    /* JADX WARN: Code duplicated, block: B:330:0x063e  */
    /* JADX WARN: Code duplicated, block: B:331:0x0640  */
    /* JADX WARN: Code duplicated, block: B:334:0x0645  */
    /* JADX WARN: Code duplicated, block: B:336:0x064c  */
    /* JADX WARN: Code duplicated, block: B:339:0x065e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x0660  */
    /* JADX WARN: Code duplicated, block: B:341:0x066e  */
    /* JADX WARN: Code duplicated, block: B:342:0x0671  */
    /* JADX WARN: Code duplicated, block: B:346:0x0695  */
    /* JADX WARN: Code duplicated, block: B:347:0x0697  */
    /* JADX WARN: Code duplicated, block: B:350:0x069d  */
    /* JADX WARN: Code duplicated, block: B:352:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:353:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:356:0x06b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:358:0x06b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:360:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:362:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:363:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:368:0x071a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:370:0x0721  */
    /* JADX WARN: Code duplicated, block: B:373:0x0727  */
    /* JADX WARN: Code duplicated, block: B:375:0x072a  */
    /* JADX WARN: Code duplicated, block: B:376:0x0732  */
    /* JADX WARN: Code duplicated, block: B:378:0x0736  */
    /* JADX WARN: Code duplicated, block: B:400:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:402:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:404:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:407:0x07c7 A[LOOP:11: B:405:0x07c4->B:407:0x07c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:412:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:413:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:417:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:419:0x080a  */
    /* JADX WARN: Code duplicated, block: B:421:0x0828  */
    /* JADX WARN: Code duplicated, block: B:422:0x082a  */
    /* JADX WARN: Code duplicated, block: B:427:0x083e  */
    /* JADX WARN: Code duplicated, block: B:428:0x0840  */
    /* JADX WARN: Code duplicated, block: B:431:0x0844  */
    /* JADX WARN: Code duplicated, block: B:432:0x0847  */
    /* JADX WARN: Code duplicated, block: B:434:0x084a  */
    /* JADX WARN: Code duplicated, block: B:435:0x084d  */
    /* JADX WARN: Code duplicated, block: B:438:0x0852  */
    /* JADX WARN: Code duplicated, block: B:440:0x0856  */
    /* JADX WARN: Code duplicated, block: B:441:0x0859  */
    /* JADX WARN: Code duplicated, block: B:445:0x0865  */
    /* JADX WARN: Code duplicated, block: B:447:0x0874  */
    /* JADX WARN: Code duplicated, block: B:449:0x0894  */
    /* JADX WARN: Code duplicated, block: B:450:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:453:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:455:0x08df  */
    /* JADX WARN: Code duplicated, block: B:460:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:465:0x091f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:466:0x0921 A[LOOP:15: B:463:0x091c->B:466:0x0921, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:471:0x0942  */
    /* JADX WARN: Code duplicated, block: B:516:0x093a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x0836 A[EDGE_INSN: B:547:0x0836->B:425:0x0836 BREAK  A[LOOP:12: B:415:0x07f7->B:424:0x082f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x082f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x0914 A[EDGE_INSN: B:550:0x0914->B:462:0x0914 BREAK  A[LOOP:13: B:443:0x0860->B:461:0x0900], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:0x08e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0928 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x092a A[EDGE_INSN: B:558:0x092a->B:468:0x092a BREAK  A[LOOP:15: B:463:0x091c->B:466:0x0921], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x061d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v59 */
    public final void h(long j) throws qd2 {
        hh2 hh2Var;
        zf2 zf2Var;
        hh2 hh2Var2;
        ArrayList arrayList;
        lf2 lf2Var;
        long j2;
        long j3;
        ArrayList arrayList2;
        long jMax;
        lf2 lf2Var2;
        qg2 qg2VarA;
        cg2 fg2Var;
        boolean z;
        int iN;
        int iN2;
        int iN3;
        long j4;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i;
        int i2;
        int iN4;
        int i3;
        int i4;
        int iN5;
        long j5;
        long j6;
        long j7;
        int i5;
        int i6;
        int iN6;
        int i7;
        int i8;
        int iL;
        int iN7;
        qg2 qg2Var;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr3;
        long[] jArr3;
        int[] iArr4;
        long[] jArr4;
        boolean z3;
        int i15;
        int iA;
        int i16;
        int i17;
        int iN8;
        int i18;
        int i19;
        long jK;
        boolean z4;
        int iN9;
        long[] jArr5;
        tg2 tg2Var;
        lf2 lf2Var3;
        boolean z5;
        long[] jArr6;
        boolean z6;
        int i20;
        int i21;
        int i22;
        boolean z7;
        long[] jArr7;
        int[] iArr5;
        int i23;
        boolean z8;
        boolean z9;
        long[] jArr8;
        int[] iArr6;
        int[] iArr7;
        long[] jArr9;
        int i24;
        int i25;
        int i26;
        long[] jArr10;
        int[] iArr8;
        int i27;
        int i28;
        long[] jArr11;
        long[] jArr12;
        long j8;
        long j9;
        long[] jArr13;
        long[] jArr14;
        int[] iArr9;
        int[] iArr10;
        long[] jArr15;
        int iD;
        int iD2;
        long j10;
        int iD3;
        boolean z10;
        char c2;
        int i29;
        int length;
        boolean z11;
        qg2 qg2Var2;
        char c3;
        Parcelable mh2Var;
        String str;
        Parcelable parcelableB;
        String string;
        String str2;
        String str3;
        String str4;
        String strValueOf;
        String str5;
        og2 og2Var = this;
        while (!og2Var.f6479d.isEmpty() && og2Var.f6479d.peek().P0 == j) {
            zf2 zf2VarPop = og2Var.f6479d.pop();
            if (zf2VarPop.f3714a == bg2.C) {
                ArrayList arrayList3 = new ArrayList();
                lf2 lf2Var4 = new lf2();
                ag2 ag2VarB = zf2VarPop.b(bg2.A0);
                int i30 = 12;
                boolean z12 = true;
                boolean z13 = false;
                if (ag2VarB != null) {
                    boolean z14 = og2Var.o;
                    int i31 = gg2.f4772a;
                    if (!z14) {
                        dk2 dk2Var = ag2VarB.P0;
                        dk2Var.f(8);
                        while (true) {
                            if (dk2Var.c() >= 8) {
                                int i32 = dk2Var.f4129b;
                                int iL2 = dk2Var.l();
                                if (dk2Var.l() == bg2.B0) {
                                    dk2Var.f(i32);
                                    int i33 = i32 + iL2;
                                    dk2Var.g(i30);
                                    boolean z15 = z13;
                                    while (true) {
                                        int i34 = dk2Var.f4129b;
                                        if (i34 < i33) {
                                            int iL3 = dk2Var.l();
                                            if (dk2Var.l() == bg2.C0) {
                                                dk2Var.f(i34);
                                                int i35 = i34 + iL3;
                                                dk2Var.g(8);
                                                ArrayList arrayList4 = new ArrayList();
                                                ?? r11 = z15;
                                                while (true) {
                                                    int i36 = dk2Var.f4129b;
                                                    if (i36 >= i35) {
                                                        break;
                                                    }
                                                    int i37 = mg2.f6047a;
                                                    int iL4 = dk2Var.l() + i36;
                                                    int iL5 = dk2Var.l();
                                                    if (((iL5 >> 24) & 255) != 169) {
                                                        try {
                                                            if (iL5 == mg2.m) {
                                                                int iD4 = mg2.d(dk2Var);
                                                                if (iD4 > 0) {
                                                                    String[] strArr = mg2.D;
                                                                    int length2 = strArr.length;
                                                                    if (iD4 <= 148) {
                                                                        str4 = strArr[iD4 - 1];
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                } else {
                                                                    str4 = null;
                                                                }
                                                                if (str4 != null) {
                                                                    parcelableB = new ph2("TCON", str4);
                                                                    c3 = '\b';
                                                                } else {
                                                                    string = "Failed to parse standard genre code";
                                                                    Log.w("MetadataUtil", string);
                                                                    c3 = '\b';
                                                                    parcelableB = null;
                                                                }
                                                            } else {
                                                                if (iL5 == mg2.o) {
                                                                    str3 = "TPOS";
                                                                } else {
                                                                    if (iL5 == mg2.p) {
                                                                        str3 = "TRCK";
                                                                    } else if (iL5 == mg2.q) {
                                                                        parcelableB = mg2.b(iL5, "TBPM", dk2Var, z12, r11);
                                                                    } else if (iL5 == mg2.r) {
                                                                        parcelableB = mg2.b(iL5, "TCMP", dk2Var, z12, z12);
                                                                    } else {
                                                                        if (iL5 == mg2.l) {
                                                                            int iL6 = dk2Var.l();
                                                                            if (dk2Var.l() == bg2.F0) {
                                                                                int iL7 = dk2Var.l() & 16777215;
                                                                                if (iL7 == 13) {
                                                                                    str2 = "image/jpeg";
                                                                                } else if (iL7 == 14) {
                                                                                    str2 = "image/png";
                                                                                    iL7 = 14;
                                                                                } else {
                                                                                    str2 = null;
                                                                                }
                                                                                if (str2 == null) {
                                                                                    StringBuilder sb = new StringBuilder(41);
                                                                                    sb.append("Unrecognized cover art flags: ");
                                                                                    sb.append(iL7);
                                                                                    string = sb.toString();
                                                                                } else {
                                                                                    dk2Var.g(4);
                                                                                    int i38 = iL6 - 16;
                                                                                    byte[] bArr = new byte[i38];
                                                                                    System.arraycopy(dk2Var.f4128a, dk2Var.f4129b, bArr, r11, i38);
                                                                                    dk2Var.f4129b += i38;
                                                                                    mh2Var = new kh2(str2, bArr);
                                                                                }
                                                                            } else {
                                                                                string = "Failed to parse cover art attribute";
                                                                            }
                                                                            Log.w("MetadataUtil", string);
                                                                            c3 = '\b';
                                                                            parcelableB = null;
                                                                        } else {
                                                                            if (iL5 == mg2.s) {
                                                                                str = "TPE2";
                                                                            } else if (iL5 == mg2.t) {
                                                                                str = "TSOT";
                                                                            } else if (iL5 == mg2.u) {
                                                                                str = "TSO2";
                                                                            } else if (iL5 == mg2.v) {
                                                                                str = "TSOA";
                                                                            } else if (iL5 == mg2.w) {
                                                                                str = "TSOP";
                                                                            } else if (iL5 == mg2.x) {
                                                                                str = "TSOC";
                                                                            } else if (iL5 == mg2.y) {
                                                                                parcelableB = mg2.b(iL5, "ITUNESADVISORY", dk2Var, r11, r11);
                                                                            } else if (iL5 == mg2.z) {
                                                                                parcelableB = mg2.b(iL5, "ITUNESGAPLESS", dk2Var, r11, z12);
                                                                            } else if (iL5 == mg2.A) {
                                                                                str = "TVSHOWSORT";
                                                                            } else if (iL5 == mg2.B) {
                                                                                str = "TVSHOW";
                                                                            } else if (iL5 == mg2.C) {
                                                                                int i39 = -1;
                                                                                int i40 = -1;
                                                                                String strP = null;
                                                                                String strP2 = null;
                                                                                while (true) {
                                                                                    int i41 = dk2Var.f4129b;
                                                                                    if (i41 >= iL4) {
                                                                                        break;
                                                                                    }
                                                                                    int iL8 = dk2Var.l();
                                                                                    int iL9 = dk2Var.l();
                                                                                    dk2Var.g(4);
                                                                                    if (iL9 == bg2.D0) {
                                                                                        strP = dk2Var.p(iL8 - 12);
                                                                                    } else if (iL9 == bg2.E0) {
                                                                                        strP2 = dk2Var.p(iL8 - 12);
                                                                                    } else {
                                                                                        int i42 = bg2.F0;
                                                                                        if (iL9 == i42) {
                                                                                            i40 = iL8;
                                                                                        }
                                                                                        if (iL9 == i42) {
                                                                                            i39 = i41;
                                                                                        }
                                                                                        dk2Var.g(iL8 - 12);
                                                                                    }
                                                                                }
                                                                                if ("com.apple.iTunes".equals(strP) && "iTunSMPB".equals(strP2) && i39 != -1) {
                                                                                    dk2Var.f(i39);
                                                                                    dk2Var.g(16);
                                                                                    mh2Var = new mh2(strP2, dk2Var.p(i40 - 16));
                                                                                }
                                                                                c3 = '\b';
                                                                                parcelableB = null;
                                                                            } else {
                                                                                c3 = '\b';
                                                                                strValueOf = String.valueOf(bg2.a(iL5));
                                                                                if (strValueOf.length() != 0) {
                                                                                    str5 = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                                                } else {
                                                                                    str5 = new String("Skipped unknown metadata entry: ");
                                                                                }
                                                                                Log.d("MetadataUtil", str5);
                                                                                dk2Var.f(iL4);
                                                                                parcelableB = null;
                                                                            }
                                                                            c3 = '\b';
                                                                            parcelableB = mg2.a(iL5, str, dk2Var);
                                                                        }
                                                                        parcelableB = mh2Var;
                                                                    }
                                                                    c3 = '\b';
                                                                }
                                                                parcelableB = mg2.c(iL5, str3, dk2Var);
                                                                c3 = '\b';
                                                            }
                                                            dk2Var.f(iL4);
                                                        } catch (Throwable th) {
                                                            dk2Var.f(iL4);
                                                            throw th;
                                                        }
                                                    } else {
                                                        int i43 = iL5 & 16777215;
                                                        if (i43 == mg2.f6049c) {
                                                            int iL10 = dk2Var.l();
                                                            if (dk2Var.l() == bg2.F0) {
                                                                c3 = '\b';
                                                                dk2Var.g(8);
                                                                String strP3 = dk2Var.p(iL10 - 16);
                                                                parcelableB = new mh2(strP3, strP3);
                                                            } else {
                                                                c3 = '\b';
                                                                String strValueOf2 = String.valueOf(bg2.a(iL5));
                                                                Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf2) : new String("Failed to parse comment attribute: "));
                                                                parcelableB = null;
                                                            }
                                                        } else {
                                                            c3 = '\b';
                                                            if (i43 == mg2.f6047a || i43 == mg2.f6048b) {
                                                                str = "TIT2";
                                                            } else if (i43 == mg2.h || i43 == mg2.i) {
                                                                str = "TCOM";
                                                            } else if (i43 == mg2.f6050d) {
                                                                str = "TDRC";
                                                            } else if (i43 == mg2.f6051e) {
                                                                str = "TPE1";
                                                            } else if (i43 == mg2.f) {
                                                                str = "TSSE";
                                                            } else if (i43 == mg2.g) {
                                                                str = "TALB";
                                                            } else if (i43 == mg2.j) {
                                                                str = "USLT";
                                                            } else if (i43 == mg2.k) {
                                                                parcelableB = mg2.a(iL5, "TCON", dk2Var);
                                                            } else if (i43 == mg2.n) {
                                                                str = "TIT1";
                                                            } else {
                                                                strValueOf = String.valueOf(bg2.a(iL5));
                                                                if (strValueOf.length() != 0) {
                                                                    str5 = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                                } else {
                                                                    str5 = new String("Skipped unknown metadata entry: ");
                                                                }
                                                                Log.d("MetadataUtil", str5);
                                                                dk2Var.f(iL4);
                                                                parcelableB = null;
                                                            }
                                                            parcelableB = mg2.a(iL5, str, dk2Var);
                                                        }
                                                        dk2Var.f(iL4);
                                                    }
                                                    if (parcelableB != null) {
                                                        arrayList4.add(parcelableB);
                                                    }
                                                    z12 = true;
                                                    r11 = 0;
                                                }
                                                if (!arrayList4.isEmpty()) {
                                                    hh2Var = new hh2(arrayList4);
                                                    break;
                                                }
                                                break;
                                            }
                                            dk2Var.g(iL3 - 8);
                                            z12 = true;
                                            z15 = false;
                                        }
                                    }
                                } else {
                                    dk2Var.g(iL2 - 8);
                                    i30 = 12;
                                    z12 = true;
                                    z13 = false;
                                }
                            }
                            hh2Var = null;
                            break;
                        }
                    }
                    hh2Var = null;
                    break;
                    if (hh2Var != null) {
                        int i44 = 0;
                        while (true) {
                            gh2[] gh2VarArr = hh2Var.f5003b;
                            if (i44 >= gh2VarArr.length) {
                                break;
                            }
                            gh2 gh2Var = gh2VarArr[i44];
                            if (gh2Var instanceof mh2) {
                                mh2 mh2Var2 = (mh2) gh2Var;
                                String str6 = mh2Var2.f6059d;
                                String str7 = mh2Var2.f6060e;
                                if ("iTunSMPB".equals(str6)) {
                                    Matcher matcher = lf2.f5841c.matcher(str7);
                                    if (matcher.find()) {
                                        try {
                                            try {
                                                int i45 = Integer.parseInt(matcher.group(1), 16);
                                                int i46 = Integer.parseInt(matcher.group(2), 16);
                                                if (i45 > 0 || i46 > 0) {
                                                    lf2Var4.f5842a = i45;
                                                    lf2Var4.f5843b = i46;
                                                    break;
                                                }
                                            } catch (NumberFormatException unused) {
                                                continue;
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                }
                            }
                            i44++;
                        }
                    }
                } else {
                    hh2Var = null;
                }
                long j11 = -9223372036854775807L;
                long j12 = Long.MAX_VALUE;
                int i47 = 0;
                while (i47 < zf2VarPop.R0.size()) {
                    zf2 zf2Var2 = zf2VarPop.R0.get(i47);
                    if (zf2Var2.f3714a == bg2.E && (qg2VarA = gg2.a(zf2Var2, zf2VarPop.b(bg2.D), -9223372036854775807L, null, og2Var.o)) != null) {
                        zf2 zf2VarC = zf2Var2.c(bg2.F).c(bg2.G).c(bg2.H);
                        ag2 ag2VarB2 = zf2VarC.b(bg2.q0);
                        if (ag2VarB2 != null) {
                            fg2Var = new eg2(ag2VarB2);
                        } else {
                            ag2 ag2VarB3 = zf2VarC.b(bg2.r0);
                            if (ag2VarB3 == null) {
                                throw new qd2("Track has no sample table size information");
                            }
                            fg2Var = new fg2(ag2VarB3);
                        }
                        int iZza = fg2Var.zza();
                        if (iZza == 0) {
                            tg2Var = new tg2(new long[0], new int[0], 0, new long[0], new int[0]);
                            zf2Var = zf2VarPop;
                            hh2Var2 = hh2Var;
                            arrayList = arrayList3;
                            lf2Var = lf2Var4;
                            j2 = j11;
                            j3 = j12;
                            i47 = i47;
                            qg2Var = qg2VarA;
                        } else {
                            ag2 ag2VarB4 = zf2VarC.b(bg2.s0);
                            if (ag2VarB4 == null) {
                                ag2VarB4 = zf2VarC.b(bg2.t0);
                                z = true;
                            } else {
                                z = false;
                            }
                            dk2 dk2Var2 = ag2VarB4.P0;
                            dk2 dk2Var3 = zf2VarC.b(bg2.p0).P0;
                            zf2Var = zf2VarPop;
                            dk2 dk2Var4 = zf2VarC.b(bg2.m0).P0;
                            j3 = j12;
                            ag2 ag2VarB5 = zf2VarC.b(bg2.n0);
                            dk2 dk2Var5 = ag2VarB5 != null ? ag2VarB5.P0 : null;
                            ag2 ag2VarB6 = zf2VarC.b(bg2.o0);
                            dk2 dk2Var6 = ag2VarB6 != null ? ag2VarB6.P0 : null;
                            dk2Var2.f(12);
                            arrayList = arrayList3;
                            int iN10 = dk2Var2.n();
                            dk2Var3.f(12);
                            int iN11 = dk2Var3.n();
                            j2 = j11;
                            wh1.p1(dk2Var3.l() == 1, "first_chunk must be 1");
                            dk2Var4.f(12);
                            int iN12 = dk2Var4.n() - 1;
                            int iN13 = dk2Var4.n();
                            int iN14 = dk2Var4.n();
                            if (dk2Var6 != null) {
                                dk2Var6.f(12);
                                iN = dk2Var6.n();
                            } else {
                                iN = 0;
                            }
                            if (dk2Var5 != null) {
                                dk2Var5.f(12);
                                iN2 = dk2Var5.n();
                                if (iN2 > 0) {
                                    iN3 = dk2Var5.n() - 1;
                                } else {
                                    dk2Var5 = null;
                                }
                                j4 = 0;
                                if (fg2Var.b()) {
                                    hh2Var2 = hh2Var;
                                    if (!"audio/raw".equals(qg2VarA.f.g) && iN12 == 0) {
                                        if (iN == 0 && iN2 == 0) {
                                            long[] jArr16 = new long[iN10];
                                            int[] iArr11 = new int[iN10];
                                            long jO = 0;
                                            int i48 = -1;
                                            int iN15 = 0;
                                            int iN16 = 0;
                                            while (true) {
                                                i48++;
                                                if (i48 == iN10) {
                                                    z11 = false;
                                                } else {
                                                    jO = z ? dk2Var2.o() : dk2Var2.k();
                                                    if (i48 == iN15) {
                                                        iN16 = dk2Var3.n();
                                                        dk2Var3.g(4);
                                                        iN11--;
                                                        iN15 = iN11 > 0 ? dk2Var3.n() - 1 : -1;
                                                    }
                                                    z11 = true;
                                                }
                                                if (!z11) {
                                                    break;
                                                }
                                                jArr16[i48] = jO;
                                                iArr11[i48] = iN16;
                                            }
                                            int iA2 = fg2Var.a();
                                            long j13 = iN14;
                                            int i49 = 8192 / iA2;
                                            int iB = 0;
                                            for (int i50 = 0; i50 < iN10; i50++) {
                                                iB += hk2.b(iArr11[i50], i49);
                                            }
                                            long[] jArr17 = new long[iB];
                                            int[] iArr12 = new int[iB];
                                            jArr3 = new long[iB];
                                            int[] iArr13 = new int[iB];
                                            int i51 = 0;
                                            int i52 = 0;
                                            int i53 = 0;
                                            int i54 = 0;
                                            while (i51 < iN10) {
                                                int i55 = iArr11[i51];
                                                long j14 = jArr16[i51];
                                                long[] jArr18 = jArr16;
                                                int iMax = i52;
                                                long j15 = j14;
                                                int i56 = i47;
                                                int i57 = i55;
                                                int i58 = i54;
                                                int[] iArr14 = iArr11;
                                                int i59 = i58;
                                                while (i57 > 0) {
                                                    int iMin = Math.min(i49, i57);
                                                    jArr17[i53] = j15;
                                                    int i60 = i49;
                                                    int i61 = iA2 * iMin;
                                                    iArr12[i53] = i61;
                                                    iMax = Math.max(iMax, i61);
                                                    jArr3[i53] = ((long) i59) * j13;
                                                    iArr13[i53] = 1;
                                                    j15 += (long) iArr12[i53];
                                                    i59 += iMin;
                                                    i57 -= iMin;
                                                    i53++;
                                                    iA2 = iA2;
                                                    i49 = i60;
                                                    lf2Var4 = lf2Var4;
                                                }
                                                i51++;
                                                i52 = iMax;
                                                i49 = i49;
                                                jArr16 = jArr18;
                                                i47 = i56;
                                                i54 = i59;
                                                iArr11 = iArr14;
                                            }
                                            lf2Var4 = lf2Var4;
                                            i47 = i47;
                                            qg2Var = qg2VarA;
                                            i10 = iZza;
                                            iArr4 = iArr13;
                                            iArr3 = iArr12;
                                            i14 = i52;
                                            j6 = 0;
                                            jArr4 = jArr17;
                                        } else {
                                            iN12 = 0;
                                        }
                                        jArr5 = qg2Var.i;
                                        if (jArr5 != null) {
                                            lf2Var3 = lf2Var4;
                                            if (lf2Var3.f5842a != -1 || lf2Var3.f5843b == -1) {
                                                z5 = false;
                                            } else {
                                                z5 = true;
                                            }
                                            if (z5) {
                                                lf2Var = lf2Var3;
                                            } else if (jArr5.length == 1 || qg2Var.f6870b != 1 || (length = jArr3.length) < 2) {
                                                jArr6 = qg2Var.i;
                                                if (jArr6.length == 1) {
                                                    c2 = 0;
                                                    if (jArr6[0] == 0) {
                                                        i29 = 0;
                                                        while (i29 < jArr3.length) {
                                                            jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                            i29++;
                                                            c2 = 0;
                                                        }
                                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                        lf2Var = lf2Var3;
                                                    }
                                                }
                                                if (qg2Var.f6870b == 1) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 0;
                                                z7 = false;
                                                while (true) {
                                                    jArr7 = qg2Var.i;
                                                    if (i20 >= jArr7.length) {
                                                        break;
                                                    }
                                                    int[] iArr15 = iArr3;
                                                    int i62 = i14;
                                                    j10 = qg2Var.j[i20];
                                                    if (j10 != -1) {
                                                        long jE = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                        iD3 = hk2.d(jArr3, j10, true, true);
                                                        int iD5 = hk2.d(jArr3, j10 + jE, z6, false);
                                                        int i63 = (iD5 - iD3) + i21;
                                                        if (i22 != iD3) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        z7 = z10 | z7;
                                                        i21 = i63;
                                                        i22 = iD5;
                                                    }
                                                    i20++;
                                                    iArr3 = iArr15;
                                                    i14 = i62;
                                                }
                                                iArr5 = iArr3;
                                                i23 = i14;
                                                if (i21 != i10) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                z9 = z8 | z7;
                                                if (z9) {
                                                    jArr8 = new long[i21];
                                                } else {
                                                    jArr8 = jArr4;
                                                }
                                                if (z9) {
                                                    iArr6 = new int[i21];
                                                } else {
                                                    iArr6 = iArr5;
                                                }
                                                if (true == z9) {
                                                    i23 = 0;
                                                }
                                                if (z9) {
                                                    iArr7 = new int[i21];
                                                } else {
                                                    iArr7 = iArr4;
                                                }
                                                jArr9 = new long[i21];
                                                i24 = i23;
                                                i25 = 0;
                                                i26 = 0;
                                                while (true) {
                                                    jArr10 = qg2Var.i;
                                                    if (i25 >= jArr10.length) {
                                                        break;
                                                    }
                                                    jArr11 = jArr9;
                                                    jArr12 = jArr8;
                                                    j8 = qg2Var.j[i25];
                                                    j9 = jArr10[i25];
                                                    if (j8 != -1) {
                                                        jArr15 = jArr4;
                                                        long jE2 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                        iD = hk2.d(jArr3, j8, true, true);
                                                        iD2 = hk2.d(jArr3, jE2 + j8, z6, false);
                                                        if (z9) {
                                                            int i64 = iD2 - iD;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                            System.arraycopy(jArr14, iD, jArr13, i26, i64);
                                                            iArr9 = iArr5;
                                                            System.arraycopy(iArr9, iD, iArr6, i26, i64);
                                                            System.arraycopy(iArr4, iD, iArr7, i26, i64);
                                                        } else {
                                                            iArr9 = iArr5;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                        }
                                                        int i65 = i24;
                                                        while (iD < iD2) {
                                                            int[] iArr16 = iArr7;
                                                            int i66 = iD2;
                                                            long j16 = j8;
                                                            jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                            if (!z9 && iArr6[i26] > i65) {
                                                                i65 = iArr9[iD];
                                                            }
                                                            i26++;
                                                            iD++;
                                                            iArr7 = iArr16;
                                                            j8 = j16;
                                                            iD2 = i66;
                                                        }
                                                        iArr10 = iArr7;
                                                        i24 = i65;
                                                    } else {
                                                        z6 = z6;
                                                        lf2Var3 = lf2Var3;
                                                        jArr13 = jArr12;
                                                        jArr14 = jArr4;
                                                        iArr9 = iArr5;
                                                        iArr10 = iArr7;
                                                    }
                                                    j4 += j9;
                                                    i25++;
                                                    jArr8 = jArr13;
                                                    jArr4 = jArr14;
                                                    iArr7 = iArr10;
                                                    jArr9 = jArr11;
                                                    z6 = z6;
                                                    iArr5 = iArr9;
                                                    lf2Var3 = lf2Var3;
                                                }
                                                lf2Var = lf2Var3;
                                                long[] jArr19 = jArr9;
                                                long[] jArr20 = jArr8;
                                                iArr8 = iArr7;
                                                i27 = 0;
                                                i28 = 0;
                                                while (true) {
                                                    if (i28 >= iArr8.length) {
                                                        if (i27 == 0) {
                                                            throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                        }
                                                        break;
                                                    } else {
                                                        if (i27 != 0) {
                                                            break;
                                                        }
                                                        i27 = iArr8[i28] & 1;
                                                        i28++;
                                                    }
                                                }
                                                tg2Var = new tg2(jArr20, iArr6, i24, jArr19, iArr8);
                                            } else {
                                                long j17 = qg2Var.j[0];
                                                long jE3 = hk2.e(jArr5[0], qg2Var.f6871c, qg2Var.f6872d) + j17;
                                                long j18 = jArr3[0];
                                                if (j18 > j17 || j17 >= jArr3[1] || jArr3[length - 1] >= jE3 || jE3 > j6) {
                                                    jArr6 = qg2Var.i;
                                                    if (jArr6.length == 1) {
                                                        c2 = 0;
                                                        if (jArr6[0] == 0) {
                                                            i29 = 0;
                                                            while (i29 < jArr3.length) {
                                                                jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                                i29++;
                                                                c2 = 0;
                                                            }
                                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                            lf2Var = lf2Var3;
                                                        }
                                                    }
                                                    if (qg2Var.f6870b == 1) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    i20 = 0;
                                                    i21 = 0;
                                                    i22 = 0;
                                                    z7 = false;
                                                    while (true) {
                                                        jArr7 = qg2Var.i;
                                                        if (i20 >= jArr7.length) {
                                                            break;
                                                            break;
                                                        }
                                                        int[] iArr17 = iArr3;
                                                        int i67 = i14;
                                                        j10 = qg2Var.j[i20];
                                                        if (j10 != -1) {
                                                            long jE4 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                            iD3 = hk2.d(jArr3, j10, true, true);
                                                            int iD6 = hk2.d(jArr3, j10 + jE4, z6, false);
                                                            int i68 = (iD6 - iD3) + i21;
                                                            if (i22 != iD3) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            z7 = z10 | z7;
                                                            i21 = i68;
                                                            i22 = iD6;
                                                        }
                                                        i20++;
                                                        iArr3 = iArr17;
                                                        i14 = i67;
                                                    }
                                                    iArr5 = iArr3;
                                                    i23 = i14;
                                                    if (i21 != i10) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    z9 = z8 | z7;
                                                    if (z9) {
                                                        jArr8 = new long[i21];
                                                    } else {
                                                        jArr8 = jArr4;
                                                    }
                                                    if (z9) {
                                                        iArr6 = new int[i21];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z9) {
                                                        i23 = 0;
                                                    }
                                                    if (z9) {
                                                        iArr7 = new int[i21];
                                                    } else {
                                                        iArr7 = iArr4;
                                                    }
                                                    jArr9 = new long[i21];
                                                    i24 = i23;
                                                    i25 = 0;
                                                    i26 = 0;
                                                    while (true) {
                                                        jArr10 = qg2Var.i;
                                                        if (i25 >= jArr10.length) {
                                                            break;
                                                            break;
                                                        }
                                                        jArr11 = jArr9;
                                                        jArr12 = jArr8;
                                                        j8 = qg2Var.j[i25];
                                                        j9 = jArr10[i25];
                                                        if (j8 != -1) {
                                                            jArr15 = jArr4;
                                                            long jE5 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                            iD = hk2.d(jArr3, j8, true, true);
                                                            iD2 = hk2.d(jArr3, jE5 + j8, z6, false);
                                                            if (z9) {
                                                                int i69 = iD2 - iD;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                                System.arraycopy(jArr14, iD, jArr13, i26, i69);
                                                                iArr9 = iArr5;
                                                                System.arraycopy(iArr9, iD, iArr6, i26, i69);
                                                                System.arraycopy(iArr4, iD, iArr7, i26, i69);
                                                            } else {
                                                                iArr9 = iArr5;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                            }
                                                            int i610 = i24;
                                                            while (iD < iD2) {
                                                                int[] iArr18 = iArr7;
                                                                int i611 = iD2;
                                                                long j19 = j8;
                                                                jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                                if (!z9) {
                                                                }
                                                                i26++;
                                                                iD++;
                                                                iArr7 = iArr18;
                                                                j8 = j19;
                                                                iD2 = i611;
                                                            }
                                                            iArr10 = iArr7;
                                                            i24 = i610;
                                                        } else {
                                                            z6 = z6;
                                                            lf2Var3 = lf2Var3;
                                                            jArr13 = jArr12;
                                                            jArr14 = jArr4;
                                                            iArr9 = iArr5;
                                                            iArr10 = iArr7;
                                                        }
                                                        j4 += j9;
                                                        i25++;
                                                        jArr8 = jArr13;
                                                        jArr4 = jArr14;
                                                        iArr7 = iArr10;
                                                        jArr9 = jArr11;
                                                        z6 = z6;
                                                        iArr5 = iArr9;
                                                        lf2Var3 = lf2Var3;
                                                    }
                                                    lf2Var = lf2Var3;
                                                    long[] jArr110 = jArr9;
                                                    long[] jArr21 = jArr8;
                                                    iArr8 = iArr7;
                                                    i27 = 0;
                                                    i28 = 0;
                                                    while (true) {
                                                        if (i28 >= iArr8.length) {
                                                            if (i27 == 0) {
                                                                throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                            }
                                                            break;
                                                        } else if (i27 != 0) {
                                                            break;
                                                            break;
                                                        } else {
                                                            i27 = iArr8[i28] & 1;
                                                            i28++;
                                                        }
                                                    }
                                                    tg2Var = new tg2(jArr21, iArr6, i24, jArr110, iArr8);
                                                } else {
                                                    long jE6 = hk2.e(j17 - j18, qg2Var.f.t, qg2Var.f6871c);
                                                    long jE7 = hk2.e(j6 - jE3, qg2Var.f.t, qg2Var.f6871c);
                                                    if (!(jE6 == 0 && jE7 == 0) && jE6 <= 2147483647L && jE7 <= 2147483647L) {
                                                        lf2Var3.f5842a = (int) jE6;
                                                        lf2Var3.f5843b = (int) jE7;
                                                        hk2.f(jArr3, qg2Var.f6871c);
                                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                    } else {
                                                        jArr6 = qg2Var.i;
                                                        if (jArr6.length == 1) {
                                                            c2 = 0;
                                                            if (jArr6[0] == 0) {
                                                                i29 = 0;
                                                                while (i29 < jArr3.length) {
                                                                    jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                                    i29++;
                                                                    c2 = 0;
                                                                }
                                                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                            }
                                                        }
                                                        if (qg2Var.f6870b == 1) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        i20 = 0;
                                                        i21 = 0;
                                                        i22 = 0;
                                                        z7 = false;
                                                        while (true) {
                                                            jArr7 = qg2Var.i;
                                                            if (i20 >= jArr7.length) {
                                                                break;
                                                                break;
                                                            }
                                                            int[] iArr19 = iArr3;
                                                            int i612 = i14;
                                                            j10 = qg2Var.j[i20];
                                                            if (j10 != -1) {
                                                                long jE8 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                                iD3 = hk2.d(jArr3, j10, true, true);
                                                                int iD7 = hk2.d(jArr3, j10 + jE8, z6, false);
                                                                int i613 = (iD7 - iD3) + i21;
                                                                if (i22 != iD3) {
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                z7 = z10 | z7;
                                                                i21 = i613;
                                                                i22 = iD7;
                                                            }
                                                            i20++;
                                                            iArr3 = iArr19;
                                                            i14 = i612;
                                                        }
                                                        iArr5 = iArr3;
                                                        i23 = i14;
                                                        if (i21 != i10) {
                                                            z8 = true;
                                                        } else {
                                                            z8 = false;
                                                        }
                                                        z9 = z8 | z7;
                                                        if (z9) {
                                                            jArr8 = new long[i21];
                                                        } else {
                                                            jArr8 = jArr4;
                                                        }
                                                        if (z9) {
                                                            iArr6 = new int[i21];
                                                        } else {
                                                            iArr6 = iArr5;
                                                        }
                                                        if (true == z9) {
                                                            i23 = 0;
                                                        }
                                                        if (z9) {
                                                            iArr7 = new int[i21];
                                                        } else {
                                                            iArr7 = iArr4;
                                                        }
                                                        jArr9 = new long[i21];
                                                        i24 = i23;
                                                        i25 = 0;
                                                        i26 = 0;
                                                        while (true) {
                                                            jArr10 = qg2Var.i;
                                                            if (i25 >= jArr10.length) {
                                                                break;
                                                                break;
                                                            }
                                                            jArr11 = jArr9;
                                                            jArr12 = jArr8;
                                                            j8 = qg2Var.j[i25];
                                                            j9 = jArr10[i25];
                                                            if (j8 != -1) {
                                                                jArr15 = jArr4;
                                                                long jE9 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                                iD = hk2.d(jArr3, j8, true, true);
                                                                iD2 = hk2.d(jArr3, jE9 + j8, z6, false);
                                                                if (z9) {
                                                                    int i614 = iD2 - iD;
                                                                    jArr14 = jArr15;
                                                                    jArr13 = jArr12;
                                                                    System.arraycopy(jArr14, iD, jArr13, i26, i614);
                                                                    iArr9 = iArr5;
                                                                    System.arraycopy(iArr9, iD, iArr6, i26, i614);
                                                                    System.arraycopy(iArr4, iD, iArr7, i26, i614);
                                                                } else {
                                                                    iArr9 = iArr5;
                                                                    jArr14 = jArr15;
                                                                    jArr13 = jArr12;
                                                                }
                                                                int i615 = i24;
                                                                while (iD < iD2) {
                                                                    int[] iArr110 = iArr7;
                                                                    int i616 = iD2;
                                                                    long j110 = j8;
                                                                    jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                                    if (!z9) {
                                                                    }
                                                                    i26++;
                                                                    iD++;
                                                                    iArr7 = iArr110;
                                                                    j8 = j110;
                                                                    iD2 = i616;
                                                                }
                                                                iArr10 = iArr7;
                                                                i24 = i615;
                                                            } else {
                                                                z6 = z6;
                                                                lf2Var3 = lf2Var3;
                                                                jArr13 = jArr12;
                                                                jArr14 = jArr4;
                                                                iArr9 = iArr5;
                                                                iArr10 = iArr7;
                                                            }
                                                            j4 += j9;
                                                            i25++;
                                                            jArr8 = jArr13;
                                                            jArr4 = jArr14;
                                                            iArr7 = iArr10;
                                                            jArr9 = jArr11;
                                                            z6 = z6;
                                                            iArr5 = iArr9;
                                                            lf2Var3 = lf2Var3;
                                                        }
                                                        lf2Var = lf2Var3;
                                                        long[] jArr111 = jArr9;
                                                        long[] jArr22 = jArr8;
                                                        iArr8 = iArr7;
                                                        i27 = 0;
                                                        i28 = 0;
                                                        while (true) {
                                                            if (i28 >= iArr8.length) {
                                                                if (i27 == 0) {
                                                                    throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                                }
                                                                break;
                                                            } else if (i27 != 0) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i27 = iArr8[i28] & 1;
                                                                i28++;
                                                            }
                                                        }
                                                        tg2Var = new tg2(jArr22, iArr6, i24, jArr111, iArr8);
                                                    }
                                                    lf2Var = lf2Var3;
                                                }
                                            }
                                        } else {
                                            lf2Var = lf2Var4;
                                        }
                                        hk2.f(jArr3, qg2Var.f6871c);
                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                    }
                                    jArr = new long[iZza];
                                    iArr = new int[iZza];
                                    jArr2 = new long[iZza];
                                    iArr2 = new int[iZza];
                                    i = iN12;
                                    i2 = iN11;
                                    iN4 = iN13;
                                    i3 = iN;
                                    i4 = iN2;
                                    iN5 = iN3;
                                    j5 = 0;
                                    j6 = 0;
                                    j7 = 0;
                                    i5 = 0;
                                    i6 = -1;
                                    iN6 = 0;
                                    i7 = 0;
                                    i8 = 0;
                                    iL = 0;
                                    iN7 = 0;
                                    qg2Var = qg2VarA;
                                    i9 = 0;
                                    while (i9 < iZza) {
                                        int i70 = i7;
                                        int i71 = iZza;
                                        i15 = i70;
                                        while (i8 == 0) {
                                            int i72 = iN14;
                                            i19 = i6 + 1;
                                            if (i19 == iN10) {
                                                z4 = false;
                                            } else {
                                                if (z) {
                                                    jK = dk2Var2.o();
                                                } else {
                                                    jK = dk2Var2.k();
                                                }
                                                if (i19 == i15) {
                                                    iN7 = dk2Var3.n();
                                                    dk2Var3.g(4);
                                                    i2--;
                                                    if (i2 > 0) {
                                                        iN9 = dk2Var3.n() - 1;
                                                    } else {
                                                        iN9 = -1;
                                                    }
                                                    i15 = iN9;
                                                }
                                                j7 = jK;
                                                z4 = true;
                                            }
                                            wh1.h1(z4);
                                            i6 = i19;
                                            i8 = iN7;
                                            j5 = j7;
                                            iN14 = i72;
                                        }
                                        int i73 = iN14;
                                        if (dk2Var6 != null) {
                                            while (iN6 == 0) {
                                                if (i3 <= 0) {
                                                    iN6 = 0;
                                                    break;
                                                } else {
                                                    iN6 = dk2Var6.n();
                                                    iL = dk2Var6.l();
                                                    i3--;
                                                }
                                            }
                                            iN6--;
                                        }
                                        int i74 = iL;
                                        jArr[i9] = j5;
                                        long[] jArr23 = jArr;
                                        iA = fg2Var.a();
                                        iArr[i9] = iA;
                                        if (iA > i5) {
                                            i16 = iA;
                                        } else {
                                            i16 = i5;
                                        }
                                        jArr2[i9] = j6 + ((long) i74);
                                        if (dk2Var5 == null) {
                                            i17 = 1;
                                        } else {
                                            i17 = 0;
                                        }
                                        iArr2[i9] = i17;
                                        if (i9 == iN5) {
                                            iArr2[i9] = 1;
                                            i4--;
                                            if (i4 > 0) {
                                                iN5 = dk2Var5.n() - 1;
                                            }
                                        }
                                        iN8 = i73;
                                        int i75 = iN10;
                                        j6 += (long) iN8;
                                        i18 = iN4 - 1;
                                        if (i18 != 0) {
                                            iN4 = i18;
                                        } else if (i > 0) {
                                            i--;
                                            iN4 = dk2Var4.n();
                                            iN8 = dk2Var4.n();
                                        } else {
                                            iN4 = 0;
                                        }
                                        j5 += (long) iArr[i9];
                                        i8--;
                                        i9++;
                                        jArr = jArr23;
                                        iN10 = i75;
                                        iL = i74;
                                        iN14 = iN8;
                                        i5 = i16;
                                        i7 = i15;
                                        iZza = i71;
                                    }
                                    long[] jArr24 = jArr;
                                    i10 = iZza;
                                    if (iN6 == 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    wh1.Y(z2);
                                    while (i3 > 0) {
                                        if (dk2Var6.n() == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        wh1.Y(z3);
                                        dk2Var6.l();
                                        i3--;
                                    }
                                    if (i4 != 0) {
                                        i11 = i8;
                                        i12 = iN4;
                                        i13 = i4;
                                    } else if (iN4 == 0) {
                                        if (i8 == 0) {
                                            if (i != 0) {
                                                i8 = 0;
                                            } else {
                                                qg2Var = qg2Var;
                                            }
                                            i14 = i5;
                                            iArr3 = iArr;
                                            jArr3 = jArr2;
                                            iArr4 = iArr2;
                                            jArr4 = jArr24;
                                            jArr5 = qg2Var.i;
                                            if (jArr5 != null) {
                                                lf2Var3 = lf2Var4;
                                                if (lf2Var3.f5842a != -1) {
                                                    z5 = false;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (z5) {
                                                    lf2Var = lf2Var3;
                                                } else if (jArr5.length == 1) {
                                                    jArr6 = qg2Var.i;
                                                    if (jArr6.length == 1) {
                                                        c2 = 0;
                                                        if (jArr6[0] == 0) {
                                                            i29 = 0;
                                                            while (i29 < jArr3.length) {
                                                                jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                                i29++;
                                                                c2 = 0;
                                                            }
                                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                            lf2Var = lf2Var3;
                                                        }
                                                    }
                                                    if (qg2Var.f6870b == 1) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    i20 = 0;
                                                    i21 = 0;
                                                    i22 = 0;
                                                    z7 = false;
                                                    while (true) {
                                                        jArr7 = qg2Var.i;
                                                        if (i20 >= jArr7.length) {
                                                            break;
                                                            break;
                                                        }
                                                        int[] iArr111 = iArr3;
                                                        int i617 = i14;
                                                        j10 = qg2Var.j[i20];
                                                        if (j10 != -1) {
                                                            long jE10 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                            iD3 = hk2.d(jArr3, j10, true, true);
                                                            int iD8 = hk2.d(jArr3, j10 + jE10, z6, false);
                                                            int i618 = (iD8 - iD3) + i21;
                                                            if (i22 != iD3) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            z7 = z10 | z7;
                                                            i21 = i618;
                                                            i22 = iD8;
                                                        }
                                                        i20++;
                                                        iArr3 = iArr111;
                                                        i14 = i617;
                                                    }
                                                    iArr5 = iArr3;
                                                    i23 = i14;
                                                    if (i21 != i10) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    z9 = z8 | z7;
                                                    if (z9) {
                                                        jArr8 = new long[i21];
                                                    } else {
                                                        jArr8 = jArr4;
                                                    }
                                                    if (z9) {
                                                        iArr6 = new int[i21];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z9) {
                                                        i23 = 0;
                                                    }
                                                    if (z9) {
                                                        iArr7 = new int[i21];
                                                    } else {
                                                        iArr7 = iArr4;
                                                    }
                                                    jArr9 = new long[i21];
                                                    i24 = i23;
                                                    i25 = 0;
                                                    i26 = 0;
                                                    while (true) {
                                                        jArr10 = qg2Var.i;
                                                        if (i25 >= jArr10.length) {
                                                            break;
                                                            break;
                                                        }
                                                        jArr11 = jArr9;
                                                        jArr12 = jArr8;
                                                        j8 = qg2Var.j[i25];
                                                        j9 = jArr10[i25];
                                                        if (j8 != -1) {
                                                            jArr15 = jArr4;
                                                            long jE11 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                            iD = hk2.d(jArr3, j8, true, true);
                                                            iD2 = hk2.d(jArr3, jE11 + j8, z6, false);
                                                            if (z9) {
                                                                int i619 = iD2 - iD;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                                System.arraycopy(jArr14, iD, jArr13, i26, i619);
                                                                iArr9 = iArr5;
                                                                System.arraycopy(iArr9, iD, iArr6, i26, i619);
                                                                System.arraycopy(iArr4, iD, iArr7, i26, i619);
                                                            } else {
                                                                iArr9 = iArr5;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                            }
                                                            int i6110 = i24;
                                                            while (iD < iD2) {
                                                                int[] iArr112 = iArr7;
                                                                int i6111 = iD2;
                                                                long j111 = j8;
                                                                jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                                if (!z9) {
                                                                }
                                                                i26++;
                                                                iD++;
                                                                iArr7 = iArr112;
                                                                j8 = j111;
                                                                iD2 = i6111;
                                                            }
                                                            iArr10 = iArr7;
                                                            i24 = i6110;
                                                        } else {
                                                            z6 = z6;
                                                            lf2Var3 = lf2Var3;
                                                            jArr13 = jArr12;
                                                            jArr14 = jArr4;
                                                            iArr9 = iArr5;
                                                            iArr10 = iArr7;
                                                        }
                                                        j4 += j9;
                                                        i25++;
                                                        jArr8 = jArr13;
                                                        jArr4 = jArr14;
                                                        iArr7 = iArr10;
                                                        jArr9 = jArr11;
                                                        z6 = z6;
                                                        iArr5 = iArr9;
                                                        lf2Var3 = lf2Var3;
                                                    }
                                                    lf2Var = lf2Var3;
                                                    long[] jArr112 = jArr9;
                                                    long[] jArr25 = jArr8;
                                                    iArr8 = iArr7;
                                                    i27 = 0;
                                                    i28 = 0;
                                                    while (true) {
                                                        if (i28 >= iArr8.length) {
                                                            if (i27 == 0) {
                                                                throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                            }
                                                            break;
                                                        } else if (i27 != 0) {
                                                            break;
                                                            break;
                                                        } else {
                                                            i27 = iArr8[i28] & 1;
                                                            i28++;
                                                        }
                                                    }
                                                    tg2Var = new tg2(jArr25, iArr6, i24, jArr112, iArr8);
                                                } else {
                                                    jArr6 = qg2Var.i;
                                                    if (jArr6.length == 1) {
                                                        c2 = 0;
                                                        if (jArr6[0] == 0) {
                                                            i29 = 0;
                                                            while (i29 < jArr3.length) {
                                                                jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                                i29++;
                                                                c2 = 0;
                                                            }
                                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                            lf2Var = lf2Var3;
                                                        }
                                                    }
                                                    if (qg2Var.f6870b == 1) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    i20 = 0;
                                                    i21 = 0;
                                                    i22 = 0;
                                                    z7 = false;
                                                    while (true) {
                                                        jArr7 = qg2Var.i;
                                                        if (i20 >= jArr7.length) {
                                                            break;
                                                            break;
                                                        }
                                                        int[] iArr113 = iArr3;
                                                        int i6112 = i14;
                                                        j10 = qg2Var.j[i20];
                                                        if (j10 != -1) {
                                                            long jE12 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                            iD3 = hk2.d(jArr3, j10, true, true);
                                                            int iD9 = hk2.d(jArr3, j10 + jE12, z6, false);
                                                            int i6113 = (iD9 - iD3) + i21;
                                                            if (i22 != iD3) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                            z7 = z10 | z7;
                                                            i21 = i6113;
                                                            i22 = iD9;
                                                        }
                                                        i20++;
                                                        iArr3 = iArr113;
                                                        i14 = i6112;
                                                    }
                                                    iArr5 = iArr3;
                                                    i23 = i14;
                                                    if (i21 != i10) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    z9 = z8 | z7;
                                                    if (z9) {
                                                        jArr8 = new long[i21];
                                                    } else {
                                                        jArr8 = jArr4;
                                                    }
                                                    if (z9) {
                                                        iArr6 = new int[i21];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z9) {
                                                        i23 = 0;
                                                    }
                                                    if (z9) {
                                                        iArr7 = new int[i21];
                                                    } else {
                                                        iArr7 = iArr4;
                                                    }
                                                    jArr9 = new long[i21];
                                                    i24 = i23;
                                                    i25 = 0;
                                                    i26 = 0;
                                                    while (true) {
                                                        jArr10 = qg2Var.i;
                                                        if (i25 >= jArr10.length) {
                                                            break;
                                                            break;
                                                        }
                                                        jArr11 = jArr9;
                                                        jArr12 = jArr8;
                                                        j8 = qg2Var.j[i25];
                                                        j9 = jArr10[i25];
                                                        if (j8 != -1) {
                                                            jArr15 = jArr4;
                                                            long jE13 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                            iD = hk2.d(jArr3, j8, true, true);
                                                            iD2 = hk2.d(jArr3, jE13 + j8, z6, false);
                                                            if (z9) {
                                                                int i6114 = iD2 - iD;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                                System.arraycopy(jArr14, iD, jArr13, i26, i6114);
                                                                iArr9 = iArr5;
                                                                System.arraycopy(iArr9, iD, iArr6, i26, i6114);
                                                                System.arraycopy(iArr4, iD, iArr7, i26, i6114);
                                                            } else {
                                                                iArr9 = iArr5;
                                                                jArr14 = jArr15;
                                                                jArr13 = jArr12;
                                                            }
                                                            int i6115 = i24;
                                                            while (iD < iD2) {
                                                                int[] iArr114 = iArr7;
                                                                int i6116 = iD2;
                                                                long j112 = j8;
                                                                jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                                if (!z9) {
                                                                }
                                                                i26++;
                                                                iD++;
                                                                iArr7 = iArr114;
                                                                j8 = j112;
                                                                iD2 = i6116;
                                                            }
                                                            iArr10 = iArr7;
                                                            i24 = i6115;
                                                        } else {
                                                            z6 = z6;
                                                            lf2Var3 = lf2Var3;
                                                            jArr13 = jArr12;
                                                            jArr14 = jArr4;
                                                            iArr9 = iArr5;
                                                            iArr10 = iArr7;
                                                        }
                                                        j4 += j9;
                                                        i25++;
                                                        jArr8 = jArr13;
                                                        jArr4 = jArr14;
                                                        iArr7 = iArr10;
                                                        jArr9 = jArr11;
                                                        z6 = z6;
                                                        iArr5 = iArr9;
                                                        lf2Var3 = lf2Var3;
                                                    }
                                                    lf2Var = lf2Var3;
                                                    long[] jArr113 = jArr9;
                                                    long[] jArr26 = jArr8;
                                                    iArr8 = iArr7;
                                                    i27 = 0;
                                                    i28 = 0;
                                                    while (true) {
                                                        if (i28 >= iArr8.length) {
                                                            if (i27 == 0) {
                                                                throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                            }
                                                            break;
                                                        } else if (i27 != 0) {
                                                            break;
                                                            break;
                                                        } else {
                                                            i27 = iArr8[i28] & 1;
                                                            i28++;
                                                        }
                                                    }
                                                    tg2Var = new tg2(jArr26, iArr6, i24, jArr113, iArr8);
                                                }
                                            } else {
                                                lf2Var = lf2Var4;
                                            }
                                            hk2.f(jArr3, qg2Var.f6871c);
                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                        }
                                        i11 = i8;
                                        i13 = 0;
                                        i12 = 0;
                                    } else {
                                        i11 = i8;
                                        i12 = iN4;
                                        i13 = 0;
                                    }
                                    int i76 = qg2Var.f6869a;
                                    StringBuilder sb2 = new StringBuilder(215);
                                    sb2.append("Inconsistent stbl box for track ");
                                    sb2.append(i76);
                                    sb2.append(": remainingSynchronizationSamples ");
                                    sb2.append(i13);
                                    sb2.append(", remainingSamplesAtTimestampDelta ");
                                    sb2.append(i12);
                                    sb2.append(", remainingSamplesInChunk ");
                                    sb2.append(i11);
                                    sb2.append(", remainingTimestampDeltaChanges ");
                                    sb2.append(i);
                                    Log.w("AtomParsers", sb2.toString());
                                    i14 = i5;
                                    iArr3 = iArr;
                                    jArr3 = jArr2;
                                    iArr4 = iArr2;
                                    jArr4 = jArr24;
                                    jArr5 = qg2Var.i;
                                    if (jArr5 != null) {
                                        lf2Var3 = lf2Var4;
                                        if (lf2Var3.f5842a != -1) {
                                            z5 = false;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            lf2Var = lf2Var3;
                                        } else if (jArr5.length == 1) {
                                            jArr6 = qg2Var.i;
                                            if (jArr6.length == 1) {
                                                c2 = 0;
                                                if (jArr6[0] == 0) {
                                                    i29 = 0;
                                                    while (i29 < jArr3.length) {
                                                        jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                        i29++;
                                                        c2 = 0;
                                                    }
                                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                    lf2Var = lf2Var3;
                                                }
                                            }
                                            if (qg2Var.f6870b == 1) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 0;
                                            z7 = false;
                                            while (true) {
                                                jArr7 = qg2Var.i;
                                                if (i20 >= jArr7.length) {
                                                    break;
                                                    break;
                                                }
                                                int[] iArr115 = iArr3;
                                                int i6117 = i14;
                                                j10 = qg2Var.j[i20];
                                                if (j10 != -1) {
                                                    long jE14 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                    iD3 = hk2.d(jArr3, j10, true, true);
                                                    int iD10 = hk2.d(jArr3, j10 + jE14, z6, false);
                                                    int i6118 = (iD10 - iD3) + i21;
                                                    if (i22 != iD3) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    z7 = z10 | z7;
                                                    i21 = i6118;
                                                    i22 = iD10;
                                                }
                                                i20++;
                                                iArr3 = iArr115;
                                                i14 = i6117;
                                            }
                                            iArr5 = iArr3;
                                            i23 = i14;
                                            if (i21 != i10) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = z8 | z7;
                                            if (z9) {
                                                jArr8 = new long[i21];
                                            } else {
                                                jArr8 = jArr4;
                                            }
                                            if (z9) {
                                                iArr6 = new int[i21];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z9) {
                                                i23 = 0;
                                            }
                                            if (z9) {
                                                iArr7 = new int[i21];
                                            } else {
                                                iArr7 = iArr4;
                                            }
                                            jArr9 = new long[i21];
                                            i24 = i23;
                                            i25 = 0;
                                            i26 = 0;
                                            while (true) {
                                                jArr10 = qg2Var.i;
                                                if (i25 >= jArr10.length) {
                                                    break;
                                                    break;
                                                }
                                                jArr11 = jArr9;
                                                jArr12 = jArr8;
                                                j8 = qg2Var.j[i25];
                                                j9 = jArr10[i25];
                                                if (j8 != -1) {
                                                    jArr15 = jArr4;
                                                    long jE15 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                    iD = hk2.d(jArr3, j8, true, true);
                                                    iD2 = hk2.d(jArr3, jE15 + j8, z6, false);
                                                    if (z9) {
                                                        int i6119 = iD2 - iD;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                        System.arraycopy(jArr14, iD, jArr13, i26, i6119);
                                                        iArr9 = iArr5;
                                                        System.arraycopy(iArr9, iD, iArr6, i26, i6119);
                                                        System.arraycopy(iArr4, iD, iArr7, i26, i6119);
                                                    } else {
                                                        iArr9 = iArr5;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                    }
                                                    int i61110 = i24;
                                                    while (iD < iD2) {
                                                        int[] iArr116 = iArr7;
                                                        int i61111 = iD2;
                                                        long j113 = j8;
                                                        jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                        if (!z9) {
                                                        }
                                                        i26++;
                                                        iD++;
                                                        iArr7 = iArr116;
                                                        j8 = j113;
                                                        iD2 = i61111;
                                                    }
                                                    iArr10 = iArr7;
                                                    i24 = i61110;
                                                } else {
                                                    z6 = z6;
                                                    lf2Var3 = lf2Var3;
                                                    jArr13 = jArr12;
                                                    jArr14 = jArr4;
                                                    iArr9 = iArr5;
                                                    iArr10 = iArr7;
                                                }
                                                j4 += j9;
                                                i25++;
                                                jArr8 = jArr13;
                                                jArr4 = jArr14;
                                                iArr7 = iArr10;
                                                jArr9 = jArr11;
                                                z6 = z6;
                                                iArr5 = iArr9;
                                                lf2Var3 = lf2Var3;
                                            }
                                            lf2Var = lf2Var3;
                                            long[] jArr114 = jArr9;
                                            long[] jArr27 = jArr8;
                                            iArr8 = iArr7;
                                            i27 = 0;
                                            i28 = 0;
                                            while (true) {
                                                if (i28 >= iArr8.length) {
                                                    if (i27 == 0) {
                                                        throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                    }
                                                    break;
                                                } else if (i27 != 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    i27 = iArr8[i28] & 1;
                                                    i28++;
                                                }
                                            }
                                            tg2Var = new tg2(jArr27, iArr6, i24, jArr114, iArr8);
                                        } else {
                                            jArr6 = qg2Var.i;
                                            if (jArr6.length == 1) {
                                                c2 = 0;
                                                if (jArr6[0] == 0) {
                                                    i29 = 0;
                                                    while (i29 < jArr3.length) {
                                                        jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                        i29++;
                                                        c2 = 0;
                                                    }
                                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                    lf2Var = lf2Var3;
                                                }
                                            }
                                            if (qg2Var.f6870b == 1) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 0;
                                            z7 = false;
                                            while (true) {
                                                jArr7 = qg2Var.i;
                                                if (i20 >= jArr7.length) {
                                                    break;
                                                    break;
                                                }
                                                int[] iArr117 = iArr3;
                                                int i61112 = i14;
                                                j10 = qg2Var.j[i20];
                                                if (j10 != -1) {
                                                    long jE16 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                    iD3 = hk2.d(jArr3, j10, true, true);
                                                    int iD11 = hk2.d(jArr3, j10 + jE16, z6, false);
                                                    int i61113 = (iD11 - iD3) + i21;
                                                    if (i22 != iD3) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    z7 = z10 | z7;
                                                    i21 = i61113;
                                                    i22 = iD11;
                                                }
                                                i20++;
                                                iArr3 = iArr117;
                                                i14 = i61112;
                                            }
                                            iArr5 = iArr3;
                                            i23 = i14;
                                            if (i21 != i10) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = z8 | z7;
                                            if (z9) {
                                                jArr8 = new long[i21];
                                            } else {
                                                jArr8 = jArr4;
                                            }
                                            if (z9) {
                                                iArr6 = new int[i21];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z9) {
                                                i23 = 0;
                                            }
                                            if (z9) {
                                                iArr7 = new int[i21];
                                            } else {
                                                iArr7 = iArr4;
                                            }
                                            jArr9 = new long[i21];
                                            i24 = i23;
                                            i25 = 0;
                                            i26 = 0;
                                            while (true) {
                                                jArr10 = qg2Var.i;
                                                if (i25 >= jArr10.length) {
                                                    break;
                                                    break;
                                                }
                                                jArr11 = jArr9;
                                                jArr12 = jArr8;
                                                j8 = qg2Var.j[i25];
                                                j9 = jArr10[i25];
                                                if (j8 != -1) {
                                                    jArr15 = jArr4;
                                                    long jE17 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                    iD = hk2.d(jArr3, j8, true, true);
                                                    iD2 = hk2.d(jArr3, jE17 + j8, z6, false);
                                                    if (z9) {
                                                        int i61114 = iD2 - iD;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                        System.arraycopy(jArr14, iD, jArr13, i26, i61114);
                                                        iArr9 = iArr5;
                                                        System.arraycopy(iArr9, iD, iArr6, i26, i61114);
                                                        System.arraycopy(iArr4, iD, iArr7, i26, i61114);
                                                    } else {
                                                        iArr9 = iArr5;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                    }
                                                    int i61115 = i24;
                                                    while (iD < iD2) {
                                                        int[] iArr118 = iArr7;
                                                        int i61116 = iD2;
                                                        long j114 = j8;
                                                        jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                        if (!z9) {
                                                        }
                                                        i26++;
                                                        iD++;
                                                        iArr7 = iArr118;
                                                        j8 = j114;
                                                        iD2 = i61116;
                                                    }
                                                    iArr10 = iArr7;
                                                    i24 = i61115;
                                                } else {
                                                    z6 = z6;
                                                    lf2Var3 = lf2Var3;
                                                    jArr13 = jArr12;
                                                    jArr14 = jArr4;
                                                    iArr9 = iArr5;
                                                    iArr10 = iArr7;
                                                }
                                                j4 += j9;
                                                i25++;
                                                jArr8 = jArr13;
                                                jArr4 = jArr14;
                                                iArr7 = iArr10;
                                                jArr9 = jArr11;
                                                z6 = z6;
                                                iArr5 = iArr9;
                                                lf2Var3 = lf2Var3;
                                            }
                                            lf2Var = lf2Var3;
                                            long[] jArr115 = jArr9;
                                            long[] jArr28 = jArr8;
                                            iArr8 = iArr7;
                                            i27 = 0;
                                            i28 = 0;
                                            while (true) {
                                                if (i28 >= iArr8.length) {
                                                    if (i27 == 0) {
                                                        throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                    }
                                                    break;
                                                } else if (i27 != 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    i27 = iArr8[i28] & 1;
                                                    i28++;
                                                }
                                            }
                                            tg2Var = new tg2(jArr28, iArr6, i24, jArr115, iArr8);
                                        }
                                    } else {
                                        lf2Var = lf2Var4;
                                    }
                                    hk2.f(jArr3, qg2Var.f6871c);
                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                } else {
                                    hh2Var2 = hh2Var;
                                }
                                jArr = new long[iZza];
                                iArr = new int[iZza];
                                jArr2 = new long[iZza];
                                iArr2 = new int[iZza];
                                i = iN12;
                                i2 = iN11;
                                iN4 = iN13;
                                i3 = iN;
                                i4 = iN2;
                                iN5 = iN3;
                                j5 = 0;
                                j6 = 0;
                                j7 = 0;
                                i5 = 0;
                                i6 = -1;
                                iN6 = 0;
                                i7 = 0;
                                i8 = 0;
                                iL = 0;
                                iN7 = 0;
                                qg2Var = qg2VarA;
                                i9 = 0;
                                while (i9 < iZza) {
                                    int i77 = i7;
                                    int i78 = iZza;
                                    i15 = i77;
                                    while (i8 == 0) {
                                        int i79 = iN14;
                                        i19 = i6 + 1;
                                        if (i19 == iN10) {
                                            z4 = false;
                                        } else {
                                            if (z) {
                                                jK = dk2Var2.o();
                                            } else {
                                                jK = dk2Var2.k();
                                            }
                                            if (i19 == i15) {
                                                iN7 = dk2Var3.n();
                                                dk2Var3.g(4);
                                                i2--;
                                                if (i2 > 0) {
                                                    iN9 = dk2Var3.n() - 1;
                                                } else {
                                                    iN9 = -1;
                                                }
                                                i15 = iN9;
                                            }
                                            j7 = jK;
                                            z4 = true;
                                        }
                                        wh1.h1(z4);
                                        i6 = i19;
                                        i8 = iN7;
                                        j5 = j7;
                                        iN14 = i79;
                                    }
                                    int i710 = iN14;
                                    if (dk2Var6 != null) {
                                        while (iN6 == 0) {
                                            if (i3 <= 0) {
                                                iN6 = 0;
                                                break;
                                            } else {
                                                iN6 = dk2Var6.n();
                                                iL = dk2Var6.l();
                                                i3--;
                                            }
                                        }
                                        iN6--;
                                    }
                                    int i711 = iL;
                                    jArr[i9] = j5;
                                    long[] jArr29 = jArr;
                                    iA = fg2Var.a();
                                    iArr[i9] = iA;
                                    if (iA > i5) {
                                        i16 = iA;
                                    } else {
                                        i16 = i5;
                                    }
                                    jArr2[i9] = j6 + ((long) i711);
                                    if (dk2Var5 == null) {
                                        i17 = 1;
                                    } else {
                                        i17 = 0;
                                    }
                                    iArr2[i9] = i17;
                                    if (i9 == iN5) {
                                        iArr2[i9] = 1;
                                        i4--;
                                        if (i4 > 0) {
                                            iN5 = dk2Var5.n() - 1;
                                        }
                                    }
                                    iN8 = i710;
                                    int i712 = iN10;
                                    j6 += (long) iN8;
                                    i18 = iN4 - 1;
                                    if (i18 != 0) {
                                        iN4 = i18;
                                    } else if (i > 0) {
                                        i--;
                                        iN4 = dk2Var4.n();
                                        iN8 = dk2Var4.n();
                                    } else {
                                        iN4 = 0;
                                    }
                                    j5 += (long) iArr[i9];
                                    i8--;
                                    i9++;
                                    jArr = jArr29;
                                    iN10 = i712;
                                    iL = i711;
                                    iN14 = iN8;
                                    i5 = i16;
                                    i7 = i15;
                                    iZza = i78;
                                }
                                long[] jArr210 = jArr;
                                i10 = iZza;
                                if (iN6 == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                wh1.Y(z2);
                                while (i3 > 0) {
                                    if (dk2Var6.n() == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    wh1.Y(z3);
                                    dk2Var6.l();
                                    i3--;
                                }
                                if (i4 != 0) {
                                    i11 = i8;
                                    i12 = iN4;
                                    i13 = i4;
                                } else if (iN4 == 0) {
                                    if (i8 == 0) {
                                        if (i != 0) {
                                            i8 = 0;
                                        } else {
                                            qg2Var = qg2Var;
                                        }
                                        i14 = i5;
                                        iArr3 = iArr;
                                        jArr3 = jArr2;
                                        iArr4 = iArr2;
                                        jArr4 = jArr210;
                                        jArr5 = qg2Var.i;
                                        if (jArr5 != null) {
                                            lf2Var3 = lf2Var4;
                                            if (lf2Var3.f5842a != -1) {
                                                z5 = false;
                                            } else {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                lf2Var = lf2Var3;
                                            } else if (jArr5.length == 1) {
                                                jArr6 = qg2Var.i;
                                                if (jArr6.length == 1) {
                                                    c2 = 0;
                                                    if (jArr6[0] == 0) {
                                                        i29 = 0;
                                                        while (i29 < jArr3.length) {
                                                            jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                            i29++;
                                                            c2 = 0;
                                                        }
                                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                        lf2Var = lf2Var3;
                                                    }
                                                }
                                                if (qg2Var.f6870b == 1) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 0;
                                                z7 = false;
                                                while (true) {
                                                    jArr7 = qg2Var.i;
                                                    if (i20 >= jArr7.length) {
                                                        break;
                                                        break;
                                                    }
                                                    int[] iArr119 = iArr3;
                                                    int i61117 = i14;
                                                    j10 = qg2Var.j[i20];
                                                    if (j10 != -1) {
                                                        long jE18 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                        iD3 = hk2.d(jArr3, j10, true, true);
                                                        int iD12 = hk2.d(jArr3, j10 + jE18, z6, false);
                                                        int i61118 = (iD12 - iD3) + i21;
                                                        if (i22 != iD3) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        z7 = z10 | z7;
                                                        i21 = i61118;
                                                        i22 = iD12;
                                                    }
                                                    i20++;
                                                    iArr3 = iArr119;
                                                    i14 = i61117;
                                                }
                                                iArr5 = iArr3;
                                                i23 = i14;
                                                if (i21 != i10) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                z9 = z8 | z7;
                                                if (z9) {
                                                    jArr8 = new long[i21];
                                                } else {
                                                    jArr8 = jArr4;
                                                }
                                                if (z9) {
                                                    iArr6 = new int[i21];
                                                } else {
                                                    iArr6 = iArr5;
                                                }
                                                if (true == z9) {
                                                    i23 = 0;
                                                }
                                                if (z9) {
                                                    iArr7 = new int[i21];
                                                } else {
                                                    iArr7 = iArr4;
                                                }
                                                jArr9 = new long[i21];
                                                i24 = i23;
                                                i25 = 0;
                                                i26 = 0;
                                                while (true) {
                                                    jArr10 = qg2Var.i;
                                                    if (i25 >= jArr10.length) {
                                                        break;
                                                        break;
                                                    }
                                                    jArr11 = jArr9;
                                                    jArr12 = jArr8;
                                                    j8 = qg2Var.j[i25];
                                                    j9 = jArr10[i25];
                                                    if (j8 != -1) {
                                                        jArr15 = jArr4;
                                                        long jE19 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                        iD = hk2.d(jArr3, j8, true, true);
                                                        iD2 = hk2.d(jArr3, jE19 + j8, z6, false);
                                                        if (z9) {
                                                            int i61119 = iD2 - iD;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                            System.arraycopy(jArr14, iD, jArr13, i26, i61119);
                                                            iArr9 = iArr5;
                                                            System.arraycopy(iArr9, iD, iArr6, i26, i61119);
                                                            System.arraycopy(iArr4, iD, iArr7, i26, i61119);
                                                        } else {
                                                            iArr9 = iArr5;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                        }
                                                        int i611110 = i24;
                                                        while (iD < iD2) {
                                                            int[] iArr1110 = iArr7;
                                                            int i611111 = iD2;
                                                            long j115 = j8;
                                                            jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                            if (!z9) {
                                                            }
                                                            i26++;
                                                            iD++;
                                                            iArr7 = iArr1110;
                                                            j8 = j115;
                                                            iD2 = i611111;
                                                        }
                                                        iArr10 = iArr7;
                                                        i24 = i611110;
                                                    } else {
                                                        z6 = z6;
                                                        lf2Var3 = lf2Var3;
                                                        jArr13 = jArr12;
                                                        jArr14 = jArr4;
                                                        iArr9 = iArr5;
                                                        iArr10 = iArr7;
                                                    }
                                                    j4 += j9;
                                                    i25++;
                                                    jArr8 = jArr13;
                                                    jArr4 = jArr14;
                                                    iArr7 = iArr10;
                                                    jArr9 = jArr11;
                                                    z6 = z6;
                                                    iArr5 = iArr9;
                                                    lf2Var3 = lf2Var3;
                                                }
                                                lf2Var = lf2Var3;
                                                long[] jArr116 = jArr9;
                                                long[] jArr211 = jArr8;
                                                iArr8 = iArr7;
                                                i27 = 0;
                                                i28 = 0;
                                                while (true) {
                                                    if (i28 >= iArr8.length) {
                                                        if (i27 == 0) {
                                                            throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                        }
                                                        break;
                                                    } else if (i27 != 0) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i27 = iArr8[i28] & 1;
                                                        i28++;
                                                    }
                                                }
                                                tg2Var = new tg2(jArr211, iArr6, i24, jArr116, iArr8);
                                            } else {
                                                jArr6 = qg2Var.i;
                                                if (jArr6.length == 1) {
                                                    c2 = 0;
                                                    if (jArr6[0] == 0) {
                                                        i29 = 0;
                                                        while (i29 < jArr3.length) {
                                                            jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                            i29++;
                                                            c2 = 0;
                                                        }
                                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                        lf2Var = lf2Var3;
                                                    }
                                                }
                                                if (qg2Var.f6870b == 1) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                i20 = 0;
                                                i21 = 0;
                                                i22 = 0;
                                                z7 = false;
                                                while (true) {
                                                    jArr7 = qg2Var.i;
                                                    if (i20 >= jArr7.length) {
                                                        break;
                                                        break;
                                                    }
                                                    int[] iArr1111 = iArr3;
                                                    int i611112 = i14;
                                                    j10 = qg2Var.j[i20];
                                                    if (j10 != -1) {
                                                        long jE110 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                        iD3 = hk2.d(jArr3, j10, true, true);
                                                        int iD13 = hk2.d(jArr3, j10 + jE110, z6, false);
                                                        int i611113 = (iD13 - iD3) + i21;
                                                        if (i22 != iD3) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        z7 = z10 | z7;
                                                        i21 = i611113;
                                                        i22 = iD13;
                                                    }
                                                    i20++;
                                                    iArr3 = iArr1111;
                                                    i14 = i611112;
                                                }
                                                iArr5 = iArr3;
                                                i23 = i14;
                                                if (i21 != i10) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                z9 = z8 | z7;
                                                if (z9) {
                                                    jArr8 = new long[i21];
                                                } else {
                                                    jArr8 = jArr4;
                                                }
                                                if (z9) {
                                                    iArr6 = new int[i21];
                                                } else {
                                                    iArr6 = iArr5;
                                                }
                                                if (true == z9) {
                                                    i23 = 0;
                                                }
                                                if (z9) {
                                                    iArr7 = new int[i21];
                                                } else {
                                                    iArr7 = iArr4;
                                                }
                                                jArr9 = new long[i21];
                                                i24 = i23;
                                                i25 = 0;
                                                i26 = 0;
                                                while (true) {
                                                    jArr10 = qg2Var.i;
                                                    if (i25 >= jArr10.length) {
                                                        break;
                                                        break;
                                                    }
                                                    jArr11 = jArr9;
                                                    jArr12 = jArr8;
                                                    j8 = qg2Var.j[i25];
                                                    j9 = jArr10[i25];
                                                    if (j8 != -1) {
                                                        jArr15 = jArr4;
                                                        long jE111 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                        iD = hk2.d(jArr3, j8, true, true);
                                                        iD2 = hk2.d(jArr3, jE111 + j8, z6, false);
                                                        if (z9) {
                                                            int i611114 = iD2 - iD;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                            System.arraycopy(jArr14, iD, jArr13, i26, i611114);
                                                            iArr9 = iArr5;
                                                            System.arraycopy(iArr9, iD, iArr6, i26, i611114);
                                                            System.arraycopy(iArr4, iD, iArr7, i26, i611114);
                                                        } else {
                                                            iArr9 = iArr5;
                                                            jArr14 = jArr15;
                                                            jArr13 = jArr12;
                                                        }
                                                        int i611115 = i24;
                                                        while (iD < iD2) {
                                                            int[] iArr1112 = iArr7;
                                                            int i611116 = iD2;
                                                            long j116 = j8;
                                                            jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                            if (!z9) {
                                                            }
                                                            i26++;
                                                            iD++;
                                                            iArr7 = iArr1112;
                                                            j8 = j116;
                                                            iD2 = i611116;
                                                        }
                                                        iArr10 = iArr7;
                                                        i24 = i611115;
                                                    } else {
                                                        z6 = z6;
                                                        lf2Var3 = lf2Var3;
                                                        jArr13 = jArr12;
                                                        jArr14 = jArr4;
                                                        iArr9 = iArr5;
                                                        iArr10 = iArr7;
                                                    }
                                                    j4 += j9;
                                                    i25++;
                                                    jArr8 = jArr13;
                                                    jArr4 = jArr14;
                                                    iArr7 = iArr10;
                                                    jArr9 = jArr11;
                                                    z6 = z6;
                                                    iArr5 = iArr9;
                                                    lf2Var3 = lf2Var3;
                                                }
                                                lf2Var = lf2Var3;
                                                long[] jArr117 = jArr9;
                                                long[] jArr212 = jArr8;
                                                iArr8 = iArr7;
                                                i27 = 0;
                                                i28 = 0;
                                                while (true) {
                                                    if (i28 >= iArr8.length) {
                                                        if (i27 == 0) {
                                                            throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                        }
                                                        break;
                                                    } else if (i27 != 0) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i27 = iArr8[i28] & 1;
                                                        i28++;
                                                    }
                                                }
                                                tg2Var = new tg2(jArr212, iArr6, i24, jArr117, iArr8);
                                            }
                                        } else {
                                            lf2Var = lf2Var4;
                                        }
                                        hk2.f(jArr3, qg2Var.f6871c);
                                        tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                    }
                                    i11 = i8;
                                    i13 = 0;
                                    i12 = 0;
                                } else {
                                    i11 = i8;
                                    i12 = iN4;
                                    i13 = 0;
                                }
                                int i713 = qg2Var.f6869a;
                                StringBuilder sb3 = new StringBuilder(215);
                                sb3.append("Inconsistent stbl box for track ");
                                sb3.append(i713);
                                sb3.append(": remainingSynchronizationSamples ");
                                sb3.append(i13);
                                sb3.append(", remainingSamplesAtTimestampDelta ");
                                sb3.append(i12);
                                sb3.append(", remainingSamplesInChunk ");
                                sb3.append(i11);
                                sb3.append(", remainingTimestampDeltaChanges ");
                                sb3.append(i);
                                Log.w("AtomParsers", sb3.toString());
                                i14 = i5;
                                iArr3 = iArr;
                                jArr3 = jArr2;
                                iArr4 = iArr2;
                                jArr4 = jArr210;
                                jArr5 = qg2Var.i;
                                if (jArr5 != null) {
                                    lf2Var3 = lf2Var4;
                                    if (lf2Var3.f5842a != -1) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        lf2Var = lf2Var3;
                                    } else if (jArr5.length == 1) {
                                        jArr6 = qg2Var.i;
                                        if (jArr6.length == 1) {
                                            c2 = 0;
                                            if (jArr6[0] == 0) {
                                                i29 = 0;
                                                while (i29 < jArr3.length) {
                                                    jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                    i29++;
                                                    c2 = 0;
                                                }
                                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                lf2Var = lf2Var3;
                                            }
                                        }
                                        if (qg2Var.f6870b == 1) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 0;
                                        z7 = false;
                                        while (true) {
                                            jArr7 = qg2Var.i;
                                            if (i20 >= jArr7.length) {
                                                break;
                                                break;
                                            }
                                            int[] iArr1113 = iArr3;
                                            int i611117 = i14;
                                            j10 = qg2Var.j[i20];
                                            if (j10 != -1) {
                                                long jE112 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                iD3 = hk2.d(jArr3, j10, true, true);
                                                int iD14 = hk2.d(jArr3, j10 + jE112, z6, false);
                                                int i611118 = (iD14 - iD3) + i21;
                                                if (i22 != iD3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z7 = z10 | z7;
                                                i21 = i611118;
                                                i22 = iD14;
                                            }
                                            i20++;
                                            iArr3 = iArr1113;
                                            i14 = i611117;
                                        }
                                        iArr5 = iArr3;
                                        i23 = i14;
                                        if (i21 != i10) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z8 | z7;
                                        if (z9) {
                                            jArr8 = new long[i21];
                                        } else {
                                            jArr8 = jArr4;
                                        }
                                        if (z9) {
                                            iArr6 = new int[i21];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z9) {
                                            i23 = 0;
                                        }
                                        if (z9) {
                                            iArr7 = new int[i21];
                                        } else {
                                            iArr7 = iArr4;
                                        }
                                        jArr9 = new long[i21];
                                        i24 = i23;
                                        i25 = 0;
                                        i26 = 0;
                                        while (true) {
                                            jArr10 = qg2Var.i;
                                            if (i25 >= jArr10.length) {
                                                break;
                                                break;
                                            }
                                            jArr11 = jArr9;
                                            jArr12 = jArr8;
                                            j8 = qg2Var.j[i25];
                                            j9 = jArr10[i25];
                                            if (j8 != -1) {
                                                jArr15 = jArr4;
                                                long jE113 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                iD = hk2.d(jArr3, j8, true, true);
                                                iD2 = hk2.d(jArr3, jE113 + j8, z6, false);
                                                if (z9) {
                                                    int i611119 = iD2 - iD;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                    System.arraycopy(jArr14, iD, jArr13, i26, i611119);
                                                    iArr9 = iArr5;
                                                    System.arraycopy(iArr9, iD, iArr6, i26, i611119);
                                                    System.arraycopy(iArr4, iD, iArr7, i26, i611119);
                                                } else {
                                                    iArr9 = iArr5;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                }
                                                int i6111110 = i24;
                                                while (iD < iD2) {
                                                    int[] iArr1114 = iArr7;
                                                    int i6111111 = iD2;
                                                    long j117 = j8;
                                                    jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                    if (!z9) {
                                                    }
                                                    i26++;
                                                    iD++;
                                                    iArr7 = iArr1114;
                                                    j8 = j117;
                                                    iD2 = i6111111;
                                                }
                                                iArr10 = iArr7;
                                                i24 = i6111110;
                                            } else {
                                                z6 = z6;
                                                lf2Var3 = lf2Var3;
                                                jArr13 = jArr12;
                                                jArr14 = jArr4;
                                                iArr9 = iArr5;
                                                iArr10 = iArr7;
                                            }
                                            j4 += j9;
                                            i25++;
                                            jArr8 = jArr13;
                                            jArr4 = jArr14;
                                            iArr7 = iArr10;
                                            jArr9 = jArr11;
                                            z6 = z6;
                                            iArr5 = iArr9;
                                            lf2Var3 = lf2Var3;
                                        }
                                        lf2Var = lf2Var3;
                                        long[] jArr118 = jArr9;
                                        long[] jArr213 = jArr8;
                                        iArr8 = iArr7;
                                        i27 = 0;
                                        i28 = 0;
                                        while (true) {
                                            if (i28 >= iArr8.length) {
                                                if (i27 == 0) {
                                                    throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                }
                                                break;
                                            } else if (i27 != 0) {
                                                break;
                                                break;
                                            } else {
                                                i27 = iArr8[i28] & 1;
                                                i28++;
                                            }
                                        }
                                        tg2Var = new tg2(jArr213, iArr6, i24, jArr118, iArr8);
                                    } else {
                                        jArr6 = qg2Var.i;
                                        if (jArr6.length == 1) {
                                            c2 = 0;
                                            if (jArr6[0] == 0) {
                                                i29 = 0;
                                                while (i29 < jArr3.length) {
                                                    jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                    i29++;
                                                    c2 = 0;
                                                }
                                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                lf2Var = lf2Var3;
                                            }
                                        }
                                        if (qg2Var.f6870b == 1) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 0;
                                        z7 = false;
                                        while (true) {
                                            jArr7 = qg2Var.i;
                                            if (i20 >= jArr7.length) {
                                                break;
                                                break;
                                            }
                                            int[] iArr1115 = iArr3;
                                            int i6111112 = i14;
                                            j10 = qg2Var.j[i20];
                                            if (j10 != -1) {
                                                long jE114 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                iD3 = hk2.d(jArr3, j10, true, true);
                                                int iD15 = hk2.d(jArr3, j10 + jE114, z6, false);
                                                int i6111113 = (iD15 - iD3) + i21;
                                                if (i22 != iD3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z7 = z10 | z7;
                                                i21 = i6111113;
                                                i22 = iD15;
                                            }
                                            i20++;
                                            iArr3 = iArr1115;
                                            i14 = i6111112;
                                        }
                                        iArr5 = iArr3;
                                        i23 = i14;
                                        if (i21 != i10) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z8 | z7;
                                        if (z9) {
                                            jArr8 = new long[i21];
                                        } else {
                                            jArr8 = jArr4;
                                        }
                                        if (z9) {
                                            iArr6 = new int[i21];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z9) {
                                            i23 = 0;
                                        }
                                        if (z9) {
                                            iArr7 = new int[i21];
                                        } else {
                                            iArr7 = iArr4;
                                        }
                                        jArr9 = new long[i21];
                                        i24 = i23;
                                        i25 = 0;
                                        i26 = 0;
                                        while (true) {
                                            jArr10 = qg2Var.i;
                                            if (i25 >= jArr10.length) {
                                                break;
                                                break;
                                            }
                                            jArr11 = jArr9;
                                            jArr12 = jArr8;
                                            j8 = qg2Var.j[i25];
                                            j9 = jArr10[i25];
                                            if (j8 != -1) {
                                                jArr15 = jArr4;
                                                long jE115 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                iD = hk2.d(jArr3, j8, true, true);
                                                iD2 = hk2.d(jArr3, jE115 + j8, z6, false);
                                                if (z9) {
                                                    int i6111114 = iD2 - iD;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                    System.arraycopy(jArr14, iD, jArr13, i26, i6111114);
                                                    iArr9 = iArr5;
                                                    System.arraycopy(iArr9, iD, iArr6, i26, i6111114);
                                                    System.arraycopy(iArr4, iD, iArr7, i26, i6111114);
                                                } else {
                                                    iArr9 = iArr5;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                }
                                                int i6111115 = i24;
                                                while (iD < iD2) {
                                                    int[] iArr1116 = iArr7;
                                                    int i6111116 = iD2;
                                                    long j118 = j8;
                                                    jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                    if (!z9) {
                                                    }
                                                    i26++;
                                                    iD++;
                                                    iArr7 = iArr1116;
                                                    j8 = j118;
                                                    iD2 = i6111116;
                                                }
                                                iArr10 = iArr7;
                                                i24 = i6111115;
                                            } else {
                                                z6 = z6;
                                                lf2Var3 = lf2Var3;
                                                jArr13 = jArr12;
                                                jArr14 = jArr4;
                                                iArr9 = iArr5;
                                                iArr10 = iArr7;
                                            }
                                            j4 += j9;
                                            i25++;
                                            jArr8 = jArr13;
                                            jArr4 = jArr14;
                                            iArr7 = iArr10;
                                            jArr9 = jArr11;
                                            z6 = z6;
                                            iArr5 = iArr9;
                                            lf2Var3 = lf2Var3;
                                        }
                                        lf2Var = lf2Var3;
                                        long[] jArr119 = jArr9;
                                        long[] jArr214 = jArr8;
                                        iArr8 = iArr7;
                                        i27 = 0;
                                        i28 = 0;
                                        while (true) {
                                            if (i28 >= iArr8.length) {
                                                if (i27 == 0) {
                                                    throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                }
                                                break;
                                            } else if (i27 != 0) {
                                                break;
                                                break;
                                            } else {
                                                i27 = iArr8[i28] & 1;
                                                i28++;
                                            }
                                        }
                                        tg2Var = new tg2(jArr214, iArr6, i24, jArr119, iArr8);
                                    }
                                } else {
                                    lf2Var = lf2Var4;
                                }
                                hk2.f(jArr3, qg2Var.f6871c);
                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                            } else {
                                iN2 = 0;
                            }
                            iN3 = -1;
                            j4 = 0;
                            if (fg2Var.b()) {
                                hh2Var2 = hh2Var;
                                if (!"audio/raw".equals(qg2VarA.f.g)) {
                                }
                                jArr5 = qg2Var.i;
                                if (jArr5 != null) {
                                    lf2Var3 = lf2Var4;
                                    if (lf2Var3.f5842a != -1) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        lf2Var = lf2Var3;
                                    } else if (jArr5.length == 1) {
                                        jArr6 = qg2Var.i;
                                        if (jArr6.length == 1) {
                                            c2 = 0;
                                            if (jArr6[0] == 0) {
                                                i29 = 0;
                                                while (i29 < jArr3.length) {
                                                    jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                    i29++;
                                                    c2 = 0;
                                                }
                                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                lf2Var = lf2Var3;
                                            }
                                        }
                                        if (qg2Var.f6870b == 1) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 0;
                                        z7 = false;
                                        while (true) {
                                            jArr7 = qg2Var.i;
                                            if (i20 >= jArr7.length) {
                                                break;
                                                break;
                                            }
                                            int[] iArr1117 = iArr3;
                                            int i6111117 = i14;
                                            j10 = qg2Var.j[i20];
                                            if (j10 != -1) {
                                                long jE116 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                iD3 = hk2.d(jArr3, j10, true, true);
                                                int iD16 = hk2.d(jArr3, j10 + jE116, z6, false);
                                                int i6111118 = (iD16 - iD3) + i21;
                                                if (i22 != iD3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z7 = z10 | z7;
                                                i21 = i6111118;
                                                i22 = iD16;
                                            }
                                            i20++;
                                            iArr3 = iArr1117;
                                            i14 = i6111117;
                                        }
                                        iArr5 = iArr3;
                                        i23 = i14;
                                        if (i21 != i10) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z8 | z7;
                                        if (z9) {
                                            jArr8 = new long[i21];
                                        } else {
                                            jArr8 = jArr4;
                                        }
                                        if (z9) {
                                            iArr6 = new int[i21];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z9) {
                                            i23 = 0;
                                        }
                                        if (z9) {
                                            iArr7 = new int[i21];
                                        } else {
                                            iArr7 = iArr4;
                                        }
                                        jArr9 = new long[i21];
                                        i24 = i23;
                                        i25 = 0;
                                        i26 = 0;
                                        while (true) {
                                            jArr10 = qg2Var.i;
                                            if (i25 >= jArr10.length) {
                                                break;
                                                break;
                                            }
                                            jArr11 = jArr9;
                                            jArr12 = jArr8;
                                            j8 = qg2Var.j[i25];
                                            j9 = jArr10[i25];
                                            if (j8 != -1) {
                                                jArr15 = jArr4;
                                                long jE117 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                iD = hk2.d(jArr3, j8, true, true);
                                                iD2 = hk2.d(jArr3, jE117 + j8, z6, false);
                                                if (z9) {
                                                    int i6111119 = iD2 - iD;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                    System.arraycopy(jArr14, iD, jArr13, i26, i6111119);
                                                    iArr9 = iArr5;
                                                    System.arraycopy(iArr9, iD, iArr6, i26, i6111119);
                                                    System.arraycopy(iArr4, iD, iArr7, i26, i6111119);
                                                } else {
                                                    iArr9 = iArr5;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                }
                                                int i61111110 = i24;
                                                while (iD < iD2) {
                                                    int[] iArr1118 = iArr7;
                                                    int i61111111 = iD2;
                                                    long j119 = j8;
                                                    jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                    if (!z9) {
                                                    }
                                                    i26++;
                                                    iD++;
                                                    iArr7 = iArr1118;
                                                    j8 = j119;
                                                    iD2 = i61111111;
                                                }
                                                iArr10 = iArr7;
                                                i24 = i61111110;
                                            } else {
                                                z6 = z6;
                                                lf2Var3 = lf2Var3;
                                                jArr13 = jArr12;
                                                jArr14 = jArr4;
                                                iArr9 = iArr5;
                                                iArr10 = iArr7;
                                            }
                                            j4 += j9;
                                            i25++;
                                            jArr8 = jArr13;
                                            jArr4 = jArr14;
                                            iArr7 = iArr10;
                                            jArr9 = jArr11;
                                            z6 = z6;
                                            iArr5 = iArr9;
                                            lf2Var3 = lf2Var3;
                                        }
                                        lf2Var = lf2Var3;
                                        long[] jArr1110 = jArr9;
                                        long[] jArr215 = jArr8;
                                        iArr8 = iArr7;
                                        i27 = 0;
                                        i28 = 0;
                                        while (true) {
                                            if (i28 >= iArr8.length) {
                                                if (i27 == 0) {
                                                    throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                }
                                                break;
                                            } else if (i27 != 0) {
                                                break;
                                                break;
                                            } else {
                                                i27 = iArr8[i28] & 1;
                                                i28++;
                                            }
                                        }
                                        tg2Var = new tg2(jArr215, iArr6, i24, jArr1110, iArr8);
                                    } else {
                                        jArr6 = qg2Var.i;
                                        if (jArr6.length == 1) {
                                            c2 = 0;
                                            if (jArr6[0] == 0) {
                                                i29 = 0;
                                                while (i29 < jArr3.length) {
                                                    jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                    i29++;
                                                    c2 = 0;
                                                }
                                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                lf2Var = lf2Var3;
                                            }
                                        }
                                        if (qg2Var.f6870b == 1) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        i20 = 0;
                                        i21 = 0;
                                        i22 = 0;
                                        z7 = false;
                                        while (true) {
                                            jArr7 = qg2Var.i;
                                            if (i20 >= jArr7.length) {
                                                break;
                                                break;
                                            }
                                            int[] iArr1119 = iArr3;
                                            int i61111112 = i14;
                                            j10 = qg2Var.j[i20];
                                            if (j10 != -1) {
                                                long jE118 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                iD3 = hk2.d(jArr3, j10, true, true);
                                                int iD17 = hk2.d(jArr3, j10 + jE118, z6, false);
                                                int i61111113 = (iD17 - iD3) + i21;
                                                if (i22 != iD3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z7 = z10 | z7;
                                                i21 = i61111113;
                                                i22 = iD17;
                                            }
                                            i20++;
                                            iArr3 = iArr1119;
                                            i14 = i61111112;
                                        }
                                        iArr5 = iArr3;
                                        i23 = i14;
                                        if (i21 != i10) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z9 = z8 | z7;
                                        if (z9) {
                                            jArr8 = new long[i21];
                                        } else {
                                            jArr8 = jArr4;
                                        }
                                        if (z9) {
                                            iArr6 = new int[i21];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z9) {
                                            i23 = 0;
                                        }
                                        if (z9) {
                                            iArr7 = new int[i21];
                                        } else {
                                            iArr7 = iArr4;
                                        }
                                        jArr9 = new long[i21];
                                        i24 = i23;
                                        i25 = 0;
                                        i26 = 0;
                                        while (true) {
                                            jArr10 = qg2Var.i;
                                            if (i25 >= jArr10.length) {
                                                break;
                                                break;
                                            }
                                            jArr11 = jArr9;
                                            jArr12 = jArr8;
                                            j8 = qg2Var.j[i25];
                                            j9 = jArr10[i25];
                                            if (j8 != -1) {
                                                jArr15 = jArr4;
                                                long jE119 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                iD = hk2.d(jArr3, j8, true, true);
                                                iD2 = hk2.d(jArr3, jE119 + j8, z6, false);
                                                if (z9) {
                                                    int i61111114 = iD2 - iD;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                    System.arraycopy(jArr14, iD, jArr13, i26, i61111114);
                                                    iArr9 = iArr5;
                                                    System.arraycopy(iArr9, iD, iArr6, i26, i61111114);
                                                    System.arraycopy(iArr4, iD, iArr7, i26, i61111114);
                                                } else {
                                                    iArr9 = iArr5;
                                                    jArr14 = jArr15;
                                                    jArr13 = jArr12;
                                                }
                                                int i61111115 = i24;
                                                while (iD < iD2) {
                                                    int[] iArr11110 = iArr7;
                                                    int i61111116 = iD2;
                                                    long j1110 = j8;
                                                    jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                    if (!z9) {
                                                    }
                                                    i26++;
                                                    iD++;
                                                    iArr7 = iArr11110;
                                                    j8 = j1110;
                                                    iD2 = i61111116;
                                                }
                                                iArr10 = iArr7;
                                                i24 = i61111115;
                                            } else {
                                                z6 = z6;
                                                lf2Var3 = lf2Var3;
                                                jArr13 = jArr12;
                                                jArr14 = jArr4;
                                                iArr9 = iArr5;
                                                iArr10 = iArr7;
                                            }
                                            j4 += j9;
                                            i25++;
                                            jArr8 = jArr13;
                                            jArr4 = jArr14;
                                            iArr7 = iArr10;
                                            jArr9 = jArr11;
                                            z6 = z6;
                                            iArr5 = iArr9;
                                            lf2Var3 = lf2Var3;
                                        }
                                        lf2Var = lf2Var3;
                                        long[] jArr1111 = jArr9;
                                        long[] jArr216 = jArr8;
                                        iArr8 = iArr7;
                                        i27 = 0;
                                        i28 = 0;
                                        while (true) {
                                            if (i28 >= iArr8.length) {
                                                if (i27 == 0) {
                                                    throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                }
                                                break;
                                            } else if (i27 != 0) {
                                                break;
                                                break;
                                            } else {
                                                i27 = iArr8[i28] & 1;
                                                i28++;
                                            }
                                        }
                                        tg2Var = new tg2(jArr216, iArr6, i24, jArr1111, iArr8);
                                    }
                                } else {
                                    lf2Var = lf2Var4;
                                }
                                hk2.f(jArr3, qg2Var.f6871c);
                                tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                            } else {
                                hh2Var2 = hh2Var;
                            }
                            jArr = new long[iZza];
                            iArr = new int[iZza];
                            jArr2 = new long[iZza];
                            iArr2 = new int[iZza];
                            i = iN12;
                            i2 = iN11;
                            iN4 = iN13;
                            i3 = iN;
                            i4 = iN2;
                            iN5 = iN3;
                            j5 = 0;
                            j6 = 0;
                            j7 = 0;
                            i5 = 0;
                            i6 = -1;
                            iN6 = 0;
                            i7 = 0;
                            i8 = 0;
                            iL = 0;
                            iN7 = 0;
                            qg2Var = qg2VarA;
                            i9 = 0;
                            while (i9 < iZza) {
                                int i714 = i7;
                                int i715 = iZza;
                                i15 = i714;
                                while (i8 == 0) {
                                    int i716 = iN14;
                                    i19 = i6 + 1;
                                    if (i19 == iN10) {
                                        z4 = false;
                                    } else {
                                        if (z) {
                                            jK = dk2Var2.o();
                                        } else {
                                            jK = dk2Var2.k();
                                        }
                                        if (i19 == i15) {
                                            iN7 = dk2Var3.n();
                                            dk2Var3.g(4);
                                            i2--;
                                            if (i2 > 0) {
                                                iN9 = dk2Var3.n() - 1;
                                            } else {
                                                iN9 = -1;
                                            }
                                            i15 = iN9;
                                        }
                                        j7 = jK;
                                        z4 = true;
                                    }
                                    wh1.h1(z4);
                                    i6 = i19;
                                    i8 = iN7;
                                    j5 = j7;
                                    iN14 = i716;
                                }
                                int i717 = iN14;
                                if (dk2Var6 != null) {
                                    while (iN6 == 0) {
                                        if (i3 <= 0) {
                                            iN6 = 0;
                                            break;
                                        } else {
                                            iN6 = dk2Var6.n();
                                            iL = dk2Var6.l();
                                            i3--;
                                        }
                                    }
                                    iN6--;
                                }
                                int i718 = iL;
                                jArr[i9] = j5;
                                long[] jArr217 = jArr;
                                iA = fg2Var.a();
                                iArr[i9] = iA;
                                if (iA > i5) {
                                    i16 = iA;
                                } else {
                                    i16 = i5;
                                }
                                jArr2[i9] = j6 + ((long) i718);
                                if (dk2Var5 == null) {
                                    i17 = 1;
                                } else {
                                    i17 = 0;
                                }
                                iArr2[i9] = i17;
                                if (i9 == iN5) {
                                    iArr2[i9] = 1;
                                    i4--;
                                    if (i4 > 0) {
                                        iN5 = dk2Var5.n() - 1;
                                    }
                                }
                                iN8 = i717;
                                int i719 = iN10;
                                j6 += (long) iN8;
                                i18 = iN4 - 1;
                                if (i18 != 0) {
                                    iN4 = i18;
                                } else if (i > 0) {
                                    i--;
                                    iN4 = dk2Var4.n();
                                    iN8 = dk2Var4.n();
                                } else {
                                    iN4 = 0;
                                }
                                j5 += (long) iArr[i9];
                                i8--;
                                i9++;
                                jArr = jArr217;
                                iN10 = i719;
                                iL = i718;
                                iN14 = iN8;
                                i5 = i16;
                                i7 = i15;
                                iZza = i715;
                            }
                            long[] jArr218 = jArr;
                            i10 = iZza;
                            if (iN6 == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wh1.Y(z2);
                            while (i3 > 0) {
                                if (dk2Var6.n() == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                wh1.Y(z3);
                                dk2Var6.l();
                                i3--;
                            }
                            if (i4 != 0) {
                                i11 = i8;
                                i12 = iN4;
                                i13 = i4;
                            } else if (iN4 == 0) {
                                if (i8 == 0) {
                                    if (i != 0) {
                                        i8 = 0;
                                    } else {
                                        qg2Var = qg2Var;
                                    }
                                    i14 = i5;
                                    iArr3 = iArr;
                                    jArr3 = jArr2;
                                    iArr4 = iArr2;
                                    jArr4 = jArr218;
                                    jArr5 = qg2Var.i;
                                    if (jArr5 != null) {
                                        lf2Var3 = lf2Var4;
                                        if (lf2Var3.f5842a != -1) {
                                            z5 = false;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            lf2Var = lf2Var3;
                                        } else if (jArr5.length == 1) {
                                            jArr6 = qg2Var.i;
                                            if (jArr6.length == 1) {
                                                c2 = 0;
                                                if (jArr6[0] == 0) {
                                                    i29 = 0;
                                                    while (i29 < jArr3.length) {
                                                        jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                        i29++;
                                                        c2 = 0;
                                                    }
                                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                    lf2Var = lf2Var3;
                                                }
                                            }
                                            if (qg2Var.f6870b == 1) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 0;
                                            z7 = false;
                                            while (true) {
                                                jArr7 = qg2Var.i;
                                                if (i20 >= jArr7.length) {
                                                    break;
                                                    break;
                                                }
                                                int[] iArr11111 = iArr3;
                                                int i61111117 = i14;
                                                j10 = qg2Var.j[i20];
                                                if (j10 != -1) {
                                                    long jE1110 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                    iD3 = hk2.d(jArr3, j10, true, true);
                                                    int iD18 = hk2.d(jArr3, j10 + jE1110, z6, false);
                                                    int i61111118 = (iD18 - iD3) + i21;
                                                    if (i22 != iD3) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    z7 = z10 | z7;
                                                    i21 = i61111118;
                                                    i22 = iD18;
                                                }
                                                i20++;
                                                iArr3 = iArr11111;
                                                i14 = i61111117;
                                            }
                                            iArr5 = iArr3;
                                            i23 = i14;
                                            if (i21 != i10) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = z8 | z7;
                                            if (z9) {
                                                jArr8 = new long[i21];
                                            } else {
                                                jArr8 = jArr4;
                                            }
                                            if (z9) {
                                                iArr6 = new int[i21];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z9) {
                                                i23 = 0;
                                            }
                                            if (z9) {
                                                iArr7 = new int[i21];
                                            } else {
                                                iArr7 = iArr4;
                                            }
                                            jArr9 = new long[i21];
                                            i24 = i23;
                                            i25 = 0;
                                            i26 = 0;
                                            while (true) {
                                                jArr10 = qg2Var.i;
                                                if (i25 >= jArr10.length) {
                                                    break;
                                                    break;
                                                }
                                                jArr11 = jArr9;
                                                jArr12 = jArr8;
                                                j8 = qg2Var.j[i25];
                                                j9 = jArr10[i25];
                                                if (j8 != -1) {
                                                    jArr15 = jArr4;
                                                    long jE1111 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                    iD = hk2.d(jArr3, j8, true, true);
                                                    iD2 = hk2.d(jArr3, jE1111 + j8, z6, false);
                                                    if (z9) {
                                                        int i61111119 = iD2 - iD;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                        System.arraycopy(jArr14, iD, jArr13, i26, i61111119);
                                                        iArr9 = iArr5;
                                                        System.arraycopy(iArr9, iD, iArr6, i26, i61111119);
                                                        System.arraycopy(iArr4, iD, iArr7, i26, i61111119);
                                                    } else {
                                                        iArr9 = iArr5;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                    }
                                                    int i611111110 = i24;
                                                    while (iD < iD2) {
                                                        int[] iArr11112 = iArr7;
                                                        int i611111111 = iD2;
                                                        long j1111 = j8;
                                                        jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                        if (!z9) {
                                                        }
                                                        i26++;
                                                        iD++;
                                                        iArr7 = iArr11112;
                                                        j8 = j1111;
                                                        iD2 = i611111111;
                                                    }
                                                    iArr10 = iArr7;
                                                    i24 = i611111110;
                                                } else {
                                                    z6 = z6;
                                                    lf2Var3 = lf2Var3;
                                                    jArr13 = jArr12;
                                                    jArr14 = jArr4;
                                                    iArr9 = iArr5;
                                                    iArr10 = iArr7;
                                                }
                                                j4 += j9;
                                                i25++;
                                                jArr8 = jArr13;
                                                jArr4 = jArr14;
                                                iArr7 = iArr10;
                                                jArr9 = jArr11;
                                                z6 = z6;
                                                iArr5 = iArr9;
                                                lf2Var3 = lf2Var3;
                                            }
                                            lf2Var = lf2Var3;
                                            long[] jArr1112 = jArr9;
                                            long[] jArr219 = jArr8;
                                            iArr8 = iArr7;
                                            i27 = 0;
                                            i28 = 0;
                                            while (true) {
                                                if (i28 >= iArr8.length) {
                                                    if (i27 == 0) {
                                                        throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                    }
                                                    break;
                                                } else if (i27 != 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    i27 = iArr8[i28] & 1;
                                                    i28++;
                                                }
                                            }
                                            tg2Var = new tg2(jArr219, iArr6, i24, jArr1112, iArr8);
                                        } else {
                                            jArr6 = qg2Var.i;
                                            if (jArr6.length == 1) {
                                                c2 = 0;
                                                if (jArr6[0] == 0) {
                                                    i29 = 0;
                                                    while (i29 < jArr3.length) {
                                                        jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                        i29++;
                                                        c2 = 0;
                                                    }
                                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                                    lf2Var = lf2Var3;
                                                }
                                            }
                                            if (qg2Var.f6870b == 1) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            i20 = 0;
                                            i21 = 0;
                                            i22 = 0;
                                            z7 = false;
                                            while (true) {
                                                jArr7 = qg2Var.i;
                                                if (i20 >= jArr7.length) {
                                                    break;
                                                    break;
                                                }
                                                int[] iArr11113 = iArr3;
                                                int i611111112 = i14;
                                                j10 = qg2Var.j[i20];
                                                if (j10 != -1) {
                                                    long jE1112 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                                    iD3 = hk2.d(jArr3, j10, true, true);
                                                    int iD19 = hk2.d(jArr3, j10 + jE1112, z6, false);
                                                    int i611111113 = (iD19 - iD3) + i21;
                                                    if (i22 != iD3) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    z7 = z10 | z7;
                                                    i21 = i611111113;
                                                    i22 = iD19;
                                                }
                                                i20++;
                                                iArr3 = iArr11113;
                                                i14 = i611111112;
                                            }
                                            iArr5 = iArr3;
                                            i23 = i14;
                                            if (i21 != i10) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z9 = z8 | z7;
                                            if (z9) {
                                                jArr8 = new long[i21];
                                            } else {
                                                jArr8 = jArr4;
                                            }
                                            if (z9) {
                                                iArr6 = new int[i21];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z9) {
                                                i23 = 0;
                                            }
                                            if (z9) {
                                                iArr7 = new int[i21];
                                            } else {
                                                iArr7 = iArr4;
                                            }
                                            jArr9 = new long[i21];
                                            i24 = i23;
                                            i25 = 0;
                                            i26 = 0;
                                            while (true) {
                                                jArr10 = qg2Var.i;
                                                if (i25 >= jArr10.length) {
                                                    break;
                                                    break;
                                                }
                                                jArr11 = jArr9;
                                                jArr12 = jArr8;
                                                j8 = qg2Var.j[i25];
                                                j9 = jArr10[i25];
                                                if (j8 != -1) {
                                                    jArr15 = jArr4;
                                                    long jE1113 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                                    iD = hk2.d(jArr3, j8, true, true);
                                                    iD2 = hk2.d(jArr3, jE1113 + j8, z6, false);
                                                    if (z9) {
                                                        int i611111114 = iD2 - iD;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                        System.arraycopy(jArr14, iD, jArr13, i26, i611111114);
                                                        iArr9 = iArr5;
                                                        System.arraycopy(iArr9, iD, iArr6, i26, i611111114);
                                                        System.arraycopy(iArr4, iD, iArr7, i26, i611111114);
                                                    } else {
                                                        iArr9 = iArr5;
                                                        jArr14 = jArr15;
                                                        jArr13 = jArr12;
                                                    }
                                                    int i611111115 = i24;
                                                    while (iD < iD2) {
                                                        int[] iArr11114 = iArr7;
                                                        int i611111116 = iD2;
                                                        long j1112 = j8;
                                                        jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                        if (!z9) {
                                                        }
                                                        i26++;
                                                        iD++;
                                                        iArr7 = iArr11114;
                                                        j8 = j1112;
                                                        iD2 = i611111116;
                                                    }
                                                    iArr10 = iArr7;
                                                    i24 = i611111115;
                                                } else {
                                                    z6 = z6;
                                                    lf2Var3 = lf2Var3;
                                                    jArr13 = jArr12;
                                                    jArr14 = jArr4;
                                                    iArr9 = iArr5;
                                                    iArr10 = iArr7;
                                                }
                                                j4 += j9;
                                                i25++;
                                                jArr8 = jArr13;
                                                jArr4 = jArr14;
                                                iArr7 = iArr10;
                                                jArr9 = jArr11;
                                                z6 = z6;
                                                iArr5 = iArr9;
                                                lf2Var3 = lf2Var3;
                                            }
                                            lf2Var = lf2Var3;
                                            long[] jArr1113 = jArr9;
                                            long[] jArr2110 = jArr8;
                                            iArr8 = iArr7;
                                            i27 = 0;
                                            i28 = 0;
                                            while (true) {
                                                if (i28 >= iArr8.length) {
                                                    if (i27 == 0) {
                                                        throw new qd2("The edited sample sequence does not contain a sync sample.");
                                                    }
                                                    break;
                                                } else if (i27 != 0) {
                                                    break;
                                                    break;
                                                } else {
                                                    i27 = iArr8[i28] & 1;
                                                    i28++;
                                                }
                                            }
                                            tg2Var = new tg2(jArr2110, iArr6, i24, jArr1113, iArr8);
                                        }
                                    } else {
                                        lf2Var = lf2Var4;
                                    }
                                    hk2.f(jArr3, qg2Var.f6871c);
                                    tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                }
                                i11 = i8;
                                i13 = 0;
                                i12 = 0;
                            } else {
                                i11 = i8;
                                i12 = iN4;
                                i13 = 0;
                            }
                            int i7110 = qg2Var.f6869a;
                            StringBuilder sb4 = new StringBuilder(215);
                            sb4.append("Inconsistent stbl box for track ");
                            sb4.append(i7110);
                            sb4.append(": remainingSynchronizationSamples ");
                            sb4.append(i13);
                            sb4.append(", remainingSamplesAtTimestampDelta ");
                            sb4.append(i12);
                            sb4.append(", remainingSamplesInChunk ");
                            sb4.append(i11);
                            sb4.append(", remainingTimestampDeltaChanges ");
                            sb4.append(i);
                            Log.w("AtomParsers", sb4.toString());
                            i14 = i5;
                            iArr3 = iArr;
                            jArr3 = jArr2;
                            iArr4 = iArr2;
                            jArr4 = jArr218;
                            jArr5 = qg2Var.i;
                            if (jArr5 != null) {
                                lf2Var3 = lf2Var4;
                                if (lf2Var3.f5842a != -1) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    lf2Var = lf2Var3;
                                } else if (jArr5.length == 1) {
                                    jArr6 = qg2Var.i;
                                    if (jArr6.length == 1) {
                                        c2 = 0;
                                        if (jArr6[0] == 0) {
                                            i29 = 0;
                                            while (i29 < jArr3.length) {
                                                jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                i29++;
                                                c2 = 0;
                                            }
                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                            lf2Var = lf2Var3;
                                        }
                                    }
                                    if (qg2Var.f6870b == 1) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    i20 = 0;
                                    i21 = 0;
                                    i22 = 0;
                                    z7 = false;
                                    while (true) {
                                        jArr7 = qg2Var.i;
                                        if (i20 >= jArr7.length) {
                                            break;
                                            break;
                                        }
                                        int[] iArr11115 = iArr3;
                                        int i611111117 = i14;
                                        j10 = qg2Var.j[i20];
                                        if (j10 != -1) {
                                            long jE1114 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                            iD3 = hk2.d(jArr3, j10, true, true);
                                            int iD110 = hk2.d(jArr3, j10 + jE1114, z6, false);
                                            int i611111118 = (iD110 - iD3) + i21;
                                            if (i22 != iD3) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z7 = z10 | z7;
                                            i21 = i611111118;
                                            i22 = iD110;
                                        }
                                        i20++;
                                        iArr3 = iArr11115;
                                        i14 = i611111117;
                                    }
                                    iArr5 = iArr3;
                                    i23 = i14;
                                    if (i21 != i10) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z8 | z7;
                                    if (z9) {
                                        jArr8 = new long[i21];
                                    } else {
                                        jArr8 = jArr4;
                                    }
                                    if (z9) {
                                        iArr6 = new int[i21];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z9) {
                                        i23 = 0;
                                    }
                                    if (z9) {
                                        iArr7 = new int[i21];
                                    } else {
                                        iArr7 = iArr4;
                                    }
                                    jArr9 = new long[i21];
                                    i24 = i23;
                                    i25 = 0;
                                    i26 = 0;
                                    while (true) {
                                        jArr10 = qg2Var.i;
                                        if (i25 >= jArr10.length) {
                                            break;
                                            break;
                                        }
                                        jArr11 = jArr9;
                                        jArr12 = jArr8;
                                        j8 = qg2Var.j[i25];
                                        j9 = jArr10[i25];
                                        if (j8 != -1) {
                                            jArr15 = jArr4;
                                            long jE1115 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                            iD = hk2.d(jArr3, j8, true, true);
                                            iD2 = hk2.d(jArr3, jE1115 + j8, z6, false);
                                            if (z9) {
                                                int i611111119 = iD2 - iD;
                                                jArr14 = jArr15;
                                                jArr13 = jArr12;
                                                System.arraycopy(jArr14, iD, jArr13, i26, i611111119);
                                                iArr9 = iArr5;
                                                System.arraycopy(iArr9, iD, iArr6, i26, i611111119);
                                                System.arraycopy(iArr4, iD, iArr7, i26, i611111119);
                                            } else {
                                                iArr9 = iArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr12;
                                            }
                                            int i6111111110 = i24;
                                            while (iD < iD2) {
                                                int[] iArr11116 = iArr7;
                                                int i6111111111 = iD2;
                                                long j1113 = j8;
                                                jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                if (!z9) {
                                                }
                                                i26++;
                                                iD++;
                                                iArr7 = iArr11116;
                                                j8 = j1113;
                                                iD2 = i6111111111;
                                            }
                                            iArr10 = iArr7;
                                            i24 = i6111111110;
                                        } else {
                                            z6 = z6;
                                            lf2Var3 = lf2Var3;
                                            jArr13 = jArr12;
                                            jArr14 = jArr4;
                                            iArr9 = iArr5;
                                            iArr10 = iArr7;
                                        }
                                        j4 += j9;
                                        i25++;
                                        jArr8 = jArr13;
                                        jArr4 = jArr14;
                                        iArr7 = iArr10;
                                        jArr9 = jArr11;
                                        z6 = z6;
                                        iArr5 = iArr9;
                                        lf2Var3 = lf2Var3;
                                    }
                                    lf2Var = lf2Var3;
                                    long[] jArr1114 = jArr9;
                                    long[] jArr2111 = jArr8;
                                    iArr8 = iArr7;
                                    i27 = 0;
                                    i28 = 0;
                                    while (true) {
                                        if (i28 >= iArr8.length) {
                                            if (i27 == 0) {
                                                throw new qd2("The edited sample sequence does not contain a sync sample.");
                                            }
                                            break;
                                        } else if (i27 != 0) {
                                            break;
                                            break;
                                        } else {
                                            i27 = iArr8[i28] & 1;
                                            i28++;
                                        }
                                    }
                                    tg2Var = new tg2(jArr2111, iArr6, i24, jArr1114, iArr8);
                                } else {
                                    jArr6 = qg2Var.i;
                                    if (jArr6.length == 1) {
                                        c2 = 0;
                                        if (jArr6[0] == 0) {
                                            i29 = 0;
                                            while (i29 < jArr3.length) {
                                                jArr3[i29] = hk2.e(jArr3[i29] - qg2Var.j[c2], 1000000L, qg2Var.f6871c);
                                                i29++;
                                                c2 = 0;
                                            }
                                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                                            lf2Var = lf2Var3;
                                        }
                                    }
                                    if (qg2Var.f6870b == 1) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    i20 = 0;
                                    i21 = 0;
                                    i22 = 0;
                                    z7 = false;
                                    while (true) {
                                        jArr7 = qg2Var.i;
                                        if (i20 >= jArr7.length) {
                                            break;
                                            break;
                                        }
                                        int[] iArr11117 = iArr3;
                                        int i6111111112 = i14;
                                        j10 = qg2Var.j[i20];
                                        if (j10 != -1) {
                                            long jE1116 = hk2.e(jArr7[i20], qg2Var.f6871c, qg2Var.f6872d);
                                            iD3 = hk2.d(jArr3, j10, true, true);
                                            int iD111 = hk2.d(jArr3, j10 + jE1116, z6, false);
                                            int i6111111113 = (iD111 - iD3) + i21;
                                            if (i22 != iD3) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            z7 = z10 | z7;
                                            i21 = i6111111113;
                                            i22 = iD111;
                                        }
                                        i20++;
                                        iArr3 = iArr11117;
                                        i14 = i6111111112;
                                    }
                                    iArr5 = iArr3;
                                    i23 = i14;
                                    if (i21 != i10) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z8 | z7;
                                    if (z9) {
                                        jArr8 = new long[i21];
                                    } else {
                                        jArr8 = jArr4;
                                    }
                                    if (z9) {
                                        iArr6 = new int[i21];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z9) {
                                        i23 = 0;
                                    }
                                    if (z9) {
                                        iArr7 = new int[i21];
                                    } else {
                                        iArr7 = iArr4;
                                    }
                                    jArr9 = new long[i21];
                                    i24 = i23;
                                    i25 = 0;
                                    i26 = 0;
                                    while (true) {
                                        jArr10 = qg2Var.i;
                                        if (i25 >= jArr10.length) {
                                            break;
                                            break;
                                        }
                                        jArr11 = jArr9;
                                        jArr12 = jArr8;
                                        j8 = qg2Var.j[i25];
                                        j9 = jArr10[i25];
                                        if (j8 != -1) {
                                            jArr15 = jArr4;
                                            long jE1117 = hk2.e(j9, qg2Var.f6871c, qg2Var.f6872d);
                                            iD = hk2.d(jArr3, j8, true, true);
                                            iD2 = hk2.d(jArr3, jE1117 + j8, z6, false);
                                            if (z9) {
                                                int i6111111114 = iD2 - iD;
                                                jArr14 = jArr15;
                                                jArr13 = jArr12;
                                                System.arraycopy(jArr14, iD, jArr13, i26, i6111111114);
                                                iArr9 = iArr5;
                                                System.arraycopy(iArr9, iD, iArr6, i26, i6111111114);
                                                System.arraycopy(iArr4, iD, iArr7, i26, i6111111114);
                                            } else {
                                                iArr9 = iArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr12;
                                            }
                                            int i6111111115 = i24;
                                            while (iD < iD2) {
                                                int[] iArr11118 = iArr7;
                                                int i6111111116 = iD2;
                                                long j1114 = j8;
                                                jArr11[i26] = hk2.e(j4, 1000000L, qg2Var.f6872d) + hk2.e(jArr3[iD] - j8, 1000000L, qg2Var.f6871c);
                                                if (!z9) {
                                                }
                                                i26++;
                                                iD++;
                                                iArr7 = iArr11118;
                                                j8 = j1114;
                                                iD2 = i6111111116;
                                            }
                                            iArr10 = iArr7;
                                            i24 = i6111111115;
                                        } else {
                                            z6 = z6;
                                            lf2Var3 = lf2Var3;
                                            jArr13 = jArr12;
                                            jArr14 = jArr4;
                                            iArr9 = iArr5;
                                            iArr10 = iArr7;
                                        }
                                        j4 += j9;
                                        i25++;
                                        jArr8 = jArr13;
                                        jArr4 = jArr14;
                                        iArr7 = iArr10;
                                        jArr9 = jArr11;
                                        z6 = z6;
                                        iArr5 = iArr9;
                                        lf2Var3 = lf2Var3;
                                    }
                                    lf2Var = lf2Var3;
                                    long[] jArr1115 = jArr9;
                                    long[] jArr2112 = jArr8;
                                    iArr8 = iArr7;
                                    i27 = 0;
                                    i28 = 0;
                                    while (true) {
                                        if (i28 >= iArr8.length) {
                                            if (i27 == 0) {
                                                throw new qd2("The edited sample sequence does not contain a sync sample.");
                                            }
                                            break;
                                        } else if (i27 != 0) {
                                            break;
                                            break;
                                        } else {
                                            i27 = iArr8[i28] & 1;
                                            i28++;
                                        }
                                    }
                                    tg2Var = new tg2(jArr2112, iArr6, i24, jArr1115, iArr8);
                                }
                            } else {
                                lf2Var = lf2Var4;
                            }
                            hk2.f(jArr3, qg2Var.f6871c);
                            tg2Var = new tg2(jArr4, iArr3, i14, jArr3, iArr4);
                        }
                        if (tg2Var.f7484a != 0) {
                            ng2 ng2Var = new ng2(qg2Var, tg2Var, this.l.o(i47, qg2Var.f6870b));
                            int i80 = tg2Var.f7487d;
                            nd2 nd2Var = qg2Var.f;
                            int i81 = i80 + 30;
                            String str8 = nd2Var.f6247b;
                            String str9 = nd2Var.f;
                            String str10 = nd2Var.g;
                            String str11 = nd2Var.f6249d;
                            int i82 = nd2Var.f6248c;
                            int i83 = nd2Var.k;
                            int i84 = nd2Var.l;
                            float f = nd2Var.m;
                            int i85 = nd2Var.n;
                            float f2 = nd2Var.o;
                            tg2 tg2Var2 = tg2Var;
                            byte[] bArr2 = nd2Var.q;
                            int i86 = nd2Var.p;
                            kk2 kk2Var = nd2Var.r;
                            int i87 = nd2Var.s;
                            int i88 = nd2Var.t;
                            int i89 = nd2Var.u;
                            int i90 = nd2Var.v;
                            int i91 = nd2Var.w;
                            int i92 = nd2Var.y;
                            String str12 = nd2Var.z;
                            int i93 = nd2Var.A;
                            long j20 = nd2Var.x;
                            nd2 nd2Var2 = new nd2(str8, str9, str10, str11, i82, i81, i83, i84, f, i85, f2, bArr2, i86, kk2Var, i87, i88, i89, i90, i91, i92, str12, i93, j20, nd2Var.i, nd2Var.j, nd2Var.f6250e);
                            if (qg2Var.f6870b == 1) {
                                lf2Var2 = lf2Var;
                                int i94 = lf2Var2.f5842a;
                                qg2Var2 = qg2Var;
                                if ((i94 == -1 || lf2Var2.f5843b == -1) ? false : true) {
                                    nd2Var2 = new nd2(str8, str9, str10, str11, i82, i81, i83, i84, f, i85, f2, bArr2, i86, kk2Var, i87, i88, i89, i94, lf2Var2.f5843b, i92, str12, i93, j20, nd2Var2.i, nd2Var2.j, nd2Var2.f6250e);
                                }
                                hh2Var = hh2Var2;
                                if (hh2Var2 != null) {
                                    nd2Var2 = nd2Var2.f(hh2Var);
                                }
                            } else {
                                qg2Var2 = qg2Var;
                                hh2Var = hh2Var2;
                                lf2Var2 = lf2Var;
                            }
                            ng2Var.f6261c.a(nd2Var2);
                            jMax = Math.max(j2, qg2Var2.f6873e);
                            arrayList2 = arrayList;
                            arrayList2.add(ng2Var);
                            long j21 = tg2Var2.f7485b[0];
                            if (j21 < j3) {
                                j3 = j21;
                            }
                        }
                        i47++;
                        j11 = jMax;
                        arrayList3 = arrayList2;
                        zf2VarPop = zf2Var;
                        j12 = j3;
                        lf2Var4 = lf2Var2;
                        og2Var = this;
                    } else {
                        zf2Var = zf2VarPop;
                        hh2Var2 = hh2Var;
                        arrayList = arrayList3;
                        lf2Var = lf2Var4;
                        j2 = j11;
                        j3 = j12;
                        i47 = i47;
                    }
                    arrayList2 = arrayList;
                    jMax = j2;
                    hh2Var = hh2Var2;
                    lf2Var2 = lf2Var;
                    i47++;
                    j11 = jMax;
                    arrayList3 = arrayList2;
                    zf2VarPop = zf2Var;
                    j12 = j3;
                    lf2Var4 = lf2Var2;
                    og2Var = this;
                }
                ArrayList arrayList5 = arrayList3;
                og2Var.n = j11;
                og2Var.m = (ng2[]) arrayList5.toArray(new ng2[arrayList5.size()]);
                og2Var.l.p();
                yh2 yh2Var = og2Var.l;
                yh2Var.q = og2Var;
                yh2Var.n.post(yh2Var.l);
                og2Var.f6479d.clear();
                og2Var.f6480e = 2;
            } else if (!og2Var.f6479d.isEmpty()) {
                og2Var.f6479d.peek().R0.add(zf2VarPop);
            }
        }
        if (og2Var.f6480e != 2) {
            g();
        }
    }

    @Override // c.d.b.a.e.a.pf2
    public final boolean zza() {
        return true;
    }
}
