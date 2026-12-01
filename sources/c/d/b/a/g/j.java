package c.d.b.a.g;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f9879c;

    public j(i iVar, f fVar) {
        this.f9879c = iVar;
        this.f9878b = fVar;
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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v13 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r3 = this;
            c.d.b.a.g.f r0 = r3.f9878b
            c.d.b.a.g.t r0 = (c.d.b.a.g.t) r0
            boolean r0 = r0.f9900d
            if (r0 == 0) goto L24
            c.d.b.a.g.i r0 = r3.f9879c
            c.d.b.a.g.t<TContinuationResult> r0 = r0.f9877c
            java.lang.Object r1 = r0.f9897a
            monitor-enter(r1)
            boolean r2 = r0.f9899c     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            goto L20
        L15:
            r2 = 1
            r0.f9899c = r2     // Catch: java.lang.Throwable -> L21
            r0.f9900d = r2     // Catch: java.lang.Throwable -> L21
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            c.d.b.a.g.q<TResult> r1 = r0.f9898b
            r1.a(r0)
        L20:
            return
        L21:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r0
        L24:
            c.d.b.a.g.i r0 = r3.f9879c     // Catch: java.lang.Exception -> L36 c.d.b.a.g.e -> L3f
            c.d.b.a.e.a.on1<TResult, TContinuationResult> r0 = r0.f9876b     // Catch: java.lang.Exception -> L36 c.d.b.a.g.e -> L3f
            c.d.b.a.g.f r1 = r3.f9878b     // Catch: java.lang.Exception -> L36 c.d.b.a.g.e -> L3f
            java.lang.Object r0 = r0.a(r1)     // Catch: java.lang.Exception -> L36 c.d.b.a.g.e -> L3f
            c.d.b.a.g.i r1 = r3.f9879c
            c.d.b.a.g.t<TContinuationResult> r1 = r1.f9877c
            r1.e(r0)
            return
        L36:
            r0 = move-exception
            c.d.b.a.g.i r1 = r3.f9879c
            c.d.b.a.g.t<TContinuationResult> r1 = r1.f9877c
            r1.d(r0)
            return
        L3f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L56
            c.d.b.a.g.i r1 = r3.f9879c
            c.d.b.a.g.t<TContinuationResult> r1 = r1.f9877c
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Exception r0 = (java.lang.Exception) r0
            r1.d(r0)
            return
        L56:
            c.d.b.a.g.i r1 = r3.f9879c
            c.d.b.a.g.t<TContinuationResult> r1 = r1.f9877c
            r1.d(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.g.j.run():void");
    }
}
