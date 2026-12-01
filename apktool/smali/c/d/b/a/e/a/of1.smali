.class public final Lc/d/b/a/e/a/of1;
.super Lc/d/b/a/e/a/bj;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/kf1;

.field public final c:Lc/d/b/a/e/a/bf1;

.field public final d:Ljava/lang/String;

.field public final e:Lc/d/b/a/e/a/ig1;

.field public final f:Landroid/content/Context;

.field public g:Lc/d/b/a/e/a/mj0;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public h:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/e/a/kf1;Landroid/content/Context;Lc/d/b/a/e/a/bf1;Lc/d/b/a/e/a/ig1;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/bj;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/of1;->d:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/of1;->b:Lc/d/b/a/e/a/kf1;

    iput-object p4, p0, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    iput-object p5, p0, Lc/d/b/a/e/a/of1;->e:Lc/d/b/a/e/a/ig1;

    iput-object p3, p0, Lc/d/b/a/e/a/of1;->f:Landroid/content/Context;

    sget-object p1, Lc/d/b/a/e/a/w2;->p0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/of1;->h:Z

    return-void
.end method


# virtual methods
.method public final declared-synchronized D3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;)V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x2

    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, Lc/d/b/a/e/a/of1;->H3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized E3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;)V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x3

    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, Lc/d/b/a/e/a/of1;->H3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized F3(Lc/d/b/a/c/a;Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-nez v0, :cond_0

    const-string p1, "Rewarded can not be shown before loaded"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    const/16 p2, 0x9

    const/4 v0, 0x0

    invoke-static {p2, v0, v0}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/bf1;->b0(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    iget-object v0, p0, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    invoke-virtual {v0, p2, p1}, Lc/d/b/a/e/a/mj0;->c(ZLandroid/app/Activity;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized G3(Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setImmersiveMode must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iput-boolean p1, p0, Lc/d/b/a/e/a/of1;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized H3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;I)V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/bf1;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 2
    sget-object p2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p2, p2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 3
    iget-object p2, p0, Lc/d/b/a/e/a/of1;->f:Landroid/content/Context;

    invoke-static {p2}, Lc/d/b/a/a/v/b/g1;->h(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p1, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "Failed to load the ad because app ID is missing."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    const/4 p2, 0x4

    const/4 p3, 0x0

    invoke-static {p2, p3, p3}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/bf1;->Q(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :goto_0
    :try_start_1
    iget-object p2, p0, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p2, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    :try_start_2
    new-instance p2, Lc/d/b/a/e/a/df1;

    invoke-direct {p2}, Lc/d/b/a/e/a/df1;-><init>()V

    iget-object v0, p0, Lc/d/b/a/e/a/of1;->b:Lc/d/b/a/e/a/kf1;

    .line 4
    iget-object v1, v0, Lc/d/b/a/e/a/kf1;->g:Lc/d/b/a/e/a/lg1;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/lg1;->o:Lc/d/b/a/e/a/cg1;

    .line 6
    iput p3, v1, Lc/d/b/a/e/a/cg1;->a:I

    .line 7
    iget-object p3, p0, Lc/d/b/a/e/a/of1;->d:Ljava/lang/String;

    new-instance v1, Lc/d/b/a/e/a/nf1;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/nf1;-><init>(Lc/d/b/a/e/a/of1;)V

    invoke-virtual {v0, p1, p3, p2, v1}, Lc/d/b/a/e/a/kf1;->b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
