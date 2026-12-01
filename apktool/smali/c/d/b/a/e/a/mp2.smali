.class public final Lc/d/b/a/e/a/mp2;
.super Ljava/lang/Thread;
.source ""


# instance fields
.field public final b:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/oo2;

.field public final d:Lc/d/b/a/e/a/kg2;

.field public volatile e:Z

.field public final f:Lc/d/b/a/e/a/um2;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/BlockingQueue;Lc/d/b/a/e/a/oo2;Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/um2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/BlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;",
            "Lc/d/b/a/e/a/oo2;",
            "Lc/d/b/a/e/a/kg2;",
            "Lc/d/b/a/e/a/um2;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/mp2;->e:Z

    iput-object p1, p0, Lc/d/b/a/e/a/mp2;->b:Ljava/util/concurrent/BlockingQueue;

    iput-object p2, p0, Lc/d/b/a/e/a/mp2;->c:Lc/d/b/a/e/a/oo2;

    iput-object p3, p0, Lc/d/b/a/e/a/mp2;->d:Lc/d/b/a/e/a/kg2;

    iput-object p4, p0, Lc/d/b/a/e/a/mp2;->f:Lc/d/b/a/e/a/um2;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/mp2;->b:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/s0;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    const/4 v1, 0x4

    :try_start_0
    const-string v2, "network-queue-take"

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->k()Z

    .line 1
    iget v2, v0, Lc/d/b/a/e/a/s0;->e:I

    .line 2
    invoke-static {v2}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    iget-object v2, p0, Lc/d/b/a/e/a/mp2;->c:Lc/d/b/a/e/a/oo2;

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/oo2;->a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;

    move-result-object v2

    const-string v3, "network-http-complete"

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    iget-boolean v3, v2, Lc/d/b/a/e/a/kr2;->e:Z

    if-eqz v3, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->o()Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v2, "not-modified"

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->f(Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->s()V
    :try_end_0
    .catch Lc/d/b/a/e/a/u8; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :cond_0
    :try_start_1
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->p(Lc/d/b/a/e/a/kr2;)Lc/d/b/a/e/a/a6;

    move-result-object v2

    const-string v3, "network-parse-complete"

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    iget-object v3, v2, Lc/d/b/a/e/a/a6;->b:Lc/d/b/a/e/a/of2;

    if-eqz v3, :cond_1

    iget-object v3, p0, Lc/d/b/a/e/a/mp2;->d:Lc/d/b/a/e/a/kg2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->j()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v2, Lc/d/b/a/e/a/a6;->b:Lc/d/b/a/e/a/of2;
    :try_end_1
    .catch Lc/d/b/a/e/a/u8; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v3, Lc/d/b/a/e/a/nj;

    :try_start_2
    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/nj;->b(Ljava/lang/String;Lc/d/b/a/e/a/of2;)V

    const-string v3, "network-cache-written"

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->n()V

    iget-object v3, p0, Lc/d/b/a/e/a/mp2;->f:Lc/d/b/a/e/a/um2;

    const/4 v4, 0x0

    invoke-virtual {v3, v0, v2, v4}, Lc/d/b/a/e/a/um2;->a(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->r(Lc/d/b/a/e/a/a6;)V
    :try_end_2
    .catch Lc/d/b/a/e/a/u8; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :catchall_0
    move-exception v2

    goto :goto_0

    :catch_0
    move-exception v2

    :try_start_3
    const-string v3, "Unhandled exception %s"

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-virtual {v2}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v5

    .line 3
    invoke-static {v3, v4}, Lc/d/b/a/e/a/bb;->d(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "Volley"

    invoke-static {v4, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 4
    new-instance v3, Lc/d/b/a/e/a/u8;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/u8;-><init>(Ljava/lang/Throwable;)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    iget-object v2, p0, Lc/d/b/a/e/a/mp2;->f:Lc/d/b/a/e/a/um2;

    invoke-virtual {v2, v0, v3}, Lc/d/b/a/e/a/um2;->b(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/u8;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->s()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :catch_1
    move-exception v2

    :try_start_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    iget-object v3, p0, Lc/d/b/a/e/a/mp2;->f:Lc/d/b/a/e/a/um2;

    invoke-virtual {v3, v0, v2}, Lc/d/b/a/e/a/um2;->b(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/u8;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->s()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :goto_0
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    throw v2
.end method

.method public final run()V
    .locals 2

    const/16 v0, 0xa

    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/mp2;->a()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/mp2;->e:Z

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    return-void

    :cond_0
    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it"

    invoke-static {v1, v0}, Lc/d/b/a/e/a/bb;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0
.end method
