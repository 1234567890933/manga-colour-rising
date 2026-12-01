.class public final Lc/d/b/a/e/a/sw0;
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
        "Lc/d/b/a/e/a/ue;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/vz;

.field public c:Landroid/view/View;

.field public d:Lc/d/b/a/e/a/gd;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/vz;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sw0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/sw0;->b:Lc/d/b/a/e/a/vz;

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
            "Lc/d/b/a/e/a/ue;",
            "Lc/d/b/a/e/a/ex0;",
            ">;)V"
        }
    .end annotation

    :try_start_0
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/ue;

    iget-object v1, p2, Lc/d/b/a/e/a/wf1;->T:Ljava/lang/String;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ue;->U(Ljava/lang/String;)V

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

    if-eqz v0, :cond_0

    iget-boolean v0, p2, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v0, :cond_0

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/ue;

    iget-object v2, p2, Lc/d/b/a/e/a/wf1;->O:Ljava/lang/String;

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object p2, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p2, p2, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v4, p2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p2, p0, Lc/d/b/a/e/a/sw0;->a:Landroid/content/Context;

    .line 3
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    new-instance v6, Lc/d/b/a/e/a/rw0;

    invoke-direct {v6, p0, p3}, Lc/d/b/a/e/a/rw0;-><init>(Lc/d/b/a/e/a/sw0;Lc/d/b/a/e/a/kv0;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p2

    check-cast v7, Lc/d/b/a/e/a/ed;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v8, p1, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    invoke-interface/range {v1 .. v8}, Lc/d/b/a/e/a/ue;->b1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V

    return-void

    :cond_0
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/ue;

    iget-object v2, p2, Lc/d/b/a/e/a/wf1;->O:Ljava/lang/String;

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object p2, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p2, p2, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v4, p2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p2, p0, Lc/d/b/a/e/a/sw0;->a:Landroid/content/Context;

    .line 5
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 6
    new-instance v6, Lc/d/b/a/e/a/rw0;

    invoke-direct {v6, p0, p3}, Lc/d/b/a/e/a/rw0;-><init>(Lc/d/b/a/e/a/sw0;Lc/d/b/a/e/a/kv0;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p2

    check-cast v7, Lc/d/b/a/e/a/ed;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v8, p1, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    invoke-interface/range {v1 .. v8}, Lc/d/b/a/e/a/ue;->E0(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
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

    if-eqz v0, :cond_1

    iget-boolean v0, p2, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v0, :cond_1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sw0;->d:Lc/d/b/a/e/a/gd;

    invoke-interface {v0}, Lc/d/b/a/e/a/gd;->c()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v2, p0, Lc/d/b/a/e/a/sw0;->d:Lc/d/b/a/e/a/gd;

    invoke-interface {v2}, Lc/d/b/a/e/a/gd;->d()Z

    move-result v2
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_2

    if-eqz v0, :cond_0

    if-eqz v2, :cond_2

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/qw0;

    invoke-direct {v3, p0, v0, p2}, Lc/d/b/a/e/a/qw0;-><init>(Lc/d/b/a/e/a/sw0;Landroid/view/View;Lc/d/b/a/e/a/wf1;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ur1;

    :try_start_1
    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0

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

    const-string p3, "BannerRtbAdapterWrapper interscrollerView should not be null"

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_2
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/sw0;->c:Landroid/view/View;

    :cond_2
    :goto_1
    iget-object v2, p0, Lc/d/b/a/e/a/sw0;->b:Lc/d/b/a/e/a/vz;

    new-instance v3, Lc/d/b/a/e/a/m10;

    iget-object v4, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v3, p1, p2, v4}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/fz;

    new-instance v4, Lc/d/b/a/e/a/pw0;

    invoke-direct {v4, p3}, Lc/d/b/a/e/a/pw0;-><init>(Lc/d/b/a/e/a/kv0;)V

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->t:Ljava/util/List;

    const/4 v5, 0x0

    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/xf1;

    invoke-direct {p1, v0, v1, v4, p2}, Lc/d/b/a/e/a/fz;-><init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V

    invoke-virtual {v2, v3, p1}, Lc/d/b/a/e/a/vz;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/fz;)Lc/d/b/a/e/a/zy;

    move-result-object p1

    move-object p2, p1

    check-cast p2, Lc/d/b/a/e/a/nu;

    .line 3
    iget-object p2, p2, Lc/d/b/a/e/a/nu;->V0:Lc/d/b/a/e/a/w92;

    invoke-interface {p2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/na0;

    .line 4
    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/na0;->M0(Landroid/view/View;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->g()Lc/d/b/a/e/a/e01;

    move-result-object p3

    .line 5
    monitor-enter p2

    :try_start_2
    iput-object p3, p2, Lc/d/b/a/e/a/ex0;->b:Lc/d/b/a/e/a/ed;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p2

    .line 6
    invoke-virtual {p1}, Lc/d/b/a/e/a/zy;->h()Lc/d/b/a/e/a/yy;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p2

    throw p1
.end method
