.class public final Lc/d/b/a/e/a/hy0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pv0<",
        "Lc/d/b/a/e/a/fe0;",
        "Lc/d/b/a/e/a/ue;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/zc0;

.field public c:Lc/d/b/a/e/a/md;

.field public final d:Lc/d/b/a/e/a/tm;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/zc0;Lc/d/b/a/e/a/tm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hy0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/hy0;->b:Lc/d/b/a/e/a/zc0;

    iput-object p3, p0, Lc/d/b/a/e/a/hy0;->d:Lc/d/b/a/e/a/tm;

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

    iget-object v0, p0, Lc/d/b/a/e/a/hy0;->d:Lc/d/b/a/e/a/tm;

    iget v0, v0, Lc/d/b/a/e/a/tm;->d:I

    sget-object v1, Lc/d/b/a/e/a/w2;->X0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/ue;

    iget-object v2, p2, Lc/d/b/a/e/a/wf1;->O:Ljava/lang/String;

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v4, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p0, Lc/d/b/a/e/a/hy0;->a:Landroid/content/Context;

    .line 3
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    new-instance v6, Lc/d/b/a/e/a/gy0;

    invoke-direct {v6, p0, p3}, Lc/d/b/a/e/a/gy0;-><init>(Lc/d/b/a/e/a/hy0;Lc/d/b/a/e/a/kv0;)V

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p1

    check-cast v7, Lc/d/b/a/e/a/ed;

    invoke-interface/range {v1 .. v7}, Lc/d/b/a/e/a/ue;->z1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;)V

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

    iget-object p2, p0, Lc/d/b/a/e/a/hy0;->a:Landroid/content/Context;

    .line 5
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 6
    new-instance v6, Lc/d/b/a/e/a/gy0;

    invoke-direct {v6, p0, p3}, Lc/d/b/a/e/a/gy0;-><init>(Lc/d/b/a/e/a/hy0;Lc/d/b/a/e/a/kv0;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p2

    check-cast v7, Lc/d/b/a/e/a/ed;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v8, p1, Lc/d/b/a/e/a/mg1;->i:Lc/d/b/a/e/a/b5;

    invoke-interface/range {v1 .. v8}, Lc/d/b/a/e/a/ue;->E1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;)V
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
    .locals 4

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/hy0;->c:Lc/d/b/a/e/a/md;

    invoke-static {v0}, Lc/d/b/a/e/a/ke0;->l(Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/ke0;

    move-result-object v0

    iget-object v1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v1, v1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v1, v1, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->r()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/hy0;->b:Lc/d/b/a/e/a/zc0;

    new-instance v2, Lc/d/b/a/e/a/m10;

    iget-object v3, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v2, p1, p2, v3}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/we0;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/we0;-><init>(Lc/d/b/a/e/a/ke0;)V

    new-instance p2, Lc/d/b/a/e/a/jg0;

    iget-object v0, p0, Lc/d/b/a/e/a/hy0;->c:Lc/d/b/a/e/a/md;

    const/4 v3, 0x0

    invoke-direct {p2, v3, v3, v0}, Lc/d/b/a/e/a/jg0;-><init>(Lc/d/b/a/e/a/jd;Lc/d/b/a/e/a/id;Lc/d/b/a/e/a/md;)V

    invoke-virtual {v1, v2, p1, p2}, Lc/d/b/a/e/a/zc0;->d(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/we0;Lc/d/b/a/e/a/jg0;)Lc/d/b/a/e/a/me0;

    move-result-object p1

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->g()Lc/d/b/a/e/a/e01;

    move-result-object p3

    .line 1
    monitor-enter p2

    :try_start_0
    iput-object p3, p2, Lc/d/b/a/e/a/ex0;->b:Lc/d/b/a/e/a/ed;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/ne0;->h()Lc/d/b/a/e/a/fe0;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit p2

    throw p1

    .line 4
    :cond_0
    new-instance p1, Lc/d/b/a/e/a/yy0;

    const/4 p2, 0x1

    const-string p3, "No corresponding native ad listener"

    invoke-direct {p1, p2, p3}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Lc/d/b/a/e/a/yy0;

    const/4 p2, 0x2

    const-string p3, "Unified must be used for RTB."

    invoke-direct {p1, p2, p3}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    throw p1
.end method
