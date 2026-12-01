.class public final Lc/d/b/a/e/a/nw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pv0<",
        "Lc/d/b/a/e/a/yy;",
        "Lc/d/b/a/e/a/zg1;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/vz;

.field public final c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/vz;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/nw0;->b:Lc/d/b/a/e/a/vz;

    iput-object p3, p0, Lc/d/b/a/e/a/nw0;->c:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/e/a/kv0<",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    iget-boolean v1, v0, Lc/d/b/a/e/a/hs2;->o:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/hs2;

    iget-object v3, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iget v4, v0, Lc/d/b/a/e/a/hs2;->f:I

    iget v0, v0, Lc/d/b/a/e/a/hs2;->c:I

    .line 1
    new-instance v5, Lc/d/b/a/a/f;

    invoke-direct {v5, v4, v0}, Lc/d/b/a/a/f;-><init>(II)V

    .line 2
    iput-boolean v2, v5, Lc/d/b/a/a/f;->d:Z

    .line 3
    iput v0, v5, Lc/d/b/a/a/f;->e:I

    .line 4
    invoke-direct {v1, v3, v5}, Lc/d/b/a/e/a/hs2;-><init>(Landroid/content/Context;Lc/d/b/a/a/f;)V

    :goto_0
    move-object v4, v1

    goto :goto_1

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/w2;->u4:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, p2, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v1, :cond_1

    new-instance v1, Lc/d/b/a/e/a/hs2;

    iget-object v3, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iget v4, v0, Lc/d/b/a/e/a/hs2;->f:I

    iget v0, v0, Lc/d/b/a/e/a/hs2;->c:I

    .line 7
    new-instance v5, Lc/d/b/a/a/f;

    invoke-direct {v5, v4, v0}, Lc/d/b/a/a/f;-><init>(II)V

    .line 8
    iput-boolean v2, v5, Lc/d/b/a/a/f;->f:Z

    .line 9
    iput v0, v5, Lc/d/b/a/a/f;->g:I

    .line 10
    invoke-direct {v1, v3, v5}, Lc/d/b/a/e/a/hs2;-><init>(Landroid/content/Context;Lc/d/b/a/a/f;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iget-object v1, p2, Lc/d/b/a/e/a/wf1;->t:Ljava/util/List;

    invoke-static {v0, v1}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v1

    goto :goto_0

    :goto_1
    sget-object v0, Lc/d/b/a/e/a/w2;->u4:Lc/d/b/a/e/a/o2;

    .line 11
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 12
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p2, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v0, :cond_2

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v5, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    invoke-static {p1}, Lc/d/b/a/a/v/b/h0;->k(Lc/d/b/a/e/a/bg1;)Ljava/lang/String;

    move-result-object v7

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v8, p1

    check-cast v8, Lc/d/b/a/e/a/ed;

    .line 13
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 14
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 15
    invoke-interface/range {v2 .. v8}, Lc/d/b/a/e/a/ad;->u2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 16
    :cond_2
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/nw0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v5, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    invoke-static {p1}, Lc/d/b/a/a/v/b/h0;->k(Lc/d/b/a/e/a/bg1;)Ljava/lang/String;

    move-result-object v7

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v8, p1

    check-cast v8, Lc/d/b/a/e/a/ed;

    .line 17
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_1
    iget-object v2, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 18
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 19
    invoke-interface/range {v2 .. v8}, Lc/d/b/a/e/a/ad;->I0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lc/d/b/a/e/a/w2;->u4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-boolean v0, p2, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v0, :cond_2

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->F()Lc/d/b/a/e/a/gd;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    .line 4
    :try_start_1
    invoke-interface {v0}, Lc/d/b/a/e/a/gd;->c()Lc/d/b/a/c/a;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-interface {v0}, Lc/d/b/a/e/a/gd;->d()Z

    move-result v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    if-eqz v2, :cond_0

    if-eqz v0, :cond_3

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v3, Lc/d/b/a/e/a/mw0;

    invoke-direct {v3, p0, v2, p2}, Lc/d/b/a/e/a/mw0;-><init>(Lc/d/b/a/e/a/nw0;Landroid/view/View;Lc/d/b/a/e/a/wf1;)V

    sget-object v2, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v3, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ur1;

    :try_start_2
    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/view/View;
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/qg1;

    new-instance p2, Ljava/lang/Exception;

    const-string p3, "BannerAdapterWrapper interscrollerView should not be null"

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_2
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_1
    const-string p1, "getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    new-instance p2, Lc/d/b/a/e/a/qg1;

    new-instance p3, Ljava/lang/Exception;

    invoke-direct {p3, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-direct {p2, p3}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catchall_0
    move-exception p1

    .line 5
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 6
    :cond_2
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_3
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->d()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/view/View;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 8
    :cond_3
    :goto_1
    iget-object v0, p0, Lc/d/b/a/e/a/nw0;->b:Lc/d/b/a/e/a/vz;

    new-instance v3, Lc/d/b/a/e/a/m10;

    iget-object v4, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v3, p1, p2, v4}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/fz;

    iget-object v4, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v4, Lc/d/b/a/e/a/zg1;

    .line 9
    new-instance v5, Lc/d/b/a/e/a/lw0;

    invoke-direct {v5, v4}, Lc/d/b/a/e/a/lw0;-><init>(Lc/d/b/a/e/a/zg1;)V

    .line 10
    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->t:Ljava/util/List;

    const/4 v4, 0x0

    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/xf1;

    invoke-direct {p1, v2, v1, v5, p2}, Lc/d/b/a/e/a/fz;-><init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V

    invoke-virtual {v0, v3, p1}, Lc/d/b/a/e/a/vz;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/fz;)Lc/d/b/a/e/a/zy;

    move-result-object p1

    move-object p2, p1

    check-cast p2, Lc/d/b/a/e/a/nu;

    .line 11
    iget-object p2, p2, Lc/d/b/a/e/a/nu;->V0:Lc/d/b/a/e/a/w92;

    invoke-interface {p2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/na0;

    .line 12
    invoke-virtual {p2, v2}, Lc/d/b/a/e/a/na0;->M0(Landroid/view/View;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->a()Lc/d/b/a/e/a/p50;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/uw;

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/zg1;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/uw;-><init>(Lc/d/b/a/e/a/zg1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/nw0;->c:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, v0, v1}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->f()Lc/d/b/a/e/a/k01;

    move-result-object p3

    .line 13
    monitor-enter p2

    :try_start_4
    iput-object p3, p2, Lc/d/b/a/e/a/ex0;->b:Lc/d/b/a/e/a/ed;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p2

    .line 14
    invoke-virtual {p1}, Lc/d/b/a/e/a/zy;->h()Lc/d/b/a/e/a/yy;

    move-result-object p1

    return-object p1

    :catchall_1
    move-exception p1

    .line 15
    monitor-exit p2

    throw p1

    :catchall_2
    move-exception p1

    .line 16
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method
