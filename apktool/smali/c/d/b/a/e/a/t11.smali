.class public final Lc/d/b/a/e/a/t11;
.super Lc/d/b/a/e/a/s;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f70;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/mc1;

.field public final d:Ljava/lang/String;

.field public final e:Lc/d/b/a/e/a/m21;

.field public f:Lc/d/b/a/e/a/hs2;

.field public final g:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public h:Lc/d/b/a/e/a/yy;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/mc1;Lc/d/b/a/e/a/m21;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/s;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/t11;->b:Landroid/content/Context;

    iput-object p4, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    iput-object p2, p0, Lc/d/b/a/e/a/t11;->f:Lc/d/b/a/e/a/hs2;

    iput-object p3, p0, Lc/d/b/a/e/a/t11;->d:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    .line 1
    iget-object p1, p4, Lc/d/b/a/e/a/mc1;->i:Lc/d/b/a/e/a/lg1;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 3
    iget-object p1, p4, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    iget-object p2, p4, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p1, p0, p2}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public final A()Lc/d/b/a/e/a/g;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    invoke-virtual {v0}, Lc/d/b/a/e/a/m21;->a()Lc/d/b/a/e/a/g;

    move-result-object v0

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

.method public final declared-synchronized D3(Lc/d/b/a/e/a/hs2;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/t11;->f:Lc/d/b/a/e/a/hs2;

    iget-boolean p1, p1, Lc/d/b/a/e/a/hs2;->o:Z

    .line 3
    iput-boolean p1, v0, Lc/d/b/a/e/a/lg1;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized E2(Lc/d/b/a/e/a/hs2;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "setAdSize must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/t11;->f:Lc/d/b/a/e/a/hs2;

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    .line 4
    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/yy;->d(Landroid/view/ViewGroup;Lc/d/b/a/e/a/hs2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized E3(Lc/d/b/a/e/a/ds2;)Z
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "loadAd must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->b:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->h(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    if-nez v0, :cond_1

    const-string p1, "Failed to load the ad because app ID is missing."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    if-eqz p1, :cond_0

    const/4 v0, 0x4

    invoke-static {v0, v1, v1}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/m21;->Q(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    const/4 p1, 0x0

    monitor-exit p0

    return p1

    :cond_1
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->b:Landroid/content/Context;

    iget-boolean v2, p1, Lc/d/b/a/e/a/ds2;->g:Z

    invoke-static {v0, v2}, Lc/d/b/a/e/a/hu0;->i(Landroid/content/Context;Z)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    iget-object v2, p0, Lc/d/b/a/e/a/t11;->d:Ljava/lang/String;

    new-instance v3, Lc/d/b/a/e/a/s11;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/s11;-><init>(Lc/d/b/a/e/a/t11;)V

    invoke-virtual {v0, p1, v2, v1, v3}, Lc/d/b/a/e/a/mc1;->b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z

    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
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

.method public final declared-synchronized O()Lc/d/b/a/e/a/a1;
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "getVideoController must be called from the main thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/yy;->e()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized Q()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mc1;->a()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized T(Lc/d/b/a/e/a/ds2;)Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->f:Lc/d/b/a/e/a/hs2;

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/t11;->D3(Lc/d/b/a/e/a/hs2;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/t11;->E3(Lc/d/b/a/e/a/ds2;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized T0(Lc/d/b/a/e/a/d2;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setVideoOptions must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->d:Lc/d/b/a/e/a/d2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final U2(Lc/d/b/a/e/a/g;)V
    .locals 1

    const-string v0, "setAdListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/m21;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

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

    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    .line 2
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object v1
.end method

.method public final a1(Lc/d/b/a/e/a/os2;)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized b()V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/x00;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized d()V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "pause must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/p50;->M0(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized f1(Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setManualImpressionsEnabled must be called from the main thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-boolean p1, v0, Lc/d/b/a/e/a/lg1;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized g()V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "resume must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/p50;->N0(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final h2(Lc/d/b/a/e/a/e1;)V
    .locals 0

    return-void
.end method

.method public final j()Landroid/os/Bundle;
    .locals 1

    const-string v0, "getAdMetadata must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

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

.method public final declared-synchronized m()V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "recordManualImpression must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/yy;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final m0(Z)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized n2(Lc/d/b/a/e/a/c0;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setCorrelationIdProvider must be called on the main UI thread"

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->r:Lc/d/b/a/e/a/c0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized o()Lc/d/b/a/e/a/x0;
    .locals 2

    monitor-enter p0

    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/w2;->i4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    monitor-exit p0

    return-object v1

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v0, :cond_1

    monitor-exit p0

    return-object v1

    .line 3
    :cond_1
    :try_start_2
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 4
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final o0(Lc/d/b/a/e/a/v0;)V
    .locals 1

    const-string v0, "setPaidEventListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/m21;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final declared-synchronized p()Lc/d/b/a/e/a/hs2;
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "getAdSize must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/t11;->b:Landroid/content/Context;

    invoke-virtual {v0}, Lc/d/b/a/e/a/yy;->f()Lc/d/b/a/e/a/xf1;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v1, v0}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 2
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final p1(Lc/d/b/a/e/a/w;)V
    .locals 0

    const-string p1, "setAdMetadataListener must be called on the main UI thread."

    invoke-static {p1}, Lb/v/c;->e(Ljava/lang/String;)V

    return-void
.end method

.method public final declared-synchronized q()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->d:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized r()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final r2(Lc/d/b/a/e/a/d;)V
    .locals 1

    const-string v0, "setAdListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mc1;->e:Lc/d/b/a/e/a/q21;

    .line 2
    monitor-enter v0

    :try_start_0
    iput-object p1, v0, Lc/d/b/a/e/a/q21;->b:Lc/d/b/a/e/a/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final s3(Lc/d/b/a/e/a/y;)V
    .locals 2

    const-string v0, "setAppEventListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object p1, v0, Lc/d/b/a/e/a/m21;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/m21;->n()V

    return-void
.end method

.method public final x2(Lc/d/b/a/e/a/xm2;)V
    .locals 0

    return-void
.end method

.method public final y()Lc/d/b/a/e/a/y;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->e:Lc/d/b/a/e/a/m21;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/m21;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final declared-synchronized y0(Lc/d/b/a/e/a/o3;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setOnCustomRenderedAdLoadedListener must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/mc1;->g:Lc/d/b/a/e/a/o3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized z()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized zza()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/mc1;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/yy;->g()Lc/d/b/a/e/a/xf1;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 3
    iget-boolean v1, v1, Lc/d/b/a/e/a/lg1;->p:Z

    if-eqz v1, :cond_0

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->b:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/t11;->h:Lc/d/b/a/e/a/yy;

    invoke-virtual {v1}, Lc/d/b/a/e/a/yy;->g()Lc/d/b/a/e/a/xf1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v0

    :cond_0
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/t11;->D3(Lc/d/b/a/e/a/hs2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->g:Lc/d/b/a/e/a/lg1;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 6
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/t11;->E3(Lc/d/b/a/e/a/ds2;)Z
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catch_0
    :try_start_2
    const-string v0, "Failed to refresh the banner ad."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :try_start_3
    iget-object v0, p0, Lc/d/b/a/e/a/t11;->c:Lc/d/b/a/e/a/mc1;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    const/16 v1, 0x3c

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/e70;->M0(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 8
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
