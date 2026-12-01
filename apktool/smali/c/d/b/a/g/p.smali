.class public final Lc/d/b/a/g/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/g/f;

.field public final synthetic c:Lc/d/b/a/g/o;


# direct methods
.method public constructor <init>(Lc/d/b/a/g/o;Lc/d/b/a/g/f;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/g/p;->c:Lc/d/b/a/g/o;

    iput-object p2, p0, Lc/d/b/a/g/p;->b:Lc/d/b/a/g/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/g/p;->c:Lc/d/b/a/g/o;

    .line 1
    iget-object v0, v0, Lc/d/b/a/g/o;->b:Ljava/lang/Object;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/g/p;->c:Lc/d/b/a/g/o;

    .line 3
    iget-object v1, v1, Lc/d/b/a/g/o;->c:Lc/d/b/a/g/d;

    if-eqz v1, :cond_0

    .line 4
    iget-object v2, p0, Lc/d/b/a/g/p;->b:Lc/d/b/a/g/f;

    invoke-virtual {v2}, Lc/d/b/a/g/f;->b()Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/g/h;

    .line 5
    iget-object v1, v1, Lc/d/b/a/g/h;->a:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 6
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
