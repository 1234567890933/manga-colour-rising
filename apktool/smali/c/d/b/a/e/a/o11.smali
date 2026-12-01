.class public final Lc/d/b/a/e/a/o11;
.super Lc/d/b/a/e/a/s;
.source ""


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/g;

.field public final d:Lc/d/b/a/e/a/mg1;

.field public final e:Lc/d/b/a/e/a/yy;

.field public final f:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/g;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/yy;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/s;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o11;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/o11;->c:Lc/d/b/a/e/a/g;

    iput-object p3, p0, Lc/d/b/a/e/a/o11;->d:Lc/d/b/a/e/a/mg1;

    iput-object p4, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    new-instance p2, Landroid/widget/FrameLayout;

    invoke-direct {p2, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    check-cast p4, Lc/d/b/a/e/a/bz;

    .line 1
    iget-object p1, p4, Lc/d/b/a/e/a/bz;->j:Landroid/view/View;

    .line 2
    sget-object p3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p3, p3, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 3
    invoke-virtual {p3}, Lc/d/b/a/a/v/b/d;->j()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p3

    invoke-virtual {p2, p1, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/o11;->p()Lc/d/b/a/e/a/hs2;

    move-result-object p1

    iget p1, p1, Lc/d/b/a/e/a/hs2;->d:I

    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->setMinimumHeight(I)V

    invoke-virtual {p0}, Lc/d/b/a/e/a/o11;->p()Lc/d/b/a/e/a/hs2;

    move-result-object p1

    iget p1, p1, Lc/d/b/a/e/a/hs2;->g:I

    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->setMinimumWidth(I)V

    iput-object p2, p0, Lc/d/b/a/e/a/o11;->f:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final A()Lc/d/b/a/e/a/g;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->c:Lc/d/b/a/e/a/g;

    return-object v0
.end method

.method public final B3(Lc/d/b/a/e/a/qi;)V
    .locals 0

    return-void
.end method

.method public final D1(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final E2(Lc/d/b/a/e/a/hs2;)V
    .locals 2

    const-string v0, "setAdSize must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/o11;->f:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/yy;->d(Landroid/view/ViewGroup;Lc/d/b/a/e/a/hs2;)V

    :cond_0
    return-void
.end method

.method public final F2(Lc/d/b/a/e/a/f0;)V
    .locals 0

    return-void
.end method

.method public final H1(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/j;)V
    .locals 0

    return-void
.end method

.method public final J2(Lc/d/b/a/e/a/wg;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final O()Lc/d/b/a/e/a/a1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    invoke-virtual {v0}, Lc/d/b/a/e/a/yy;->e()Lc/d/b/a/e/a/a1;

    move-result-object v0

    return-object v0
.end method

.method public final Q()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final T(Lc/d/b/a/e/a/ds2;)Z
    .locals 0

    const-string p1, "loadAd is not supported for an Ad Manager AdView returned from AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method public final T0(Lc/d/b/a/e/a/d2;)V
    .locals 0

    const-string p1, "setVideoOptions is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final U2(Lc/d/b/a/e/a/g;)V
    .locals 0

    const-string p1, "setAdListener is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final V2(Lc/d/b/a/e/a/ug;)V
    .locals 0

    return-void
.end method

.method public final X0(Lc/d/b/a/c/a;)V
    .locals 0

    return-void
.end method

.method public final Y1()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final a()Lc/d/b/a/c/a;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->f:Landroid/view/ViewGroup;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object v1
.end method

.method public final a1(Lc/d/b/a/e/a/os2;)V
    .locals 0

    return-void
.end method

.method public final b()V
    .locals 1

    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    invoke-virtual {v0}, Lc/d/b/a/e/a/x00;->b()V

    return-void
.end method

.method public final d()V
    .locals 2

    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/p50;->M0(Landroid/content/Context;)V

    return-void
.end method

.method public final f1(Z)V
    .locals 0

    const-string p1, "setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final g()V
    .locals 2

    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/p50;->N0(Landroid/content/Context;)V

    return-void
.end method

.method public final h2(Lc/d/b/a/e/a/e1;)V
    .locals 0

    return-void
.end method

.method public final j()Landroid/os/Bundle;
    .locals 1

    const-string v0, "getAdMetadata is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {v0}, Lb/v/c;->s1(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0
.end method

.method public final k()V
    .locals 0

    return-void
.end method

.method public final l2(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final m()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    invoke-virtual {v0}, Lc/d/b/a/e/a/yy;->i()V

    return-void
.end method

.method public final m0(Z)V
    .locals 0

    return-void
.end method

.method public final n2(Lc/d/b/a/e/a/c0;)V
    .locals 0

    const-string p1, "setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final o()Lc/d/b/a/e/a/x0;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    return-object v0
.end method

.method public final o0(Lc/d/b/a/e/a/v0;)V
    .locals 0

    const-string p1, "setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final p()Lc/d/b/a/e/a/hs2;
    .locals 2

    const-string v0, "getAdSize must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->b:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    invoke-virtual {v1}, Lc/d/b/a/e/a/yy;->f()Lc/d/b/a/e/a/xf1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v0

    return-object v0
.end method

.method public final p1(Lc/d/b/a/e/a/w;)V
    .locals 0

    const-string p1, "setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final q()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->d:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final r2(Lc/d/b/a/e/a/d;)V
    .locals 0

    const-string p1, "setAdClickListener is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final s3(Lc/d/b/a/e/a/y;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->d:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->c:Lc/d/b/a/e/a/m21;

    if-eqz v0, :cond_0

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object p1, v0, Lc/d/b/a/e/a/m21;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/m21;->n()V

    :cond_0
    return-void
.end method

.method public final x2(Lc/d/b/a/e/a/xm2;)V
    .locals 0

    return-void
.end method

.method public final y()Lc/d/b/a/e/a/y;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->d:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->n:Lc/d/b/a/e/a/y;

    return-object v0
.end method

.method public final y0(Lc/d/b/a/e/a/o3;)V
    .locals 0

    const-string p1, "setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void
.end method

.method public final z()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o11;->e:Lc/d/b/a/e/a/yy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
