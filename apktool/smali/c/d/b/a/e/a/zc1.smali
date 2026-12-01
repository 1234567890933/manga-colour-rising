.class public final synthetic Lc/d/b/a/e/a/zc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/dd1;

.field public final b:Lc/d/b/a/e/a/qd1;

.field public final c:Lc/d/b/a/e/a/od1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dd1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zc1;->a:Lc/d/b/a/e/a/dd1;

    iput-object p2, p0, Lc/d/b/a/e/a/zc1;->b:Lc/d/b/a/e/a/qd1;

    iput-object p3, p0, Lc/d/b/a/e/a/zc1;->c:Lc/d/b/a/e/a/od1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 14

    iget-object v0, p0, Lc/d/b/a/e/a/zc1;->a:Lc/d/b/a/e/a/dd1;

    iget-object v1, p0, Lc/d/b/a/e/a/zc1;->b:Lc/d/b/a/e/a/qd1;

    iget-object v2, p0, Lc/d/b/a/e/a/zc1;->c:Lc/d/b/a/e/a/od1;

    check-cast p1, Lc/d/b/a/e/a/kd1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, p1, Lc/d/b/a/e/a/kd1;->b:Lc/d/b/a/e/a/ai1;

    iget-object p1, p1, Lc/d/b/a/e/a/kd1;->a:Lc/d/b/a/e/a/xh;

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    iget-object v5, v0, Lc/d/b/a/e/a/dd1;->a:Lc/d/b/a/e/a/rh1;

    check-cast v5, Lc/d/b/a/e/a/sh1;

    .line 2
    monitor-enter v5

    :try_start_0
    iget-object v6, v5, Lc/d/b/a/e/a/sh1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v6, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/qh1;

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Lc/d/b/a/e/a/qh1;->a()Lc/d/b/a/e/a/zh1;

    move-result-object v7

    if-nez v7, :cond_0

    iget-object v8, v5, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 3
    iget v9, v8, Lc/d/b/a/e/a/uh1;->e:I

    add-int/lit8 v9, v9, 0x1

    iput v9, v8, Lc/d/b/a/e/a/uh1;->e:I

    .line 4
    :cond_0
    iget-object v6, v6, Lc/d/b/a/e/a/qh1;->d:Lc/d/b/a/e/a/pi1;

    .line 5
    iget-object v8, v6, Lc/d/b/a/e/a/pi1;->b:Lc/d/b/a/e/a/oi1;

    invoke-virtual {v8}, Lc/d/b/a/e/a/oi1;->a()Lc/d/b/a/e/a/oi1;

    move-result-object v8

    iget-object v6, v6, Lc/d/b/a/e/a/pi1;->b:Lc/d/b/a/e/a/oi1;

    const/4 v9, 0x0

    iput-boolean v9, v6, Lc/d/b/a/e/a/oi1;->b:Z

    iput v9, v6, Lc/d/b/a/e/a/oi1;->c:I

    if-eqz v7, :cond_3

    .line 6
    invoke-static {}, Lc/d/b/a/e/a/so2;->v()Lc/d/b/a/e/a/ko2;

    move-result-object v6

    invoke-static {}, Lc/d/b/a/e/a/jo2;->v()Lc/d/b/a/e/a/io2;

    move-result-object v10

    sget-object v11, Lc/d/b/a/e/a/mo2;->d:Lc/d/b/a/e/a/mo2;

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/io2;->l(Lc/d/b/a/e/a/mo2;)Lc/d/b/a/e/a/io2;

    invoke-static {}, Lc/d/b/a/e/a/po2;->v()Lc/d/b/a/e/a/no2;

    move-result-object v11

    iget-boolean v12, v8, Lc/d/b/a/e/a/oi1;->b:Z

    .line 7
    iget-boolean v13, v11, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v13, :cond_1

    invoke-virtual {v11}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v9, v11, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v13, v11, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v13, Lc/d/b/a/e/a/po2;

    invoke-static {v13, v12}, Lc/d/b/a/e/a/po2;->x(Lc/d/b/a/e/a/po2;Z)V

    .line 8
    iget v8, v8, Lc/d/b/a/e/a/oi1;->c:I

    .line 9
    iget-boolean v12, v11, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v12, :cond_2

    invoke-virtual {v11}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v9, v11, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v9, v11, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v9, Lc/d/b/a/e/a/po2;

    invoke-static {v9, v8}, Lc/d/b/a/e/a/po2;->y(Lc/d/b/a/e/a/po2;I)V

    .line 10
    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/io2;->m(Lc/d/b/a/e/a/no2;)Lc/d/b/a/e/a/io2;

    invoke-virtual {v6, v10}, Lc/d/b/a/e/a/ko2;->l(Lc/d/b/a/e/a/io2;)Lc/d/b/a/e/a/ko2;

    invoke-virtual {v6}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/so2;

    iget-object v8, v7, Lc/d/b/a/e/a/zh1;->a:Lc/d/b/a/e/a/b20;

    .line 11
    iget-object v8, v8, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    .line 12
    new-instance v9, Lc/d/b/a/e/a/f80;

    invoke-direct {v9, v6}, Lc/d/b/a/e/a/f80;-><init>(Lc/d/b/a/e/a/so2;)V

    invoke-virtual {v8, v9}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 13
    :cond_3
    invoke-virtual {v5}, Lc/d/b/a/e/a/sh1;->b()V

    goto :goto_0

    :cond_4
    iget-object v6, v5, Lc/d/b/a/e/a/sh1;->c:Lc/d/b/a/e/a/uh1;

    .line 14
    iget v7, v6, Lc/d/b/a/e/a/uh1;->d:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v6, Lc/d/b/a/e/a/uh1;->d:I

    .line 15
    invoke-virtual {v5}, Lc/d/b/a/e/a/sh1;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v7, v4

    :goto_0
    monitor-exit v5

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit v5

    throw p1

    :cond_5
    move-object v7, v4

    :goto_1
    if-nez v3, :cond_6

    .line 16
    invoke-static {v4}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_3

    :cond_6
    if-eqz v7, :cond_8

    if-eqz p1, :cond_8

    iget-object v1, v1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {v2, v1}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object v1

    invoke-interface {v1}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/b40;

    invoke-interface {v1}, Lc/d/b/a/e/a/b40;->b()Lc/d/b/a/e/a/b20;

    move-result-object v1

    .line 17
    iget-object v2, v1, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    sget-object v4, Lc/d/b/a/e/a/vj1;->x:Lc/d/b/a/e/a/vj1;

    iget-object v5, v1, Lc/d/b/a/e/a/b20;->h:Lc/d/b/a/e/a/hs0;

    .line 18
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, p1, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    invoke-static {v6}, Lc/d/b/a/e/a/gb2;->a(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_7

    new-instance v5, Lc/d/b/a/e/a/wp0;

    const/4 v6, 0x2

    const-string v8, "Pool key missing from removeUrl call."

    invoke-direct {v5, v6, v8}, Lc/d/b/a/e/a/wp0;-><init>(ILjava/lang/String;)V

    .line 19
    new-instance v6, Lc/d/b/a/e/a/xs1;

    invoke-direct {v6, v5}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 20
    :cond_7
    sget-object v6, Lc/d/b/a/e/a/ds0;->a:Lc/d/b/a/e/a/is1;

    new-instance v8, Lc/d/b/a/e/a/es0;

    invoke-direct {v8, v5}, Lc/d/b/a/e/a/es0;-><init>(Lc/d/b/a/e/a/hs0;)V

    new-instance v9, Lc/d/b/a/e/a/fs0;

    invoke-direct {v9, v5}, Lc/d/b/a/e/a/fs0;-><init>(Lc/d/b/a/e/a/hs0;)V

    invoke-virtual {v5, p1, v8, v9, v6}, Lc/d/b/a/e/a/hs0;->a(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/ct1;

    move-result-object v6

    .line 21
    :goto_2
    invoke-virtual {v2, v4, v6}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v2

    new-instance v4, Lc/d/b/a/e/a/a20;

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/a20;-><init>(Lc/d/b/a/e/a/b20;)V

    iget-object v1, v1, Lc/d/b/a/e/a/b20;->j:Ljava/util/concurrent/Executor;

    .line 22
    new-instance v5, Lc/d/b/a/e/a/vs1;

    invoke-direct {v5, v2, v4}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-virtual {v2, v5, v1}, Lc/d/b/a/e/a/ij1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 23
    iget-object v1, v0, Lc/d/b/a/e/a/dd1;->c:Lc/d/b/a/e/a/us1;

    iget-object v0, v0, Lc/d/b/a/e/a/dd1;->b:Ljava/util/concurrent/Executor;

    invoke-static {v2, v1, v0}, Lc/d/b/a/e/a/hu0;->w(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/us1;Ljava/util/concurrent/Executor;)V

    :cond_8
    new-instance v0, Lc/d/b/a/e/a/cd1;

    invoke-direct {v0, v3, p1, v7}, Lc/d/b/a/e/a/cd1;-><init>(Lc/d/b/a/e/a/ai1;Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/zh1;)V

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    :goto_3
    return-object p1
.end method
