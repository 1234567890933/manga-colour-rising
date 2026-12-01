.class public final Lc/d/b/a/e/a/r30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/r40;
.implements Lc/d/b/a/e/a/da0;
.implements Lc/d/b/a/e/a/b80;
.implements Lc/d/b/a/e/a/g50;


# instance fields
.field public final b:Lc/d/b/a/e/a/i50;

.field public final c:Lc/d/b/a/e/a/wf1;

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lc/d/b/a/e/a/jt1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/jt1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/i50;Lc/d/b/a/e/a/wf1;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lc/d/b/a/e/a/jt1;

    invoke-direct {v0}, Lc/d/b/a/e/a/jt1;-><init>()V

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    iput-object p1, p0, Lc/d/b/a/e/a/r30;->b:Lc/d/b/a/e/a/i50;

    iput-object p2, p0, Lc/d/b/a/e/a/r30;->c:Lc/d/b/a/e/a/wf1;

    iput-object p3, p0, Lc/d/b/a/e/a/r30;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p4, p0, Lc/d/b/a/e/a/r30;->e:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->g:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/jt1;->k(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/r30;->c:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->S:I

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i50;->zza()V

    return-void
.end method

.method public final declared-synchronized b0(Lc/d/b/a/e/a/xr2;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object p1, p0, Lc/d/b/a/e/a/r30;->g:Ljava/util/concurrent/ScheduledFuture;

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/jt1;->l(Ljava/lang/Throwable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 0

    return-void
.end method

.method public final h()V
    .locals 0

    return-void
.end method

.method public final j()V
    .locals 0

    return-void
.end method

.method public final y(Lc/d/b/a/e/a/mi;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final zza()V
    .locals 5

    sget-object v0, Lc/d/b/a/e/a/w2;->U0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/r30;->c:Lc/d/b/a/e/a/wf1;

    iget v1, v0, Lc/d/b/a/e/a/wf1;->S:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    iget v0, v0, Lc/d/b/a/e/a/wf1;->p:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/r30;->b:Lc/d/b/a/e/a/i50;

    invoke-virtual {v0}, Lc/d/b/a/e/a/i50;->zza()V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->f:Lc/d/b/a/e/a/jt1;

    new-instance v1, Lc/d/b/a/e/a/q30;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/q30;-><init>(Lc/d/b/a/e/a/r30;)V

    iget-object v2, p0, Lc/d/b/a/e/a/r30;->e:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v3, Lc/d/b/a/e/a/vs1;

    invoke-direct {v3, v0, v1}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v0, v3, v2}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/r30;->d:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Lc/d/b/a/e/a/p30;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/p30;-><init>(Lc/d/b/a/e/a/r30;)V

    iget-object v2, p0, Lc/d/b/a/e/a/r30;->c:Lc/d/b/a/e/a/wf1;

    iget v2, v2, Lc/d/b/a/e/a/wf1;->p:I

    int-to-long v2, v2

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v0, v1, v2, v3, v4}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/r30;->g:Ljava/util/concurrent/ScheduledFuture;

    :cond_1
    return-void
.end method
