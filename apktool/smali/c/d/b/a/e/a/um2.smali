.class public final Lc/d/b/a/e/a/um2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Landroid/os/Handler;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/yk2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/yk2;-><init>(Landroid/os/Handler;)V

    iput-object v0, p0, Lc/d/b/a/e/a/um2;->a:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;",
            "Lc/d/b/a/e/a/a6<",
            "*>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p1, Lc/d/b/a/e/a/s0;->j:Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v0, "post-response"

    .line 2
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/um2;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/e/a/zl2;

    invoke-direct {v1, p1, p2, p3}, Lc/d/b/a/e/a/zl2;-><init>(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V

    check-cast v0, Lc/d/b/a/e/a/yk2;

    iget-object p1, v0, Lc/d/b/a/e/a/yk2;->b:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception p1

    .line 3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/u8;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;",
            "Lc/d/b/a/e/a/u8;",
            ")V"
        }
    .end annotation

    const-string v0, "post-error"

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    .line 1
    new-instance v0, Lc/d/b/a/e/a/a6;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/a6;-><init>(Lc/d/b/a/e/a/u8;)V

    .line 2
    iget-object p2, p0, Lc/d/b/a/e/a/um2;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/e/a/zl2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v0, v2}, Lc/d/b/a/e/a/zl2;-><init>(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V

    check-cast p2, Lc/d/b/a/e/a/yk2;

    iget-object p1, p2, Lc/d/b/a/e/a/yk2;->b:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
