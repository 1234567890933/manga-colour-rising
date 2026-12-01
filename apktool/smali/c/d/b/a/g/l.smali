.class public final Lc/d/b/a/g/l;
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

.field public c:Lc/d/b/a/g/b;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "mLock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lc/d/b/a/g/b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/g/l;->b:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/g/l;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lc/d/b/a/g/l;->c:Lc/d/b/a/g/b;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/g/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/g/f<",
            "TTResult;>;)V"
        }
    .end annotation

    check-cast p1, Lc/d/b/a/g/t;

    .line 1
    iget-boolean p1, p1, Lc/d/b/a/g/t;->d:Z

    if-eqz p1, :cond_1

    .line 2
    iget-object p1, p0, Lc/d/b/a/g/l;->b:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/g/l;->c:Lc/d/b/a/g/b;

    if-nez v0, :cond_0

    monitor-exit p1

    return-void

    :cond_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lc/d/b/a/g/l;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lc/d/b/a/g/k;

    invoke-direct {v0, p0}, Lc/d/b/a/g/k;-><init>(Lc/d/b/a/g/l;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_1
    :goto_0
    return-void
.end method
