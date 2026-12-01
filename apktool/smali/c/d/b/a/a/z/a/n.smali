.class public final synthetic Lc/d/b/a/a/z/a/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/a/z/a/r;

.field public final c:[Lc/d/b/a/e/a/ej0;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/z/a/r;[Lc/d/b/a/e/a/ej0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/n;->b:Lc/d/b/a/a/z/a/r;

    iput-object p2, p0, Lc/d/b/a/a/z/a/n;->c:[Lc/d/b/a/e/a/ej0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/a/z/a/n;->b:Lc/d/b/a/a/z/a/r;

    iget-object v1, p0, Lc/d/b/a/a/z/a/n;->c:[Lc/d/b/a/e/a/ej0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    if-eqz v1, :cond_0

    iget-object v0, v0, Lc/d/b/a/a/z/a/r;->g:Lc/d/b/a/e/a/ah1;

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/ah1;->a:Ljava/util/Deque;

    invoke-interface {v2, v1}, Ljava/util/Deque;->addFirst(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_0
    :goto_0
    return-void
.end method
