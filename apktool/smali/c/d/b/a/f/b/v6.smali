.class public final Lc/d/b/a/f/b/v6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/v6;->c:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/v6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/f/b/v6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/f/b/v6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, Lc/d/b/a/f/b/v6;->c:Lc/d/b/a/f/b/e6;

    .line 1
    iget-object v3, v2, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v3, v3, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    invoke-virtual {v2}, Lc/d/b/a/f/b/b2;->j()Lc/d/b/a/f/b/p3;

    move-result-object v2

    .line 4
    invoke-virtual {v2}, Lc/d/b/a/f/b/c5;->t()V

    iget-object v2, v2, Lc/d/b/a/f/b/p3;->c:Ljava/lang/String;

    .line 5
    sget-object v4, Lc/d/b/a/f/b/r;->M:Lc/d/b/a/f/b/l3;

    invoke-virtual {v3, v2, v4}, Lc/d/b/a/f/b/c;->i(Ljava/lang/String;Lc/d/b/a/f/b/l3;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/f/b/v6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lc/d/b/a/f/b/v6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/lang/Object;->notify()V

    throw v1

    :catchall_1
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw v1
.end method
