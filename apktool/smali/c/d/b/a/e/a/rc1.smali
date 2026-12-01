.class public final synthetic Lc/d/b/a/e/a/rc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/xc1;

.field public final b:Lc/d/b/a/e/a/qd1;

.field public final c:Lc/d/b/a/e/a/vc1;

.field public final d:Lc/d/b/a/e/a/od1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xc1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/vc1;Lc/d/b/a/e/a/od1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/rc1;->a:Lc/d/b/a/e/a/xc1;

    iput-object p2, p0, Lc/d/b/a/e/a/rc1;->b:Lc/d/b/a/e/a/qd1;

    iput-object p3, p0, Lc/d/b/a/e/a/rc1;->c:Lc/d/b/a/e/a/vc1;

    iput-object p4, p0, Lc/d/b/a/e/a/rc1;->d:Lc/d/b/a/e/a/od1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 13

    iget-object v0, p0, Lc/d/b/a/e/a/rc1;->a:Lc/d/b/a/e/a/xc1;

    iget-object v1, p0, Lc/d/b/a/e/a/rc1;->b:Lc/d/b/a/e/a/qd1;

    iget-object v2, p0, Lc/d/b/a/e/a/rc1;->c:Lc/d/b/a/e/a/vc1;

    iget-object v3, p0, Lc/d/b/a/e/a/rc1;->d:Lc/d/b/a/e/a/od1;

    check-cast p1, Lc/d/b/a/e/a/cd1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_8

    iget-object v11, p1, Lc/d/b/a/e/a/cd1;->a:Lc/d/b/a/e/a/ai1;

    new-instance v12, Lc/d/b/a/e/a/vc1;

    iget-object v5, v2, Lc/d/b/a/e/a/vc1;->a:Lc/d/b/a/e/a/od1;

    iget-object v6, v2, Lc/d/b/a/e/a/vc1;->b:Lc/d/b/a/e/a/qd1;

    iget-object v7, v2, Lc/d/b/a/e/a/vc1;->c:Lc/d/b/a/e/a/ds2;

    iget-object v8, v2, Lc/d/b/a/e/a/vc1;->d:Ljava/lang/String;

    iget-object v9, v2, Lc/d/b/a/e/a/vc1;->e:Ljava/util/concurrent/Executor;

    iget-object v10, v2, Lc/d/b/a/e/a/vc1;->f:Lc/d/b/a/e/a/os2;

    move-object v4, v12

    invoke-direct/range {v4 .. v11}, Lc/d/b/a/e/a/vc1;-><init>(Lc/d/b/a/e/a/od1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/ai1;)V

    iget-object v2, p1, Lc/d/b/a/e/a/cd1;->c:Lc/d/b/a/e/a/zh1;

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    iput-object v4, v0, Lc/d/b/a/e/a/xc1;->d:Lc/d/b/a/e/a/b40;

    iget-object v2, v0, Lc/d/b/a/e/a/xc1;->c:Lc/d/b/a/e/a/ni1;

    .line 2
    iget-object v2, v2, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    invoke-virtual {v2, v12}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/cd1;->c:Lc/d/b/a/e/a/zh1;

    invoke-virtual {v0, p1, v1, v3}, Lc/d/b/a/e/a/xc1;->c(Lc/d/b/a/e/a/zh1;Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto/16 :goto_5

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/xc1;->c:Lc/d/b/a/e/a/ni1;

    .line 4
    monitor-enter v2

    .line 5
    :try_start_0
    iget-object v5, v2, Lc/d/b/a/e/a/ni1;->d:Lc/d/b/a/e/a/ct1;

    if-eqz v5, :cond_2

    invoke-interface {v5}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_0

    :cond_1
    const/4 v5, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v5, 0x1

    :goto_1
    if-eqz v5, :cond_3

    goto :goto_3

    .line 6
    :cond_3
    iget v5, v2, Lc/d/b/a/e/a/ni1;->i:I

    const/4 v6, 0x2

    if-ne v5, v6, :cond_4

    goto :goto_3

    :cond_4
    iget-object v5, v2, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    invoke-interface {v5}, Lc/d/b/a/e/a/mi1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-virtual {v12}, Lc/d/b/a/e/a/vc1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v5

    if-eqz v5, :cond_6

    iget-object v5, v2, Lc/d/b/a/e/a/ni1;->b:Lc/d/b/a/e/a/mi1;

    invoke-interface {v5}, Lc/d/b/a/e/a/mi1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v5

    invoke-virtual {v12}, Lc/d/b/a/e/a/vc1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v7

    invoke-interface {v5, v7}, Lc/d/b/a/e/a/ai1;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_2

    :cond_5
    iput v6, v2, Lc/d/b/a/e/a/ni1;->i:I

    iget-object v4, v2, Lc/d/b/a/e/a/ni1;->c:Lc/d/b/a/e/a/jt1;

    new-instance v5, Lc/d/b/a/e/a/hi1;

    invoke-direct {v5, v2}, Lc/d/b/a/e/a/hi1;-><init>(Lc/d/b/a/e/a/ni1;)V

    invoke-virtual {v12}, Lc/d/b/a/e/a/vc1;->zza()Ljava/util/concurrent/Executor;

    move-result-object v6

    invoke-static {v4, v5, v6}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v4

    goto :goto_3

    :cond_6
    :goto_2
    const/4 v5, 0x3

    iput v5, v2, Lc/d/b/a/e/a/ni1;->i:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    monitor-exit v2

    if-eqz v4, :cond_7

    .line 7
    iget-object p1, v1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    invoke-interface {v3, p1}, Lc/d/b/a/e/a/od1;->a(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/a40;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/a/a40;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/b40;

    iput-object p1, v0, Lc/d/b/a/e/a/xc1;->d:Lc/d/b/a/e/a/b40;

    new-instance p1, Lc/d/b/a/e/a/tc1;

    invoke-direct {p1, v0, v3}, Lc/d/b/a/e/a/tc1;-><init>(Lc/d/b/a/e/a/xc1;Lc/d/b/a/e/a/od1;)V

    iget-object v0, v0, Lc/d/b/a/e/a/xc1;->e:Ljava/util/concurrent/Executor;

    invoke-static {v4, p1, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_5

    :cond_7
    iget-object v2, v0, Lc/d/b/a/e/a/xc1;->c:Lc/d/b/a/e/a/ni1;

    .line 8
    iget-object v2, v2, Lc/d/b/a/e/a/ni1;->g:Ljava/util/LinkedList;

    invoke-virtual {v2, v12}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    new-instance v2, Lc/d/b/a/e/a/qd1;

    iget-object v1, v1, Lc/d/b/a/e/a/qd1;->b:Lc/d/b/a/e/a/nd1;

    iget-object p1, p1, Lc/d/b/a/e/a/cd1;->b:Lc/d/b/a/e/a/xh;

    invoke-direct {v2, v1, p1}, Lc/d/b/a/e/a/qd1;-><init>(Lc/d/b/a/e/a/nd1;Lc/d/b/a/e/a/xh;)V

    move-object v1, v2

    goto :goto_4

    :catchall_0
    move-exception p1

    .line 10
    monitor-exit v2

    throw p1

    .line 11
    :cond_8
    :goto_4
    iget-object p1, v0, Lc/d/b/a/e/a/xc1;->a:Lc/d/b/a/e/a/pd1;

    invoke-interface {p1, v1, v3}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget-object v1, v0, Lc/d/b/a/e/a/xc1;->a:Lc/d/b/a/e/a/pd1;

    check-cast v1, Lc/d/b/a/e/a/gd1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/gd1;->c()Lc/d/b/a/e/a/b40;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/xc1;->d:Lc/d/b/a/e/a/b40;

    :goto_5
    return-object p1
.end method
