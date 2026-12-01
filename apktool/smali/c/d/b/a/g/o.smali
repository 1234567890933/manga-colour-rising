.class public final Lc/d/b/a/g/o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/g/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/g/r<",
        "TTResult;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Ljava/lang/Object;

.field public c:Lc/d/b/a/g/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/g/d<",
            "-TTResult;>;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mLock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/g/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/g/d<",
            "-TTResult;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/g/o;->b:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/g/o;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/g/o;->c:Lc/d/b/a/g/d;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/g/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/g/f<",
            "TTResult;>;)V"
        }
    .end annotation

    invoke-virtual {p1}, Lc/d/b/a/g/f;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/g/o;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/g/o;->c:Lc/d/b/a/g/d;

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lc/d/b/a/g/o;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/g/p;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/g/p;-><init>(Lc/d/b/a/g/o;Lc/d/b/a/g/f;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_1
    :goto_0
    return-void
.end method
