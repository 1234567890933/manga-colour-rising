.class public final Lc/d/b/a/e/a/gc1;
.super Lc/d/b/a/e/a/s;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/a/r;
.implements Lc/d/b/a/e/a/sm2;


# instance fields
.field public final b:Lc/d/b/a/e/a/ct;

.field public final c:Landroid/content/Context;

.field public d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final e:Ljava/lang/String;

.field public final f:Lc/d/b/a/e/a/ac1;

.field public final g:Lc/d/b/a/e/a/yb1;

.field public h:J
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public i:Lc/d/b/a/e/a/wx;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public j:Lc/d/b/a/e/a/ry;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/ac1;Lc/d/b/a/e/a/yb1;)V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/s;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/gc1;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lc/d/b/a/e/a/gc1;->h:J

    iput-object p1, p0, Lc/d/b/a/e/a/gc1;->b:Lc/d/b/a/e/a/ct;

    iput-object p2, p0, Lc/d/b/a/e/a/gc1;->c:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/gc1;->e:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/gc1;->f:Lc/d/b/a/e/a/ac1;

    iput-object p5, p0, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    .line 1
    iget-object p1, p5, Lc/d/b/a/e/a/yb1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final A()Lc/d/b/a/e/a/g;
    .locals 1

    const/4 v0, 0x0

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

.method public final declared-synchronized D3(I)V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/yb1;->c()V

    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->i:Lc/d/b/a/e/a/wx;

    if-eqz v0, :cond_0

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/bm2;->c(Lc/d/b/a/e/a/am2;)V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    if-eqz v0, :cond_2

    iget-wide v0, p0, Lc/d/b/a/e/a/gc1;->h:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    iget-wide v2, p0, Lc/d/b/a/e/a/gc1;->h:J

    sub-long v2, v0, v2

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/ry;->l:Lc/d/b/a/e/a/cy;

    invoke-virtual {v0, v2, v3, p1}, Lc/d/b/a/e/a/cy;->a(JI)V

    .line 6
    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/gc1;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized E2(Lc/d/b/a/e/a/hs2;)V
    .locals 0

    monitor-enter p0

    :try_start_0
    const-string p1, "setAdSize must be called on the main UI thread."

    invoke-static {p1}, Lb/v/c;->e(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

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

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final declared-synchronized Q()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->f:Lc/d/b/a/e/a/ac1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/lb1;->a()Z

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

.method public final R2()V
    .locals 0

    return-void
.end method

.method public final declared-synchronized T(Lc/d/b/a/e/a/ds2;)Z
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "loadAd must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->c:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->h(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "Failed to load the ad because app ID is missing."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    const/4 v0, 0x4

    const/4 v2, 0x0

    invoke-static {v0, v2, v2}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/yb1;->Q(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit p0

    return v1

    .line 3
    :cond_1
    :goto_0
    :try_start_1
    monitor-enter p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->f:Lc/d/b/a/e/a/ac1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/lb1;->a()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v0, :cond_2

    .line 4
    monitor-exit p0

    return v1

    :cond_2
    :try_start_4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/gc1;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Lc/d/b/a/e/a/ec1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ec1;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/gc1;->f:Lc/d/b/a/e/a/ac1;

    iget-object v2, p0, Lc/d/b/a/e/a/gc1;->e:Ljava/lang/String;

    new-instance v3, Lc/d/b/a/e/a/fc1;

    invoke-direct {v3, p0}, Lc/d/b/a/e/a/fc1;-><init>(Lc/d/b/a/e/a/gc1;)V

    invoke-virtual {v1, p1, v2, v0, v3}, Lc/d/b/a/e/a/lb1;->b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z

    move-result p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    .line 5
    :try_start_5
    monitor-exit p0

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized T0(Lc/d/b/a/e/a/d2;)V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final U2(Lc/d/b/a/e/a/g;)V
    .locals 0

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
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final a1(Lc/d/b/a/e/a/os2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->f:Lc/d/b/a/e/a/ac1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/lb1;->g:Lc/d/b/a/e/a/lg1;

    .line 2
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->i:Lc/d/b/a/e/a/os2;

    return-void
.end method

.method public final declared-synchronized b()V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ry;->b()V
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
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "pause must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized f1(Z)V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final f3(I)V
    .locals 2

    add-int/lit8 v0, p1, -0x1

    if-eqz p1, :cond_4

    const/4 p1, 0x2

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, p1, :cond_1

    if-eq v0, v1, :cond_0

    return-void

    :cond_0
    const/4 p1, 0x6

    :goto_0
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/gc1;->D3(I)V

    return-void

    :cond_1
    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/gc1;->D3(I)V

    return-void

    :cond_2
    const/4 p1, 0x4

    goto :goto_0

    :cond_3
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/gc1;->D3(I)V

    return-void

    :cond_4
    const/4 p1, 0x0

    throw p1
.end method

.method public final declared-synchronized g()V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "resume must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized h0()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    .line 1
    :cond_0
    :try_start_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iput-wide v1, p0, Lc/d/b/a/e/a/gc1;->h:J

    iget-object v1, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    .line 3
    iget v1, v1, Lc/d/b/a/e/a/ry;->j:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-gtz v1, :cond_1

    .line 4
    monitor-exit p0

    return-void

    :cond_1
    :try_start_2
    new-instance v2, Lc/d/b/a/e/a/wx;

    iget-object v3, p0, Lc/d/b/a/e/a/gc1;->b:Lc/d/b/a/e/a/ct;

    invoke-virtual {v3}, Lc/d/b/a/e/a/ct;->g()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v3

    .line 5
    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 6
    invoke-direct {v2, v3, v0}, Lc/d/b/a/e/a/wx;-><init>(Ljava/util/concurrent/ScheduledExecutorService;Lc/d/b/a/b/k/b;)V

    iput-object v2, p0, Lc/d/b/a/e/a/gc1;->i:Lc/d/b/a/e/a/wx;

    new-instance v0, Lc/d/b/a/e/a/dc1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/dc1;-><init>(Lc/d/b/a/e/a/gc1;)V

    invoke-virtual {v2, v1, v0}, Lc/d/b/a/e/a/wx;->b(ILjava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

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

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0
.end method

.method public final declared-synchronized k()V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final l2(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized m()V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final m0(Z)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized n2(Lc/d/b/a/e/a/c0;)V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final n3()V
    .locals 0

    return-void
.end method

.method public final declared-synchronized o()Lc/d/b/a/e/a/x0;
    .locals 1

    monitor-enter p0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final o0(Lc/d/b/a/e/a/v0;)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized p()Lc/d/b/a/e/a/hs2;
    .locals 1

    monitor-enter p0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final p1(Lc/d/b/a/e/a/w;)V
    .locals 0

    return-void
.end method

.method public final declared-synchronized p2()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->j:Lc/d/b/a/e/a/ry;

    if-eqz v0, :cond_0

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iget-wide v3, p0, Lc/d/b/a/e/a/gc1;->h:J

    sub-long/2addr v1, v3

    const/4 v3, 0x1

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/ry;->l:Lc/d/b/a/e/a/cy;

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/cy;->a(JI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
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

.method public final declared-synchronized q()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->e:Ljava/lang/String;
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

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final r2(Lc/d/b/a/e/a/d;)V
    .locals 0

    return-void
.end method

.method public final s3(Lc/d/b/a/e/a/y;)V
    .locals 0

    return-void
.end method

.method public final x2(Lc/d/b/a/e/a/xm2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/gc1;->g:Lc/d/b/a/e/a/yb1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yb1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final y()Lc/d/b/a/e/a/y;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final declared-synchronized y0(Lc/d/b/a/e/a/o3;)V
    .locals 0

    monitor-enter p0

    monitor-exit p0

    return-void
.end method

.method public final declared-synchronized z()Ljava/lang/String;
    .locals 1

    monitor-enter p0

    monitor-exit p0

    const/4 v0, 0x0

    return-object v0
.end method

.method public final zza()V
    .locals 1

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/gc1;->D3(I)V

    return-void
.end method
