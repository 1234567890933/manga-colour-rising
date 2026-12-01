.class public final Lc/d/b/a/e/a/es1;
.super Lc/d/b/a/e/a/cs1;
.source ""


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/cs1;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/gs1;Ljava/util/Set;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/gs1;",
            "Ljava/util/Set<",
            "Ljava/lang/Throwable;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lc/d/b/a/e/a/gs1;->z(Lc/d/b/a/e/a/gs1;)Ljava/util/Set;

    move-result-object p2

    if-nez p2, :cond_0

    invoke-static {p1, p3}, Lc/d/b/a/e/a/gs1;->A(Lc/d/b/a/e/a/gs1;Ljava/util/Set;)Ljava/util/Set;

    :cond_0
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final b(Lc/d/b/a/e/a/gs1;)I
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lc/d/b/a/e/a/gs1;->B(Lc/d/b/a/e/a/gs1;)I

    move-result v0

    monitor-exit p1

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
