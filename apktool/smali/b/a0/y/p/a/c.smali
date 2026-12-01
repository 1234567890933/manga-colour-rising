.class public Lb/a0/y/p/a/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/e;
.implements Lb/a0/y/q/c;
.implements Lb/a0/y/b;


# static fields
.field public static final j:Ljava/lang/String;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lb/a0/y/l;

.field public final d:Lb/a0/y/q/d;

.field public final e:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lb/a0/y/s/p;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lb/a0/y/p/a/b;

.field public g:Z

.field public final h:Ljava/lang/Object;

.field public i:Ljava/lang/Boolean;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "GreedyScheduler"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;Lb/a0/y/l;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    iput-object p1, p0, Lb/a0/y/p/a/c;->b:Landroid/content/Context;

    iput-object p4, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    new-instance p4, Lb/a0/y/q/d;

    invoke-direct {p4, p1, p3, p0}, Lb/a0/y/q/d;-><init>(Landroid/content/Context;Lb/a0/y/t/t/a;Lb/a0/y/q/c;)V

    iput-object p4, p0, Lb/a0/y/p/a/c;->d:Lb/a0/y/q/d;

    new-instance p1, Lb/a0/y/p/a/b;

    .line 1
    iget-object p2, p2, Lb/a0/c;->e:Lb/a0/y/a;

    .line 2
    invoke-direct {p1, p0, p2}, Lb/a0/y/p/a/b;-><init>(Lb/a0/y/p/a/c;Lb/a0/y/a;)V

    iput-object p1, p0, Lb/a0/y/p/a/c;->f:Lb/a0/y/p/a/b;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/a/c;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Z)V
    .locals 6

    .line 1
    iget-object p2, p0, Lb/a0/y/p/a/c;->h:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/a0/y/s/p;

    iget-object v2, v1, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v2, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v3, "Stopping tracking for %s"

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object p1, v4, v5

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v2, p1, v3}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object p1, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    invoke-interface {p1, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Lb/a0/y/p/a/c;->d:Lb/a0/y/q/d;

    iget-object v0, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    invoke-virtual {p1, v0}, Lb/a0/y/q/d;->b(Ljava/lang/Iterable;)V

    :cond_1
    monitor-exit p2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public b(Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    if-nez v0, :cond_0

    .line 1
    iget-object v0, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    .line 2
    iget-object v0, v0, Lb/a0/y/l;->b:Lb/a0/c;

    .line 3
    iget-object v1, p0, Lb/a0/y/p/a/c;->b:Landroid/content/Context;

    invoke-static {v1, v0}, Lb/a0/y/t/i;->a(Landroid/content/Context;Lb/a0/c;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    .line 4
    :cond_0
    iget-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    sget-object v0, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    new-array v1, v1, [Ljava/lang/Throwable;

    const-string v2, "Ignoring schedule request in non-main process"

    invoke-virtual {p1, v0, v2, v1}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    return-void

    .line 5
    :cond_1
    iget-boolean v0, p0, Lb/a0/y/p/a/c;->g:Z

    const/4 v2, 0x1

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    .line 6
    iget-object v0, v0, Lb/a0/y/l;->f:Lb/a0/y/d;

    .line 7
    invoke-virtual {v0, p0}, Lb/a0/y/d;->b(Lb/a0/y/b;)V

    iput-boolean v2, p0, Lb/a0/y/p/a/c;->g:Z

    .line 8
    :cond_2
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v3, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    const-string v4, "Cancelling work ID %s"

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/Throwable;

    invoke-virtual {v0, v3, v2, v1}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Lb/a0/y/p/a/c;->f:Lb/a0/y/p/a/b;

    if-eqz v0, :cond_3

    .line 9
    iget-object v1, v0, Lb/a0/y/p/a/b;->c:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Runnable;

    if-eqz v1, :cond_3

    iget-object v0, v0, Lb/a0/y/p/a/b;->b:Lb/a0/y/a;

    .line 10
    iget-object v0, v0, Lb/a0/y/a;->a:Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    :cond_3
    iget-object v0, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    invoke-virtual {v0, p1}, Lb/a0/y/l;->f(Ljava/lang/String;)V

    return-void
.end method

.method public varargs c([Lb/a0/y/s/p;)V
    .locals 13

    iget-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    if-nez v0, :cond_0

    .line 1
    iget-object v0, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    .line 2
    iget-object v0, v0, Lb/a0/y/l;->b:Lb/a0/c;

    .line 3
    iget-object v1, p0, Lb/a0/y/p/a/c;->b:Landroid/content/Context;

    invoke-static {v1, v0}, Lb/a0/y/t/i;->a(Landroid/content/Context;Lb/a0/c;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    .line 4
    :cond_0
    iget-object v0, p0, Lb/a0/y/p/a/c;->i:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object p1

    sget-object v0, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v2, "Ignoring schedule request in a secondary process"

    new-array v1, v1, [Ljava/lang/Throwable;

    invoke-virtual {p1, v0, v2, v1}, Lb/a0/m;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    return-void

    .line 5
    :cond_1
    iget-boolean v0, p0, Lb/a0/y/p/a/c;->g:Z

    const/4 v2, 0x1

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    .line 6
    iget-object v0, v0, Lb/a0/y/l;->f:Lb/a0/y/d;

    .line 7
    invoke-virtual {v0, p0}, Lb/a0/y/d;->b(Lb/a0/y/b;)V

    iput-boolean v2, p0, Lb/a0/y/p/a/c;->g:Z

    .line 8
    :cond_2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    array-length v4, p1

    move v5, v1

    :goto_0
    if-ge v5, v4, :cond_9

    aget-object v6, p1, v5

    invoke-virtual {v6}, Lb/a0/y/s/p;->a()J

    move-result-wide v7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    iget-object v11, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v12, Lb/a0/t;->b:Lb/a0/t;

    if-ne v11, v12, :cond_8

    cmp-long v7, v9, v7

    if-gez v7, :cond_4

    iget-object v7, p0, Lb/a0/y/p/a/c;->f:Lb/a0/y/p/a/b;

    if-eqz v7, :cond_8

    .line 9
    iget-object v8, v7, Lb/a0/y/p/a/b;->c:Ljava/util/Map;

    iget-object v9, v6, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-interface {v8, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Runnable;

    if-eqz v8, :cond_3

    iget-object v9, v7, Lb/a0/y/p/a/b;->b:Lb/a0/y/a;

    .line 10
    iget-object v9, v9, Lb/a0/y/a;->a:Landroid/os/Handler;

    invoke-virtual {v9, v8}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    :cond_3
    new-instance v8, Lb/a0/y/p/a/a;

    invoke-direct {v8, v7, v6}, Lb/a0/y/p/a/a;-><init>(Lb/a0/y/p/a/b;Lb/a0/y/s/p;)V

    iget-object v9, v7, Lb/a0/y/p/a/b;->c:Ljava/util/Map;

    iget-object v10, v6, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-interface {v9, v10, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-virtual {v6}, Lb/a0/y/s/p;->a()J

    move-result-wide v11

    sub-long/2addr v11, v9

    iget-object v6, v7, Lb/a0/y/p/a/b;->b:Lb/a0/y/a;

    .line 12
    iget-object v6, v6, Lb/a0/y/a;->a:Landroid/os/Handler;

    invoke-virtual {v6, v8, v11, v12}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_1

    .line 13
    :cond_4
    invoke-virtual {v6}, Lb/a0/y/s/p;->b()Z

    move-result v7

    if-eqz v7, :cond_7

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v8, v6, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 14
    iget-boolean v9, v8, Lb/a0/d;->c:Z

    if-eqz v9, :cond_5

    .line 15
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v7

    sget-object v8, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v9, "Ignoring WorkSpec %s, Requires device idle."

    new-array v10, v2, [Ljava/lang/Object;

    aput-object v6, v10, v1

    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    new-array v9, v1, [Ljava/lang/Throwable;

    invoke-virtual {v7, v8, v6, v9}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_5
    const/16 v9, 0x18

    if-lt v7, v9, :cond_6

    invoke-virtual {v8}, Lb/a0/d;->a()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v7

    sget-object v8, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v9, "Ignoring WorkSpec %s, Requires ContentUri triggers."

    new-array v10, v2, [Ljava/lang/Object;

    aput-object v6, v10, v1

    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    new-array v9, v1, [Ljava/lang/Throwable;

    invoke-virtual {v7, v8, v6, v9}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_6
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v6, v6, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v7

    sget-object v8, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v9, "Starting work for %s"

    new-array v10, v2, [Ljava/lang/Object;

    iget-object v11, v6, Lb/a0/y/s/p;->a:Ljava/lang/String;

    aput-object v11, v10, v1

    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    new-array v10, v1, [Ljava/lang/Throwable;

    invoke-virtual {v7, v8, v9, v10}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v7, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    iget-object v6, v6, Lb/a0/y/s/p;->a:Ljava/lang/String;

    .line 16
    iget-object v8, v7, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    new-instance v9, Lb/a0/y/t/k;

    const/4 v10, 0x0

    invoke-direct {v9, v7, v6, v10}, Lb/a0/y/t/k;-><init>(Lb/a0/y/l;Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V

    check-cast v8, Lb/a0/y/t/t/b;

    .line 17
    iget-object v6, v8, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {v6, v9}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    :cond_8
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    .line 18
    :cond_9
    iget-object p1, p0, Lb/a0/y/p/a/c;->h:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_a

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v4

    sget-object v5, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const-string v6, "Starting tracking for [%s]"

    new-array v2, v2, [Ljava/lang/Object;

    const-string v7, ","

    invoke-static {v7, v3}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v1

    invoke-static {v6, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/Throwable;

    invoke-virtual {v4, v5, v2, v1}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v1, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, Lb/a0/y/p/a/c;->d:Lb/a0/y/q/d;

    iget-object v1, p0, Lb/a0/y/p/a/c;->e:Ljava/util/Set;

    invoke-virtual {v0, v1}, Lb/a0/y/q/d;->b(Ljava/lang/Iterable;)V

    :cond_a
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public d(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v2, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const-string v5, "Constraints not met: Cancelling work ID %s"

    invoke-static {v5, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v4, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v1, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    invoke-virtual {v1, v0}, Lb/a0/y/l;->f(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public e(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    sget-object v2, Lb/a0/y/p/a/c;->j:Ljava/lang/String;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const-string v5, "Constraints met: Scheduling work ID %s"

    invoke-static {v5, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v4, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v1, p0, Lb/a0/y/p/a/c;->c:Lb/a0/y/l;

    .line 1
    iget-object v2, v1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    new-instance v3, Lb/a0/y/t/k;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v0, v4}, Lb/a0/y/t/k;-><init>(Lb/a0/y/l;Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V

    check-cast v2, Lb/a0/y/t/t/b;

    .line 2
    iget-object v0, v2, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {v0, v3}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public f()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
