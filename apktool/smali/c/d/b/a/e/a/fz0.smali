.class public final Lc/d/b/a/e/a/fz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pv0<",
        "Lc/d/b/a/e/a/mj0;",
        "Lc/d/b/a/e/a/ue;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/pj0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/pj0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/fz0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/fz0;->b:Lc/d/b/a/e/a/pj0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 8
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

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    iget v0, v0, Lc/d/b/a/e/a/dg1;->a:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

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

    iget-object p1, p0, Lc/d/b/a/e/a/fz0;->a:Landroid/content/Context;

    .line 1
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    new-instance v6, Lc/d/b/a/e/a/ez0;

    invoke-direct {v6, p3}, Lc/d/b/a/e/a/ez0;-><init>(Lc/d/b/a/e/a/kv0;)V

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p1

    check-cast v7, Lc/d/b/a/e/a/ed;

    invoke-interface/range {v1 .. v7}, Lc/d/b/a/e/a/ue;->p3(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V

    return-void

    :cond_0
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

    iget-object p1, p0, Lc/d/b/a/e/a/fz0;->a:Landroid/content/Context;

    .line 3
    new-instance v5, Lc/d/b/a/c/b;

    invoke-direct {v5, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    new-instance v6, Lc/d/b/a/e/a/ez0;

    invoke-direct {v6, p3}, Lc/d/b/a/e/a/ez0;-><init>(Lc/d/b/a/e/a/kv0;)V

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p1

    check-cast v7, Lc/d/b/a/e/a/ed;

    invoke-interface/range {v1 .. v7}, Lc/d/b/a/e/a/ue;->m2(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string p2, "Remote exception loading a rewarded RTB ad"

    invoke-static {p2, p1}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 4

    new-instance v0, Lc/d/b/a/e/a/nx0;

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/ue;

    const/4 v2, 0x1

    invoke-direct {v0, p2, v1, v2}, Lc/d/b/a/e/a/nx0;-><init>(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ue;Z)V

    iget-object v1, p0, Lc/d/b/a/e/a/fz0;->b:Lc/d/b/a/e/a/pj0;

    new-instance v2, Lc/d/b/a/e/a/m10;

    iget-object v3, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v2, p1, p2, v3}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/oj0;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/oj0;-><init>(Lc/d/b/a/e/a/lc0;)V

    invoke-virtual {v1, v2, p1}, Lc/d/b/a/e/a/pj0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/oj0;)Lc/d/b/a/e/a/nj0;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object p2

    .line 1
    iput-object p2, v0, Lc/d/b/a/e/a/nx0;->d:Lc/d/b/a/e/a/i50;

    .line 2
    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->n()Lc/d/b/a/e/a/d01;

    move-result-object p3

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/ex0;->E3(Lc/d/b/a/e/a/ed;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->h()Lc/d/b/a/e/a/mj0;

    move-result-object p1

    return-object p1
.end method
