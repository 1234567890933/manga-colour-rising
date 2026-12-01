.class public final synthetic Lc/d/b/a/e/a/by0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/cy0;

.field public final b:Lc/d/b/a/e/a/ct1;

.field public final c:Lc/d/b/a/e/a/ct1;

.field public final d:Lc/d/b/a/e/a/hg1;

.field public final e:Lc/d/b/a/e/a/wf1;

.field public final f:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lorg/json/JSONObject;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/by0;->a:Lc/d/b/a/e/a/cy0;

    iput-object p2, p0, Lc/d/b/a/e/a/by0;->b:Lc/d/b/a/e/a/ct1;

    iput-object p3, p0, Lc/d/b/a/e/a/by0;->c:Lc/d/b/a/e/a/ct1;

    iput-object p4, p0, Lc/d/b/a/e/a/by0;->d:Lc/d/b/a/e/a/hg1;

    iput-object p5, p0, Lc/d/b/a/e/a/by0;->e:Lc/d/b/a/e/a/wf1;

    iput-object p6, p0, Lc/d/b/a/e/a/by0;->f:Lorg/json/JSONObject;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, Lc/d/b/a/e/a/by0;->a:Lc/d/b/a/e/a/cy0;

    iget-object v1, p0, Lc/d/b/a/e/a/by0;->b:Lc/d/b/a/e/a/ct1;

    iget-object v2, p0, Lc/d/b/a/e/a/by0;->c:Lc/d/b/a/e/a/ct1;

    iget-object v3, p0, Lc/d/b/a/e/a/by0;->d:Lc/d/b/a/e/a/hg1;

    iget-object v4, p0, Lc/d/b/a/e/a/by0;->e:Lc/d/b/a/e/a/wf1;

    iget-object v5, p0, Lc/d/b/a/e/a/by0;->f:Lorg/json/JSONObject;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ke0;

    invoke-interface {v2}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ej0;

    iget-object v0, v0, Lc/d/b/a/e/a/cy0;->a:Lc/d/b/a/e/a/zc0;

    new-instance v6, Lc/d/b/a/e/a/m10;

    const/4 v7, 0x0

    invoke-direct {v6, v3, v4, v7}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v3, Lc/d/b/a/e/a/we0;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/we0;-><init>(Lc/d/b/a/e/a/ke0;)V

    new-instance v4, Lc/d/b/a/e/a/ld0;

    invoke-direct {v4, v5, v2}, Lc/d/b/a/e/a/ld0;-><init>(Lorg/json/JSONObject;Lc/d/b/a/e/a/ej0;)V

    invoke-virtual {v0, v6, v3, v4}, Lc/d/b/a/e/a/zc0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/we0;Lc/d/b/a/e/a/ld0;)Lc/d/b/a/e/a/le0;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lc/d/b/a/e/a/au;

    .line 2
    new-instance v4, Lc/d/b/a/e/a/qi0;

    iget-object v5, v3, Lc/d/b/a/e/a/au;->a1:Lc/d/b/a/e/a/du;

    .line 3
    iget-object v5, v5, Lc/d/b/a/e/a/du;->d:Lc/d/b/a/e/a/uc0;

    .line 4
    iget-object v5, v5, Lc/d/b/a/e/a/uc0;->a:Lc/d/b/a/e/a/ue0;

    const-string v6, "Cannot return null from a non-@Nullable @Provides method"

    .line 5
    invoke-static {v5, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v7, v3, Lc/d/b/a/e/a/au;->b:Lc/d/b/a/e/a/we0;

    .line 7
    iget-object v7, v7, Lc/d/b/a/e/a/we0;->a:Lc/d/b/a/e/a/ke0;

    .line 8
    invoke-static {v7, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    iget-object v8, v3, Lc/d/b/a/e/a/au;->c:Lc/d/b/a/e/a/ld0;

    .line 10
    iget-object v8, v8, Lc/d/b/a/e/a/ld0;->b:Lc/d/b/a/e/a/ej0;

    .line 11
    invoke-static {v8, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    iget-object v6, v3, Lc/d/b/a/e/a/au;->V0:Lc/d/b/a/e/a/w92;

    invoke-static {v6}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v6

    invoke-direct {v4, v5, v7, v8, v6}, Lc/d/b/a/e/a/qi0;-><init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/ke0;Lc/d/b/a/e/a/ej0;Lc/d/b/a/e/a/m92;)V

    .line 13
    iget-object v5, v4, Lc/d/b/a/e/a/qi0;->a:Lc/d/b/a/e/a/i6;

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    iget-object v5, v4, Lc/d/b/a/e/a/qi0;->b:Lc/d/b/a/e/a/ej0;

    const-string v6, "/nativeAdCustomClick"

    invoke-virtual {v5, v6, v4}, Lc/d/b/a/e/a/ej0;->b(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 14
    :goto_0
    iget-object v4, v3, Lc/d/b/a/e/a/au;->X0:Lc/d/b/a/e/a/w92;

    invoke-interface {v4}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/bj0;

    .line 15
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iget-object v5, v2, Lc/d/b/a/e/a/ej0;->a:Lc/d/b/a/e/a/zi0;

    .line 17
    iget-object v6, v4, Lc/d/b/a/e/a/bj0;->a:Lc/d/b/a/e/a/p40;

    iget-object v7, v4, Lc/d/b/a/e/a/bj0;->c:Lc/d/b/a/e/a/k60;

    iget-object v8, v4, Lc/d/b/a/e/a/bj0;->d:Lc/d/b/a/e/a/v60;

    iget-object v9, v4, Lc/d/b/a/e/a/bj0;->e:Lc/d/b/a/e/a/d80;

    iget-object v10, v4, Lc/d/b/a/e/a/bj0;->b:Lc/d/b/a/e/a/y50;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    new-instance v11, Lc/d/b/a/e/a/aj0;

    invoke-direct {v11, v10}, Lc/d/b/a/e/a/aj0;-><init>(Lc/d/b/a/e/a/y50;)V

    .line 19
    monitor-enter v5

    :try_start_0
    iput-object v6, v5, Lc/d/b/a/e/a/zi0;->b:Lc/d/b/a/e/a/tr2;

    iput-object v7, v5, Lc/d/b/a/e/a/zi0;->c:Lc/d/b/a/e/a/j7;

    iput-object v8, v5, Lc/d/b/a/e/a/zi0;->d:Lc/d/b/a/a/v/a/r;

    iput-object v9, v5, Lc/d/b/a/e/a/zi0;->e:Lc/d/b/a/e/a/l7;

    iput-object v11, v5, Lc/d/b/a/e/a/zi0;->f:Lc/d/b/a/a/v/a/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v5

    .line 20
    iget-object v5, v4, Lc/d/b/a/e/a/bj0;->f:Lc/d/b/a/e/a/wf1;

    iget-object v4, v4, Lc/d/b/a/e/a/bj0;->g:Lc/d/b/a/e/a/zf1;

    .line 21
    monitor-enter v2

    :try_start_1
    iget-object v6, v2, Lc/d/b/a/e/a/ej0;->l:Lc/d/b/a/e/a/ct1;

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    new-instance v7, Lc/d/b/a/e/a/xi0;

    invoke-direct {v7, v5, v4}, Lc/d/b/a/e/a/xi0;-><init>(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    iget-object v4, v2, Lc/d/b/a/e/a/ej0;->f:Ljava/util/concurrent/Executor;

    .line 22
    new-instance v5, Lc/d/b/a/e/a/vs1;

    invoke-direct {v5, v6, v7}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v6, v5, v4}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    :goto_1
    monitor-exit v2

    .line 24
    iget-object v2, v3, Lc/d/b/a/e/a/au;->Z0:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/zh0;

    .line 25
    invoke-virtual {v1}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object v1

    .line 26
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    iget-object v3, v2, Lc/d/b/a/e/a/zh0;->c:Lc/d/b/a/e/a/na0;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/na0;->M0(Landroid/view/View;)V

    iget-object v3, v2, Lc/d/b/a/e/a/zh0;->c:Lc/d/b/a/e/a/na0;

    new-instance v4, Lc/d/b/a/e/a/uh0;

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/uh0;-><init>(Lc/d/b/a/e/a/ir;)V

    iget-object v5, v2, Lc/d/b/a/e/a/zh0;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object v3, v2, Lc/d/b/a/e/a/zh0;->c:Lc/d/b/a/e/a/na0;

    new-instance v4, Lc/d/b/a/e/a/vh0;

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/vh0;-><init>(Lc/d/b/a/e/a/ir;)V

    iget-object v5, v2, Lc/d/b/a/e/a/zh0;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object v3, v2, Lc/d/b/a/e/a/zh0;->c:Lc/d/b/a/e/a/na0;

    iget-object v4, v2, Lc/d/b/a/e/a/zh0;->b:Lc/d/b/a/e/a/ux;

    iget-object v5, v2, Lc/d/b/a/e/a/zh0;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {v3, v4, v5}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object v3, v2, Lc/d/b/a/e/a/zh0;->b:Lc/d/b/a/e/a/ux;

    .line 27
    iput-object v1, v3, Lc/d/b/a/e/a/ux;->b:Lc/d/b/a/e/a/ir;

    .line 28
    new-instance v3, Lc/d/b/a/e/a/wh0;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/wh0;-><init>(Lc/d/b/a/e/a/zh0;)V

    const-string v4, "/trackActiveViewUnit"

    invoke-interface {v1, v4, v3}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    new-instance v3, Lc/d/b/a/e/a/yh0;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/yh0;-><init>(Lc/d/b/a/e/a/zh0;)V

    const-string v2, "/untrackActiveViewUnit"

    invoke-interface {v1, v2, v3}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 29
    :goto_2
    invoke-virtual {v0}, Lc/d/b/a/e/a/ne0;->h()Lc/d/b/a/e/a/fe0;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    .line 30
    monitor-exit v2

    throw v0

    :catchall_1
    move-exception v0

    .line 31
    monitor-exit v5

    throw v0
.end method
