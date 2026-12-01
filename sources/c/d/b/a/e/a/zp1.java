package c.d.b.a.e.a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zp1 implements Iterable<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f8821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bq1 f8822c;

    public zp1(bq1 bq1Var, CharSequence charSequence) {
        this.f8822c = bq1Var;
        this.f8821b = charSequence;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        bq1 bq1Var = this.f8822c;
        return new xp1(bq1Var.f3776a, bq1Var, this.f8821b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e A[Catch: IOException -> 0x004c, TryCatch #0 {IOException -> 0x004c, blocks: (B:5:0x0012, B:7:0x0018, B:9:0x0023, B:10:0x0025, B:12:0x002e, B:15:0x003d), top: B:22:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x003d A[Catch: IOException -> 0x004c, LOOP:0: B:10:0x0025->B:15:0x003d, LOOP_END, TRY_LEAVE, TryCatch #0 {IOException -> 0x004c, blocks: (B:5:0x0012, B:7:0x0018, B:9:0x0023, B:10:0x0025, B:12:0x002e, B:15:0x003d), top: B:22:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x003c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003c -> B:9:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.String toString() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 91
            r0.append(r1)
            java.util.Iterator r1 = r5.iterator()
            java.lang.String r2 = ", "
            c.d.b.a.e.a.aq1 r1 = (c.d.b.a.e.a.aq1) r1
            boolean r3 = r1.hasNext()     // Catch: java.io.IOException -> L4c
            if (r3 == 0) goto L42
            java.lang.Object r3 = r1.next()     // Catch: java.io.IOException -> L4c
            java.util.Objects.requireNonNull(r3)     // Catch: java.io.IOException -> L4c
            boolean r4 = r3 instanceof java.lang.CharSequence     // Catch: java.io.IOException -> L4c
            if (r4 == 0) goto L3d
        L23:
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.io.IOException -> L4c
        L25:
            r0.append(r3)     // Catch: java.io.IOException -> L4c
            boolean r3 = r1.hasNext()     // Catch: java.io.IOException -> L4c
            if (r3 == 0) goto L42
            r0.append(r2)     // Catch: java.io.IOException -> L4c
            java.lang.Object r3 = r1.next()     // Catch: java.io.IOException -> L4c
            java.util.Objects.requireNonNull(r3)     // Catch: java.io.IOException -> L4c
            boolean r4 = r3 instanceof java.lang.CharSequence     // Catch: java.io.IOException -> L4c
            if (r4 == 0) goto L3d
            goto L23
        L3d:
            java.lang.String r3 = r3.toString()     // Catch: java.io.IOException -> L4c
            goto L25
        L42:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L4c:
            r0 = move-exception
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.zp1.toString():java.lang.String");
    }
}
