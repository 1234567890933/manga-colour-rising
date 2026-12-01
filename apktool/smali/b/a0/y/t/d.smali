.class public abstract Lb/a0/y/t/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lb/a0/y/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb/a0/y/c;

    invoke-direct {v0}, Lb/a0/y/c;-><init>()V

    iput-object v0, p0, Lb/a0/y/t/d;->b:Lb/a0/y/c;

    return-void
.end method


# virtual methods
.method public a(Lb/a0/y/l;Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p1, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v1

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->l()Lb/a0/y/s/b;

    move-result-object v0

    new-instance v2, Ljava/util/LinkedList;

    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v2, p2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v2}, Ljava/util/LinkedList;->isEmpty()Z

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v3, :cond_1

    invoke-virtual {v2}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    move-object v6, v1

    check-cast v6, Lb/a0/y/s/r;

    invoke-virtual {v6, v3}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v7

    sget-object v8, Lb/a0/t;->d:Lb/a0/t;

    if-eq v7, v8, :cond_0

    sget-object v8, Lb/a0/t;->e:Lb/a0/t;

    if-eq v7, v8, :cond_0

    sget-object v7, Lb/a0/t;->g:Lb/a0/t;

    new-array v5, v5, [Ljava/lang/String;

    aput-object v3, v5, v4

    invoke-virtual {v6, v7, v5}, Lb/a0/y/s/r;->p(Lb/a0/t;[Ljava/lang/String;)I

    :cond_0
    move-object v4, v0

    check-cast v4, Lb/a0/y/s/c;

    invoke-virtual {v4, v3}, Lb/a0/y/s/c;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    .line 3
    :cond_1
    iget-object v0, p1, Lb/a0/y/l;->f:Lb/a0/y/d;

    .line 4
    iget-object v1, v0, Lb/a0/y/d;->l:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v2

    sget-object v3, Lb/a0/y/d;->m:Ljava/lang/String;

    const-string v6, "Processor cancelling %s"

    new-array v7, v5, [Ljava/lang/Object;

    aput-object p2, v7, v4

    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    new-array v7, v4, [Ljava/lang/Throwable;

    invoke-virtual {v2, v3, v6, v7}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v2, v0, Lb/a0/y/d;->j:Ljava/util/Set;

    invoke-interface {v2, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, Lb/a0/y/d;->g:Ljava/util/Map;

    invoke-interface {v2, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/a0/y/o;

    if-eqz v2, :cond_2

    move v4, v5

    :cond_2
    if-nez v2, :cond_3

    iget-object v2, v0, Lb/a0/y/d;->h:Ljava/util/Map;

    invoke-interface {v2, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/a0/y/o;

    :cond_3
    invoke-static {p2, v2}, Lb/a0/y/d;->c(Ljava/lang/String;Lb/a0/y/o;)Z

    if-eqz v4, :cond_4

    invoke-virtual {v0}, Lb/a0/y/d;->h()V

    :cond_4
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object p1, p1, Lb/a0/y/l;->e:Ljava/util/List;

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/a0/y/e;

    invoke-interface {v0, p2}, Lb/a0/y/e;->b(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    return-void

    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public b(Lb/a0/y/l;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lb/a0/y/l;->b:Lb/a0/c;

    .line 2
    iget-object v1, p1, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 3
    iget-object p1, p1, Lb/a0/y/l;->e:Ljava/util/List;

    .line 4
    invoke-static {v0, v1, p1}, Lb/a0/y/f;->a(Lb/a0/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void
.end method

.method public abstract c()V
.end method

.method public run()V
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Lb/a0/y/t/d;->c()V

    iget-object v0, p0, Lb/a0/y/t/d;->b:Lb/a0/y/c;

    sget-object v1, Lb/a0/p;->a:Lb/a0/p$b$c;

    invoke-virtual {v0, v1}, Lb/a0/y/c;->a(Lb/a0/p$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lb/a0/y/t/d;->b:Lb/a0/y/c;

    new-instance v2, Lb/a0/p$b$a;

    invoke-direct {v2, v0}, Lb/a0/p$b$a;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Lb/a0/y/c;->a(Lb/a0/p$b;)V

    :goto_0
    return-void
.end method
