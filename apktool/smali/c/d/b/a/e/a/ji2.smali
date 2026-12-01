.class public final Lc/d/b/a/e/a/ji2;
.super Ljava/lang/Thread;
.source ""


# static fields
.field public static final h:Z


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

.field public final c:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/kg2;

.field public volatile e:Z

.field public final f:Lc/d/b/a/e/a/ac;

.field public final g:Lc/d/b/a/e/a/um2;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    sget-boolean v0, Lc/d/b/a/e/a/bb;->a:Z

    sput-boolean v0, Lc/d/b/a/e/a/ji2;->h:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/BlockingQueue;Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/um2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/BlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;",
            "Ljava/util/concurrent/BlockingQueue<",
            "Lc/d/b/a/e/a/s0<",
            "*>;>;",
            "Lc/d/b/a/e/a/kg2;",
            "Lc/d/b/a/e/a/um2;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/ji2;->e:Z

    iput-object p1, p0, Lc/d/b/a/e/a/ji2;->b:Ljava/util/concurrent/BlockingQueue;

    iput-object p2, p0, Lc/d/b/a/e/a/ji2;->c:Ljava/util/concurrent/BlockingQueue;

    iput-object p3, p0, Lc/d/b/a/e/a/ji2;->d:Lc/d/b/a/e/a/kg2;

    iput-object p4, p0, Lc/d/b/a/e/a/ji2;->g:Lc/d/b/a/e/a/um2;

    new-instance p1, Lc/d/b/a/e/a/ac;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p2, p4, p3}, Lc/d/b/a/e/a/ac;-><init>(Lc/d/b/a/e/a/ji2;Ljava/util/concurrent/BlockingQueue;Lc/d/b/a/e/a/um2;[B)V

    iput-object p1, p0, Lc/d/b/a/e/a/ji2;->f:Lc/d/b/a/e/a/ac;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 12

    iget-object v0, p0, Lc/d/b/a/e/a/ji2;->b:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/s0;

    const-string v1, "cache-queue-take"

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->g(I)V

    const/4 v2, 0x2

    :try_start_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->k()Z

    iget-object v3, p0, Lc/d/b/a/e/a/ji2;->d:Lc/d/b/a/e/a/kg2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->j()Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    check-cast v3, Lc/d/b/a/e/a/nj;

    :try_start_1
    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/nj;->a(Ljava/lang/String;)Lc/d/b/a/e/a/of2;

    move-result-object v3

    if-nez v3, :cond_1

    const-string v1, "cache-miss"

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->f:Lc/d/b/a/e/a/ac;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ac;->b(Lc/d/b/a/e/a/s0;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v1, v0}, Ljava/util/concurrent/BlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_0
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    .line 1
    :cond_1
    :try_start_2
    iget-wide v4, v3, Lc/d/b/a/e/a/of2;->e:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    cmp-long v4, v4, v6

    const/4 v5, 0x0

    if-gez v4, :cond_2

    move v4, v1

    goto :goto_0

    :cond_2
    move v4, v5

    :goto_0
    if-eqz v4, :cond_4

    const-string v1, "cache-hit-expired"

    .line 2
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    .line 3
    iput-object v3, v0, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->f:Lc/d/b/a/e/a/ac;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ac;->b(Lc/d/b/a/e/a/s0;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v1, v0}, Ljava/util/concurrent/BlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_3
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :cond_4
    :try_start_3
    const-string v4, "cache-hit"

    invoke-virtual {v0, v4}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    new-instance v4, Lc/d/b/a/e/a/kr2;

    iget-object v8, v3, Lc/d/b/a/e/a/of2;->a:[B

    iget-object v9, v3, Lc/d/b/a/e/a/of2;->g:Ljava/util/Map;

    .line 5
    invoke-static {v9}, Lc/d/b/a/e/a/kr2;->a(Ljava/util/Map;)Ljava/util/List;

    move-result-object v10

    const/16 v7, 0xc8

    const/4 v11, 0x0

    move-object v6, v4

    invoke-direct/range {v6 .. v11}, Lc/d/b/a/e/a/kr2;-><init>(I[BLjava/util/Map;Ljava/util/List;Z)V

    .line 6
    invoke-virtual {v0, v4}, Lc/d/b/a/e/a/s0;->p(Lc/d/b/a/e/a/kr2;)Lc/d/b/a/e/a/a6;

    move-result-object v4

    const-string v6, "cache-hit-parsed"

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    .line 7
    iget-object v6, v4, Lc/d/b/a/e/a/a6;->c:Lc/d/b/a/e/a/u8;

    if-nez v6, :cond_5

    move v5, v1

    :cond_5
    const/4 v6, 0x0

    if-nez v5, :cond_8

    const-string v1, "cache-parsing-failed"

    .line 8
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->d:Lc/d/b/a/e/a/kg2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->j()Ljava/lang/String;

    move-result-object v3

    check-cast v1, Lc/d/b/a/e/a/nj;

    .line 9
    monitor-enter v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v1, v3}, Lc/d/b/a/e/a/nj;->a(Ljava/lang/String;)Lc/d/b/a/e/a/of2;

    move-result-object v4

    if-eqz v4, :cond_6

    const-wide/16 v7, 0x0

    iput-wide v7, v4, Lc/d/b/a/e/a/of2;->f:J

    iput-wide v7, v4, Lc/d/b/a/e/a/of2;->e:J

    invoke-virtual {v1, v3, v4}, Lc/d/b/a/e/a/nj;->b(Ljava/lang/String;Lc/d/b/a/e/a/of2;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_6
    :try_start_5
    monitor-exit v1

    .line 10
    iput-object v6, v0, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    .line 11
    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->f:Lc/d/b/a/e/a/ac;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ac;->b(Lc/d/b/a/e/a/s0;)Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->c:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v1, v0}, Ljava/util/concurrent/BlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :cond_7
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :catchall_0
    move-exception v3

    .line 12
    :try_start_6
    monitor-exit v1

    throw v3

    .line 13
    :cond_8
    iget-wide v7, v3, Lc/d/b/a/e/a/of2;->f:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    cmp-long v5, v7, v9

    if-gez v5, :cond_9

    const-string v5, "cache-hit-refresh-needed"

    invoke-virtual {v0, v5}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    .line 14
    iput-object v3, v0, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    .line 15
    iput-boolean v1, v4, Lc/d/b/a/e/a/a6;->d:Z

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->f:Lc/d/b/a/e/a/ac;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ac;->b(Lc/d/b/a/e/a/s0;)Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->g:Lc/d/b/a/e/a/um2;

    new-instance v3, Lc/d/b/a/e/a/jh2;

    invoke-direct {v3, p0, v0}, Lc/d/b/a/e/a/jh2;-><init>(Lc/d/b/a/e/a/ji2;Lc/d/b/a/e/a/s0;)V

    invoke-virtual {v1, v0, v4, v3}, Lc/d/b/a/e/a/um2;->a(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_9
    iget-object v1, p0, Lc/d/b/a/e/a/ji2;->g:Lc/d/b/a/e/a/um2;

    invoke-virtual {v1, v0, v4, v6}, Lc/d/b/a/e/a/um2;->a(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_1
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->g(I)V

    return-void

    :catchall_1
    move-exception v1

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/s0;->g(I)V

    throw v1
.end method

.method public final run()V
    .locals 3

    sget-boolean v0, Lc/d/b/a/e/a/ji2;->h:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-array v0, v1, [Ljava/lang/Object;

    const-string v2, "start new dispatcher"

    invoke-static {v2, v0}, Lc/d/b/a/e/a/bb;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    const/16 v0, 0xa

    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/ji2;->d:Lc/d/b/a/e/a/kg2;

    check-cast v0, Lc/d/b/a/e/a/nj;

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj;->c()V

    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/ji2;->a()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/ji2;->e:Z

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    return-void

    :cond_1
    new-array v0, v1, [Ljava/lang/Object;

    const-string v2, "Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it"

    invoke-static {v2, v0}, Lc/d/b/a/e/a/bb;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0
.end method
