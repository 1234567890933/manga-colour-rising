.class public final Lc/d/b/a/e/a/sf1;
.super Lc/d/b/a/e/a/oi;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/kf1;

.field public final c:Lc/d/b/a/e/a/bf1;

.field public final d:Lc/d/b/a/e/a/ig1;

.field public e:Lc/d/b/a/e/a/mj0;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public f:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kf1;Lc/d/b/a/e/a/bf1;Lc/d/b/a/e/a/ig1;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/oi;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/sf1;->f:Z

    iput-object p1, p0, Lc/d/b/a/e/a/sf1;->b:Lc/d/b/a/e/a/kf1;

    iput-object p2, p0, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    iput-object p3, p0, Lc/d/b/a/e/a/sf1;->d:Lc/d/b/a/e/a/ig1;

    return-void
.end method


# virtual methods
.method public final declared-synchronized D(Lc/d/b/a/c/a;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "pause must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/p50;->M0(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized D3(Lc/d/b/a/c/a;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "destroy must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/bf1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Landroid/content/Context;

    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    .line 4
    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/p50;->O0(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final E3()Landroid/os/Bundle;
    .locals 3

    const-string v0, "getAdMetadata can only be called from the UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mj0;->n:Lc/d/b/a/e/a/k60;

    .line 2
    monitor-enter v0

    :try_start_0
    new-instance v1, Landroid/os/Bundle;

    iget-object v2, v0, Lc/d/b/a/e/a/k60;->c:Landroid/os/Bundle;

    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    .line 3
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    :goto_0
    return-object v1
.end method

.method public final declared-synchronized F3(Lc/d/b/a/c/a;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "showAd must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, Landroid/app/Activity;

    if-eqz v1, :cond_1

    move-object v0, p1

    check-cast v0, Landroid/app/Activity;

    :cond_1
    :goto_0
    iget-object p1, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    iget-boolean v1, p0, Lc/d/b/a/e/a/sf1;->f:Z

    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/mj0;->c(ZLandroid/app/Activity;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized G3(Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "#008 Must be called on the main UI thread.: setCustomData"

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->d:Lc/d/b/a/e/a/ig1;

    iput-object p1, v0, Lc/d/b/a/e/a/ig1;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized H3(Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "setImmersiveMode must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iput-boolean p1, p0, Lc/d/b/a/e/a/sf1;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized M1(Lc/d/b/a/c/a;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "resume must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/p50;->N0(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized P()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/mj0;->o:Lc/d/b/a/e/a/r10;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/r10;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    .line 3
    :goto_0
    monitor-exit p0

    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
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
    iget-object v0, p0, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    monitor-exit p0

    return-object v0

    :cond_1
    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
