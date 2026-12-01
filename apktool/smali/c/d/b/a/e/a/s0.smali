.class public abstract Lc/d/b/a/e/a/s0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lc/d/b/a/e/a/s0<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/e/a/da;

.field public final c:I

.field public final d:Ljava/lang/String;

.field public final e:I

.field public final f:Ljava/lang/Object;

.field public final g:Lc/d/b/a/e/a/e4;

.field public h:Ljava/lang/Integer;

.field public i:Lc/d/b/a/e/a/f3;

.field public j:Z

.field public k:Lc/d/b/a/e/a/of2;

.field public l:Lc/d/b/a/e/a/ac;

.field public final m:Lc/d/b/a/e/a/bk2;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lc/d/b/a/e/a/e4;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lc/d/b/a/e/a/da;->c:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/da;

    invoke-direct {v0}, Lc/d/b/a/e/a/da;-><init>()V

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iput-object v0, p0, Lc/d/b/a/e/a/s0;->b:Lc/d/b/a/e/a/da;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/s0;->j:Z

    iput-object v1, p0, Lc/d/b/a/e/a/s0;->k:Lc/d/b/a/e/a/of2;

    iput p1, p0, Lc/d/b/a/e/a/s0;->c:I

    iput-object p2, p0, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/s0;->g:Lc/d/b/a/e/a/e4;

    new-instance p1, Lc/d/b/a/e/a/bk2;

    invoke-direct {p1}, Lc/d/b/a/e/a/bk2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/s0;->m:Lc/d/b/a/e/a/bk2;

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    :cond_1
    iput v0, p0, Lc/d/b/a/e/a/s0;->e:I

    return-void
.end method


# virtual methods
.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/s0;

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->h:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object p1, p1, Lc/d/b/a/e/a/s0;->h:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    sub-int/2addr v0, p1

    return v0
.end method

.method public final d(Ljava/lang/String;)V
    .locals 3

    sget-boolean v0, Lc/d/b/a/e/a/da;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->b:Lc/d/b/a/e/a/da;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getId()J

    move-result-wide v1

    invoke-virtual {v0, p1, v1, v2}, Lc/d/b/a/e/a/da;->a(Ljava/lang/String;J)V

    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->i:Lc/d/b/a/e/a/f3;

    if-eqz v0, :cond_1

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/f3;->b:Ljava/util/Set;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/f3;->b:Ljava/util/Set;

    invoke-interface {v2, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iget-object v2, v0, Lc/d/b/a/e/a/f3;->i:Ljava/util/List;

    monitor-enter v2

    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/f3;->i:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/g2;

    invoke-interface {v3}, Lc/d/b/a/e/a/g2;->zza()V

    goto :goto_0

    :cond_0
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x5

    invoke-virtual {v0, p0, v1}, Lc/d/b/a/e/a/f3;->c(Lc/d/b/a/e/a/s0;I)V

    goto :goto_1

    :catchall_0
    move-exception p1

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    .line 2
    :cond_1
    :goto_1
    sget-boolean v0, Lc/d/b/a/e/a/da;->c:Z

    if-eqz v0, :cond_3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    if-eq v2, v3, :cond_2

    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, Lc/d/b/a/e/a/a;

    invoke-direct {v3, p0, p1, v0, v1}, Lc/d/b/a/e/a/a;-><init>(Lc/d/b/a/e/a/s0;Ljava/lang/String;J)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_2
    iget-object v2, p0, Lc/d/b/a/e/a/s0;->b:Lc/d/b/a/e/a/da;

    invoke-virtual {v2, p1, v0, v1}, Lc/d/b/a/e/a/da;->a(Ljava/lang/String;J)V

    iget-object p1, p0, Lc/d/b/a/e/a/s0;->b:Lc/d/b/a/e/a/da;

    invoke-virtual {p0}, Lc/d/b/a/e/a/s0;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/da;->b(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public final g(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->i:Lc/d/b/a/e/a/f3;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0, p1}, Lc/d/b/a/e/a/f3;->c(Lc/d/b/a/e/a/s0;I)V

    :cond_0
    return-void
.end method

.method public final j()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    iget v1, p0, Lc/d/b/a/e/a/s0;->c:I

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/2addr v3, v1

    add-int/2addr v3, v4

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2d

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final k()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public l()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public m()[B
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/s0;->j:Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final o()Z
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/s0;->j:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public abstract p(Lc/d/b/a/e/a/kr2;)Lc/d/b/a/e/a/a6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/kr2;",
            ")",
            "Lc/d/b/a/e/a/a6<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract q(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method

.method public final r(Lc/d/b/a/e/a/a6;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/a6<",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/s0;->l:Lc/d/b/a/e/a/ac;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_4

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/a6;->b:Lc/d/b/a/e/a/of2;

    if-eqz v0, :cond_3

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/of2;->e:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    cmp-long v0, v2, v4

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-gez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    if-eqz v0, :cond_1

    goto :goto_2

    .line 3
    :cond_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/s0;->j()Ljava/lang/String;

    move-result-object v0

    monitor-enter v1

    :try_start_1
    iget-object v4, v1, Lc/d/b/a/e/a/ac;->a:Ljava/util/Map;

    invoke-interface {v4, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v4, :cond_4

    sget-boolean v5, Lc/d/b/a/e/a/bb;->a:Z

    if-eqz v5, :cond_2

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v5, v3

    aput-object v0, v5, v2

    const-string v0, "Releasing %d waiting requests for cacheKey=%s."

    invoke-static {v0, v5}, Lc/d/b/a/e/a/bb;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_2
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/s0;

    iget-object v3, v1, Lc/d/b/a/e/a/ac;->d:Lc/d/b/a/e/a/um2;

    const/4 v4, 0x0

    invoke-virtual {v3, v2, p1, v4}, Lc/d/b/a/e/a/um2;->a(Lc/d/b/a/e/a/s0;Lc/d/b/a/e/a/a6;Ljava/lang/Runnable;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_3
    :goto_2
    invoke-virtual {v1, p0}, Lc/d/b/a/e/a/ac;->a(Lc/d/b/a/e/a/s0;)V

    :cond_4
    return-void

    :catchall_1
    move-exception p1

    .line 4
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1
.end method

.method public final s()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/s0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/s0;->l:Lc/d/b/a/e/a/ac;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    invoke-virtual {v1, p0}, Lc/d/b/a/e/a/ac;->a(Lc/d/b/a/e/a/s0;)V

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    iget v0, p0, Lc/d/b/a/e/a/s0;->e:I

    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const-string v2, "0x"

    if-eqz v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/s0;->k()Z

    iget-object v1, p0, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/s0;->h:Ljava/lang/Integer;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x7

    add-int/2addr v3, v4

    add-int/lit8 v3, v3, 0x6

    add-int/2addr v3, v5

    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "[ ] "

    const-string v4, " "

    invoke-static {v6, v3, v1, v4, v0}, Lc/a/a/a/a;->k(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, " NORMAL "

    invoke-static {v6, v0, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
