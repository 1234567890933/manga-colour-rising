.class public final Lc/d/b/a/e/a/zl2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/s0;

.field public final c:Lc/d/b/a/e/a/a6;

.field public final d:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    iput-object p2, p0, Lc/d/b/a/e/a/zl2;->c:Lc/d/b/a/e/a/a6;

    iput-object p3, p0, Lc/d/b/a/e/a/zl2;->d:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/s0;->k()Z

    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->c:Lc/d/b/a/e/a/a6;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/a6;->c:Lc/d/b/a/e/a/u8;

    if-nez v1, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_1

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    iget-object v0, v0, Lc/d/b/a/e/a/a6;->a:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/s0;->q(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    .line 3
    iget-object v2, v0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/s0;->g:Lc/d/b/a/e/a/e4;

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_2

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/e4;->a(Lc/d/b/a/e/a/u8;)V

    .line 4
    :cond_2
    :goto_1
    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->c:Lc/d/b/a/e/a/a6;

    iget-boolean v0, v0, Lc/d/b/a/e/a/a6;->d:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    const-string v1, "intermediate-response"

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->d(Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->b:Lc/d/b/a/e/a/s0;

    const-string v1, "done"

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/s0;->f(Ljava/lang/String;)V

    :goto_2
    iget-object v0, p0, Lc/d/b/a/e/a/zl2;->d:Ljava/lang/Runnable;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_4
    return-void

    :catchall_0
    move-exception v0

    .line 5
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
