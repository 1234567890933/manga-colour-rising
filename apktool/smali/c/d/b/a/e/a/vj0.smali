.class public final Lc/d/b/a/e/a/vj0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/n;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/hk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hk0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/vj0;->b:Lc/d/b/a/e/a/hk0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/vj0;->b:Lc/d/b/a/e/a/hk0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/hk0;->g:Lc/d/b/a/e/a/e70;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Lc/d/b/a/e/a/e70;->g:Z

    if-nez v1, :cond_1

    iget-object v1, v0, Lc/d/b/a/e/a/e70;->h:Ljava/util/concurrent/ScheduledFuture;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ljava/util/concurrent/ScheduledFuture;->isCancelled()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lc/d/b/a/e/a/e70;->h:Ljava/util/concurrent/ScheduledFuture;

    invoke-interface {v1, v2}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    iget-wide v3, v0, Lc/d/b/a/e/a/e70;->e:J

    iget-object v1, v0, Lc/d/b/a/e/a/e70;->d:Lc/d/b/a/b/k/b;

    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v5

    sub-long/2addr v3, v5

    iput-wide v3, v0, Lc/d/b/a/e/a/e70;->f:J

    goto :goto_0

    :cond_0
    const-wide/16 v3, -0x1

    iput-wide v3, v0, Lc/d/b/a/e/a/e70;->f:J

    :goto_0
    iput-boolean v2, v0, Lc/d/b/a/e/a/e70;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final e()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/vj0;->b:Lc/d/b/a/e/a/hk0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/hk0;->g:Lc/d/b/a/e/a/e70;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Lc/d/b/a/e/a/e70;->g:Z

    if-eqz v1, :cond_1

    iget-wide v1, v0, Lc/d/b/a/e/a/e70;->f:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    iget-object v1, v0, Lc/d/b/a/e/a/e70;->h:Ljava/util/concurrent/ScheduledFuture;

    invoke-interface {v1}, Ljava/util/concurrent/ScheduledFuture;->isCancelled()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v1, v0, Lc/d/b/a/e/a/e70;->f:J

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/e70;->N0(J)V

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, v0, Lc/d/b/a/e/a/e70;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
