.class public final Lc/d/b/a/e/a/pr1;
.super Lc/d/b/a/e/a/jr1;
.source ""


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/jr1;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/tr1;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, Lc/d/b/a/e/a/tr1;->a:Ljava/lang/Thread;

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)V
    .locals 0

    iput-object p2, p1, Lc/d/b/a/e/a/tr1;->b:Lc/d/b/a/e/a/tr1;

    return-void
.end method

.method public final c(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;Lc/d/b/a/e/a/tr1;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ur1<",
            "*>;",
            "Lc/d/b/a/e/a/tr1;",
            "Lc/d/b/a/e/a/tr1;",
            ")Z"
        }
    .end annotation

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lc/d/b/a/e/a/ur1;->p(Lc/d/b/a/e/a/ur1;)Lc/d/b/a/e/a/tr1;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lc/d/b/a/e/a/ur1;->q(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/tr1;)Lc/d/b/a/e/a/tr1;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final d(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/mr1;Lc/d/b/a/e/a/mr1;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ur1<",
            "*>;",
            "Lc/d/b/a/e/a/mr1;",
            "Lc/d/b/a/e/a/mr1;",
            ")Z"
        }
    .end annotation

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lc/d/b/a/e/a/ur1;->r(Lc/d/b/a/e/a/ur1;)Lc/d/b/a/e/a/mr1;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lc/d/b/a/e/a/ur1;->s(Lc/d/b/a/e/a/ur1;Lc/d/b/a/e/a/mr1;)Lc/d/b/a/e/a/mr1;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final e(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ur1<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lc/d/b/a/e/a/ur1;->o(Lc/d/b/a/e/a/ur1;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lc/d/b/a/e/a/ur1;->t(Lc/d/b/a/e/a/ur1;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
