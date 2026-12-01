.class public final Lc/d/b/a/e/a/sh1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/rh1;


# instance fields
.field public final a:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Lc/d/b/a/e/a/ai1;",
            "Lc/d/b/a/e/a/qh1;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/xh1;

.field public final c:Lc/d/b/a/e/a/uh1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xh1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    iget v1, p1, Lc/d/b/a/e/a/xh1;->g:I

    invoke-direct {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    iput-object v0, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object p1, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    new-instance p1, Lc/d/b/a/e/a/uh1;

    invoke-direct {p1}, Lc/d/b/a/e/a/uh1;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lc/d/b/a/e/a/ai1;Lc/d/b/a/e/a/zh1;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ai1;",
            "Lc/d/b/a/e/a/zh1<",
            "*>;)Z"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/qh1;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v1

    iput-wide v1, p2, Lc/d/b/a/e/a/zh1;->d:J

    const/4 v1, 0x1

    if-nez v0, :cond_c

    new-instance v0, Lc/d/b/a/e/a/qh1;

    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget v3, v2, Lc/d/b/a/e/a/xh1;->g:I

    iget v2, v2, Lc/d/b/a/e/a/xh1;->h:I

    mul-int/lit16 v2, v2, 0x3e8

    invoke-direct {v0, v3, v2}, Lc/d/b/a/e/a/qh1;-><init>(II)V

    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v2

    iget-object v3, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget v4, v3, Lc/d/b/a/e/a/xh1;->f:I

    if-ne v2, v4, :cond_b

    iget v2, v3, Lc/d/b/a/e/a/xh1;->n:I

    add-int/lit8 v3, v2, -0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_a

    const-wide v5, 0x7fffffffffffffffL

    if-eqz v3, :cond_6

    if-eq v3, v1, :cond_3

    const/4 v2, 0x2

    if-eq v3, v2, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const v3, 0x7fffffff

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/qh1;

    .line 3
    iget-object v6, v6, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 4
    iget v6, v6, Lc/d/b/a/e/a/pi1;->d:I

    if-ge v6, v3, :cond_1

    .line 5
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/qh1;

    .line 6
    iget-object v3, v3, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 7
    iget v3, v3, Lc/d/b/a/e/a/pi1;->d:I

    .line 8
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/ai1;

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_9

    :goto_1
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    goto/16 :goto_4

    :cond_3
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/qh1;

    .line 9
    iget-object v7, v7, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 10
    iget-wide v7, v7, Lc/d/b/a/e/a/pi1;->c:J

    cmp-long v7, v7, v5

    if-gez v7, :cond_4

    .line 11
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/qh1;

    .line 12
    iget-object v4, v4, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 13
    iget-wide v5, v4, Lc/d/b/a/e/a/pi1;->c:J

    .line 14
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lc/d/b/a/e/a/ai1;

    goto :goto_2

    :cond_5
    if-eqz v4, :cond_9

    goto :goto_1

    :cond_6
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/qh1;

    .line 15
    iget-object v7, v7, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 16
    iget-wide v7, v7, Lc/d/b/a/e/a/pi1;->a:J

    cmp-long v7, v7, v5

    if-gez v7, :cond_7

    .line 17
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/qh1;

    .line 18
    iget-object v4, v4, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 19
    iget-wide v5, v4, Lc/d/b/a/e/a/pi1;->a:J

    .line 20
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lc/d/b/a/e/a/ai1;

    goto :goto_3

    :cond_8
    if-eqz v4, :cond_9

    goto :goto_1

    :goto_4
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    :goto_5
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 21
    iget v3, v2, Lc/d/b/a/e/a/uh1;->c:I

    add-int/2addr v3, v1

    iput v3, v2, Lc/d/b/a/e/a/uh1;->c:I

    iget-object v2, v2, Lc/d/b/a/e/a/uh1;->a:Lc/d/b/a/e/a/th1;

    iput-boolean v1, v2, Lc/d/b/a/e/a/th1;->c:Z

    goto :goto_6

    .line 22
    :cond_a
    throw v4

    :cond_b
    :goto_6
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 23
    iget v2, p1, Lc/d/b/a/e/a/uh1;->b:I

    add-int/2addr v2, v1

    iput v2, p1, Lc/d/b/a/e/a/uh1;->b:I

    iget-object p1, p1, Lc/d/b/a/e/a/uh1;->a:Lc/d/b/a/e/a/th1;

    iput-boolean v1, p1, Lc/d/b/a/e/a/th1;->b:Z

    .line 24
    :cond_c
    iget-object p1, v0, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 25
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 27
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    iput-wide v2, p1, Lc/d/b/a/e/a/pi1;->c:J

    iget v2, p1, Lc/d/b/a/e/a/pi1;->d:I

    add-int/2addr v2, v1

    iput v2, p1, Lc/d/b/a/e/a/pi1;->d:I

    .line 28
    invoke-virtual {v0}, Lc/d/b/a/e/a/qh1;->c()V

    iget-object p1, v0, Lc/d/b/a/e/a/qh1;->a:Ljava/util/LinkedList;

    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    move-result p1

    iget v2, v0, Lc/d/b/a/e/a/qh1;->b:I

    const/4 v3, 0x0

    if-ne p1, v2, :cond_d

    move p1, v3

    goto :goto_7

    :cond_d
    iget-object p1, v0, Lc/d/b/a/e/a/qh1;->a:Ljava/util/LinkedList;

    invoke-virtual {p1, p2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    move p1, v1

    .line 29
    :goto_7
    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 30
    iget v4, v2, Lc/d/b/a/e/a/uh1;->f:I

    add-int/2addr v4, v1

    iput v4, v2, Lc/d/b/a/e/a/uh1;->f:I

    .line 31
    iget-object v1, v2, Lc/d/b/a/e/a/uh1;->a:Lc/d/b/a/e/a/th1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/th1;->a()Lc/d/b/a/e/a/th1;

    move-result-object v1

    iget-object v2, v2, Lc/d/b/a/e/a/uh1;->a:Lc/d/b/a/e/a/th1;

    iput-boolean v3, v2, Lc/d/b/a/e/a/th1;->b:Z

    iput-boolean v3, v2, Lc/d/b/a/e/a/th1;->c:Z

    .line 32
    iget-object v0, v0, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 33
    iget-object v2, v0, Lc/d/b/a/e/a/pi1;->b:Lc/d/b/a/e/a/oi1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/oi1;->a()Lc/d/b/a/e/a/oi1;

    move-result-object v2

    iget-object v0, v0, Lc/d/b/a/e/a/pi1;->b:Lc/d/b/a/e/a/oi1;

    iput-boolean v3, v0, Lc/d/b/a/e/a/oi1;->b:Z

    iput v3, v0, Lc/d/b/a/e/a/oi1;->c:I

    .line 34
    invoke-static {}, Lc/d/b/a/e/a/so2;->v()Lc/d/b/a/e/a/ko2;

    move-result-object v0

    invoke-static {}, Lc/d/b/a/e/a/jo2;->v()Lc/d/b/a/e/a/io2;

    move-result-object v4

    sget-object v5, Lc/d/b/a/e/a/mo2;->d:Lc/d/b/a/e/a/mo2;

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/io2;->l(Lc/d/b/a/e/a/mo2;)Lc/d/b/a/e/a/io2;

    invoke-static {}, Lc/d/b/a/e/a/ro2;->v()Lc/d/b/a/e/a/qo2;

    move-result-object v5

    iget-boolean v6, v1, Lc/d/b/a/e/a/th1;->b:Z

    .line 35
    iget-boolean v7, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v7, :cond_e

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_e
    iget-object v7, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v7, Lc/d/b/a/e/a/ro2;

    invoke-static {v7, v6}, Lc/d/b/a/e/a/ro2;->x(Lc/d/b/a/e/a/ro2;Z)V

    .line 36
    iget-boolean v1, v1, Lc/d/b/a/e/a/th1;->c:Z

    .line 37
    iget-boolean v6, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_f

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_f
    iget-object v6, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/ro2;

    invoke-static {v6, v1}, Lc/d/b/a/e/a/ro2;->y(Lc/d/b/a/e/a/ro2;Z)V

    .line 38
    iget v1, v2, Lc/d/b/a/e/a/oi1;->c:I

    .line 39
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_10

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_10
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/ro2;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/ro2;->z(Lc/d/b/a/e/a/ro2;I)V

    .line 40
    iget-boolean v1, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_11

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_11
    iget-object v1, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/jo2;

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ro2;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/jo2;->z(Lc/d/b/a/e/a/jo2;Lc/d/b/a/e/a/ro2;)V

    .line 41
    invoke-virtual {v0, v4}, Lc/d/b/a/e/a/ko2;->l(Lc/d/b/a/e/a/io2;)Lc/d/b/a/e/a/ko2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/so2;

    iget-object p2, p2, Lc/d/b/a/e/a/zh1;->a:Lc/d/b/a/e/a/b20;

    .line 42
    iget-object p2, p2, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    .line 43
    new-instance v1, Lc/d/b/a/e/a/g80;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/g80;-><init>(Lc/d/b/a/e/a/so2;)V

    invoke-virtual {p2, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 44
    invoke-virtual {p0}, Lc/d/b/a/e/a/sh1;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final b()V
    .locals 9

    sget-object v0, Lc/d/b/a/e/a/w2;->N3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget-object v1, v1, Lc/d/b/a/e/a/xh1;->e:Lc/d/b/a/e/a/vh1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " PoolCollection"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\n\tPool does not exist: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lc/d/b/a/e/a/uh1;->d:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "\n\tNew pools created: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lc/d/b/a/e/a/uh1;->b:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "\n\tPools removed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lc/d/b/a/e/a/uh1;->c:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "\n\tEntries added: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lc/d/b/a/e/a/uh1;->f:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "\n\tNo entries retrieved: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, v1, Lc/d/b/a/e/a/uh1;->e:I

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, ". "

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "#"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/ai1;

    invoke-interface {v6}, Lc/d/b/a/e/a/ai1;->hashCode()I

    move-result v6

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "    "

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v6, v3

    :goto_1
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/qh1;

    invoke-virtual {v7}, Lc/d/b/a/e/a/qh1;->b()I

    move-result v7

    if-ge v6, v7, :cond_0

    const-string v7, "[O]"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_0
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/qh1;

    invoke-virtual {v6}, Lc/d/b/a/e/a/qh1;->b()I

    move-result v6

    :goto_2
    iget-object v7, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget v7, v7, Lc/d/b/a/e/a/xh1;->g:I

    if-ge v6, v7, :cond_1

    const-string v7, "[ ]"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/d/b/a/e/a/qh1;

    .line 5
    iget-object v5, v5, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 6
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Created: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v7, v5, Lc/d/b/a/e/a/pi1;->a:J

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, " Last accessed: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v7, v5, Lc/d/b/a/e/a/pi1;->c:J

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, " Accesses: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v7, v5, Lc/d/b/a/e/a/pi1;->d:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "\nEntries retrieved: Valid: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v7, v5, Lc/d/b/a/e/a/pi1;->e:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " Stale: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, v5, Lc/d/b/a/e/a/pi1;->f:I

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 7
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_0

    :cond_2
    :goto_3
    iget-object v1, p0, Lc/d/b/a/e/a/sh1;->b:Lc/d/b/a/e/a/xh1;

    iget v1, v1, Lc/d/b/a/e/a/xh1;->f:I

    if-ge v4, v1, :cond_3

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ".\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    :cond_4
    return-void
.end method
