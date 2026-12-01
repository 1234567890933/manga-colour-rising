.class public final Lc/d/b/a/e/a/xs0;
.super Lc/d/b/a/e/a/rh;
.source ""


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/util/concurrent/Executor;

.field public final d:Lc/d/b/a/e/a/ii;

.field public final e:Lc/d/b/a/e/a/hw;

.field public final f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/us0;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lc/d/b/a/e/a/ji;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ji;Lc/d/b/a/e/a/hw;Lc/d/b/a/e/a/ii;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/ji;",
            "Lc/d/b/a/e/a/hw;",
            "Lc/d/b/a/e/a/ii;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/us0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/rh;-><init>()V

    invoke-static {p1}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    iput-object p1, p0, Lc/d/b/a/e/a/xs0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/xs0;->c:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/xs0;->g:Lc/d/b/a/e/a/ji;

    iput-object p5, p0, Lc/d/b/a/e/a/xs0;->d:Lc/d/b/a/e/a/ii;

    iput-object p4, p0, Lc/d/b/a/e/a/xs0;->e:Lc/d/b/a/e/a/hw;

    iput-object p6, p0, Lc/d/b/a/e/a/xs0;->f:Ljava/util/HashMap;

    return-void
.end method

.method public static H3(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/eu;)Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/eu;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/ls0;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/ls0;-><init>(Lc/d/b/a/e/a/eu;)V

    sget-object p2, Lc/d/b/a/e/a/ms0;->a:Lc/d/b/a/e/a/gj1;

    sget-object v1, Lc/d/b/a/e/a/vj1;->g:Lc/d/b/a/e/a/vj1;

    iget-object p0, p0, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    invoke-static {p0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p0

    invoke-virtual {p1, v1, p0}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p0

    .line 1
    iget-object p1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 3
    invoke-virtual {p0, v0, p1}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p0

    .line 4
    new-instance p1, Lc/d/b/a/e/a/nj1;

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/nj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    .line 5
    iget-object p2, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 6
    iget-object p2, p2, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 7
    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p0

    return-object p0
.end method

.method public static I3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/zb;)Lc/d/b/a/e/a/ct1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Lorg/json/JSONObject;",
            ">;",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/zb;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ai;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    sget-object v1, Lc/d/b/a/e/a/ns0;->a:Lc/d/b/a/e/a/sb;

    .line 1
    new-instance v2, Lc/d/b/a/e/a/ec;

    iget-object p2, p2, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v3, "AFMA_getAdDictionary"

    invoke-direct {v2, p2, v3, v0, v1}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 2
    sget-object p2, Lc/d/b/a/e/a/vj1;->i:Lc/d/b/a/e/a/vj1;

    invoke-virtual {p1, p2, p0}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p0

    .line 3
    iget-object p1, p0, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 4
    iget-object p1, p1, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 5
    invoke-virtual {p0, v2, p1}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p0

    .line 6
    invoke-virtual {p0}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A2(Ljava/lang/String;Lc/d/b/a/e/a/wh;)V
    .locals 0

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/xs0;->F3(Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/xs0;->J3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wh;)V

    return-void
.end method

.method public final D3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            "I)",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/e/a/vj1;->k:Lc/d/b/a/e/a/vj1;

    sget-object v1, Lc/d/b/a/e/a/vj1;->j:Lc/d/b/a/e/a/vj1;

    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/xs0;->b:Landroid/content/Context;

    invoke-static {}, Lc/d/b/a/e/a/tm;->t()Lc/d/b/a/e/a/tm;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lc/d/b/a/e/a/rb;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/xs0;->e:Lc/d/b/a/e/a/hw;

    check-cast v3, Lc/d/b/a/e/a/ct;

    .line 3
    new-instance v4, Lc/d/b/a/e/a/na1;

    invoke-direct {v4, p1, p2}, Lc/d/b/a/e/a/na1;-><init>(Lc/d/b/a/e/a/xh;I)V

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/ct;->a(Lc/d/b/a/e/a/na1;)Lc/d/b/a/e/a/eu;

    move-result-object p2

    .line 4
    sget-object v3, Lc/d/b/a/e/a/ws0;->d:Lc/d/b/a/e/a/tb;

    sget-object v4, Lc/d/b/a/e/a/wb;->c:Lc/d/b/a/e/a/sb;

    .line 5
    new-instance v5, Lc/d/b/a/e/a/ec;

    iget-object v6, v2, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v7, "google.afma.response.normalize"

    invoke-direct {v5, v6, v7, v3, v4}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 6
    new-instance v3, Lc/d/b/a/e/a/bt0;

    iget-object v4, p0, Lc/d/b/a/e/a/xs0;->b:Landroid/content/Context;

    iget-object v6, p1, Lc/d/b/a/e/a/xh;->c:Lc/d/b/a/e/a/tm;

    iget-object v6, v6, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    iget-object v7, p0, Lc/d/b/a/e/a/xs0;->g:Lc/d/b/a/e/a/ji;

    iget-object v8, p1, Lc/d/b/a/e/a/xh;->h:Ljava/lang/String;

    invoke-direct {v3, v4, v6, v7, v8}, Lc/d/b/a/e/a/bt0;-><init>(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/ji;Ljava/lang/String;)V

    invoke-virtual {p2}, Lc/d/b/a/e/a/eu;->a()Lc/d/b/a/e/a/bk1;

    move-result-object v4

    sget-object v6, Lc/d/b/a/e/a/l4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v6}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_0

    iget-object v6, p1, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1

    const-string v6, "Request contained a PoolKey but split request is disabled."

    goto :goto_0

    :cond_0
    iget-object v6, p1, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1

    iget-object v6, p0, Lc/d/b/a/e/a/xs0;->f:Ljava/util/HashMap;

    iget-object v7, p1, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/us0;

    if-nez v6, :cond_2

    const-string v6, "Request contained a PoolKey but no matching parameters were found."

    :goto_0
    invoke-static {v6}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_1
    const/4 v6, 0x0

    :cond_2
    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x2

    if-nez v6, :cond_3

    invoke-static {p1, v4, p2}, Lc/d/b/a/e/a/xs0;->H3(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/eu;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-static {p1, v4, v2}, Lc/d/b/a/e/a/xs0;->I3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/zb;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    new-array v2, v9, [Lc/d/b/a/e/a/ct1;

    aput-object p2, v2, v8

    aput-object p1, v2, v7

    invoke-virtual {v4, v1, v2}, Lc/d/b/a/e/a/tj1;->b(Ljava/lang/Object;[Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/lj1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/is0;

    invoke-direct {v2, p1, p2}, Lc/d/b/a/e/a/is0;-><init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/lj1;->a(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/sj1;

    move-result-object v1

    .line 7
    new-instance v2, Lc/d/b/a/e/a/nj1;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/nj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    .line 8
    iget-object v3, v1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 9
    iget-object v3, v3, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 10
    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v1

    const/4 v2, 0x3

    new-array v2, v2, [Lc/d/b/a/e/a/ct1;

    aput-object p1, v2, v8

    aput-object p2, v2, v7

    aput-object v1, v2, v9

    invoke-virtual {v4, v0, v2}, Lc/d/b/a/e/a/tj1;->b(Ljava/lang/Object;[Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/lj1;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/js0;

    invoke-direct {v2, v1, p1, p2}, Lc/d/b/a/e/a/js0;-><init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/lj1;->a(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 12
    :goto_1
    iget-object p2, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 13
    iget-object p2, p2, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 14
    invoke-virtual {p1, v5, p2}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p1, Lc/d/b/a/e/a/zs0;

    iget-object p2, v6, Lc/d/b/a/e/a/us0;->b:Lorg/json/JSONObject;

    iget-object v2, v6, Lc/d/b/a/e/a/us0;->a:Lc/d/b/a/e/a/ai;

    invoke-direct {p1, p2, v2}, Lc/d/b/a/e/a/zs0;-><init>(Lorg/json/JSONObject;Lc/d/b/a/e/a/ai;)V

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {v4, v1, p1}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 16
    new-instance p2, Lc/d/b/a/e/a/nj1;

    invoke-direct {p2, v3}, Lc/d/b/a/e/a/nj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    .line 17
    iget-object v1, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 18
    iget-object v1, v1, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 19
    invoke-virtual {p1, p2, v1}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    invoke-static {v6}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    new-array v1, v9, [Lc/d/b/a/e/a/ct1;

    aput-object p1, v1, v8

    aput-object p2, v1, v7

    invoke-virtual {v4, v0, v1}, Lc/d/b/a/e/a/tj1;->b(Ljava/lang/Object;[Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/lj1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/ks0;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/ks0;-><init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/lj1;->a(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    goto :goto_1
.end method

.method public final E3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            "I)",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/l4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Split request is disabled."

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1
    new-instance p2, Lc/d/b/a/e/a/xs1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p2

    .line 2
    :cond_0
    iget-object v0, p1, Lc/d/b/a/e/a/xh;->j:Lc/d/b/a/e/a/xh1;

    if-nez v0, :cond_1

    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Pool configuration missing from request."

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance p2, Lc/d/b/a/e/a/xs1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p2

    .line 4
    :cond_1
    iget v1, v0, Lc/d/b/a/e/a/xh1;->f:I

    if-eqz v1, :cond_3

    iget v0, v0, Lc/d/b/a/e/a/xh1;->g:I

    if-nez v0, :cond_2

    goto :goto_0

    .line 5
    :cond_2
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 6
    iget-object v1, p0, Lc/d/b/a/e/a/xs0;->b:Landroid/content/Context;

    invoke-static {}, Lc/d/b/a/e/a/tm;->t()Lc/d/b/a/e/a/tm;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/rb;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/xs0;->e:Lc/d/b/a/e/a/hw;

    check-cast v1, Lc/d/b/a/e/a/ct;

    .line 7
    new-instance v2, Lc/d/b/a/e/a/na1;

    invoke-direct {v2, p1, p2}, Lc/d/b/a/e/a/na1;-><init>(Lc/d/b/a/e/a/xh;I)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/ct;->a(Lc/d/b/a/e/a/na1;)Lc/d/b/a/e/a/eu;

    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lc/d/b/a/e/a/eu;->a()Lc/d/b/a/e/a/bk1;

    move-result-object v1

    invoke-static {p1, v1, p2}, Lc/d/b/a/e/a/xs0;->H3(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/eu;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-static {p1, v1, v0}, Lc/d/b/a/e/a/xs0;->I3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/zb;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    sget-object v0, Lc/d/b/a/e/a/vj1;->y:Lc/d/b/a/e/a/vj1;

    const/4 v2, 0x2

    new-array v2, v2, [Lc/d/b/a/e/a/ct1;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 v3, 0x1

    aput-object p2, v2, v3

    invoke-virtual {v1, v0, v2}, Lc/d/b/a/e/a/tj1;->b(Ljava/lang/Object;[Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/lj1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/ps0;

    invoke-direct {v1, p0, p2, p1}, Lc/d/b/a/e/a/ps0;-><init>(Lc/d/b/a/e/a/xs0;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/lj1;->a(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1

    :cond_3
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Caching is disabled."

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 9
    new-instance p2, Lc/d/b/a/e/a/xs1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p2
.end method

.method public final F3(Ljava/lang/String;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/l4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Split request is disabled."

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1
    new-instance v0, Lc/d/b/a/e/a/xs1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Lc/d/b/a/e/a/ss0;

    invoke-direct {v0}, Lc/d/b/a/e/a/ss0;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/xs0;->f:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/us0;

    if-nez v1, :cond_2

    new-instance v0, Ljava/lang/Exception;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "URL to be removed not found for cache key: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance p1, Lc/d/b/a/e/a/xs1;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p1

    .line 4
    :cond_2
    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method

.method public final G3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/xh;",
            "I)",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/xs0;->b:Landroid/content/Context;

    invoke-static {}, Lc/d/b/a/e/a/tm;->t()Lc/d/b/a/e/a/tm;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/rb;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/q4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Signal collection disabled."

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance p2, Lc/d/b/a/e/a/xs1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    return-object p2

    .line 4
    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/xs0;->e:Lc/d/b/a/e/a/hw;

    check-cast v1, Lc/d/b/a/e/a/ct;

    .line 5
    new-instance v2, Lc/d/b/a/e/a/na1;

    invoke-direct {v2, p1, p2}, Lc/d/b/a/e/a/na1;-><init>(Lc/d/b/a/e/a/xh;I)V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/ct;->a(Lc/d/b/a/e/a/na1;)Lc/d/b/a/e/a/eu;

    move-result-object p2

    .line 6
    iget-object v1, p2, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 7
    iget-object v1, v1, Lc/d/b/a/e/a/hv;->v0:Lc/d/b/a/e/a/w92;

    .line 8
    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p2}, Lc/d/b/a/e/a/eu;->c()Lc/d/b/a/e/a/i91;

    move-result-object v2

    invoke-virtual {p2}, Lc/d/b/a/e/a/eu;->b()Lc/d/b/a/e/a/ha1;

    move-result-object v3

    iget-object v4, p2, Lc/d/b/a/e/a/eu;->c:Lc/d/b/a/e/a/w92;

    invoke-static {v4}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v4

    iget-object v5, p2, Lc/d/b/a/e/a/eu;->e:Lc/d/b/a/e/a/w92;

    invoke-static {v5}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v5

    iget-object v6, p2, Lc/d/b/a/e/a/eu;->f:Lc/d/b/a/e/a/w92;

    invoke-static {v6}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v6

    iget-object v7, p2, Lc/d/b/a/e/a/eu;->g:Lc/d/b/a/e/a/w92;

    invoke-static {v7}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v7

    iget-object v8, p2, Lc/d/b/a/e/a/eu;->h:Lc/d/b/a/e/a/w92;

    invoke-static {v8}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    iget-object v8, p2, Lc/d/b/a/e/a/eu;->i:Lc/d/b/a/e/a/w92;

    invoke-static {v8}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v8

    iget-object v9, p2, Lc/d/b/a/e/a/eu;->j:Lc/d/b/a/e/a/w92;

    invoke-static {v9}, Lc/d/b/a/e/a/p92;->c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;

    move-result-object v9

    sget-object v10, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v11, "Cannot return null from a non-@Nullable @Provides method"

    .line 9
    invoke-static {v10, v11}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    iget-object v11, p2, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 11
    iget-object v11, v11, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 12
    invoke-interface {v11}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    check-cast v1, Lc/d/b/a/e/a/z91;

    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    sget-object v1, Lc/d/b/a/e/a/w2;->n3:Lc/d/b/a/e/a/o2;

    .line 14
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 15
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v4}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/w2;->o3:Lc/d/b/a/e/a/o2;

    .line 16
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 17
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v5}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_2
    sget-object v1, Lc/d/b/a/e/a/w2;->p3:Lc/d/b/a/e/a/o2;

    .line 18
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 19
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v6}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_3
    sget-object v1, Lc/d/b/a/e/a/w2;->q3:Lc/d/b/a/e/a/o2;

    .line 20
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 21
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v7}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_4
    sget-object v1, Lc/d/b/a/e/a/w2;->s3:Lc/d/b/a/e/a/o2;

    .line 22
    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 23
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v8}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_5
    sget-object v1, Lc/d/b/a/e/a/w2;->t3:Lc/d/b/a/e/a/o2;

    .line 24
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 25
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v9}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    invoke-virtual {v11, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_6
    new-instance v1, Lc/d/b/a/e/a/r81;

    invoke-direct {v1, v10, v11}, Lc/d/b/a/e/a/r81;-><init>(Ljava/util/concurrent/Executor;Ljava/util/Set;)V

    .line 26
    sget-object v2, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    sget-object v3, Lc/d/b/a/e/a/wb;->c:Lc/d/b/a/e/a/sb;

    .line 27
    new-instance v4, Lc/d/b/a/e/a/ec;

    iget-object v0, v0, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v5, "google.afma.request.getSignals"

    invoke-direct {v4, v0, v5, v2, v3}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 28
    invoke-virtual {p2}, Lc/d/b/a/e/a/eu;->a()Lc/d/b/a/e/a/bk1;

    move-result-object p2

    sget-object v0, Lc/d/b/a/e/a/vj1;->l:Lc/d/b/a/e/a/vj1;

    iget-object p1, p1, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    new-instance p2, Lc/d/b/a/e/a/qs0;

    invoke-direct {p2, v1}, Lc/d/b/a/e/a/qs0;-><init>(Lc/d/b/a/e/a/r81;)V

    .line 29
    iget-object v0, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 30
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 31
    invoke-virtual {p1, p2, v0}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 32
    sget-object p2, Lc/d/b/a/e/a/vj1;->m:Lc/d/b/a/e/a/vj1;

    .line 33
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object v0

    iget-object p1, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    invoke-virtual {p1, p2, v0}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 34
    iget-object p2, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 35
    iget-object p2, p2, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 36
    invoke-virtual {p1, v4, p2}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1
.end method

.method public final J3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wh;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/io/InputStream;",
            ">;",
            "Lc/d/b/a/e/a/wh;",
            ")V"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/rs0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/rs0;-><init>(Lc/d/b/a/e/a/xs0;)V

    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, v0, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    new-instance v0, Lc/d/b/a/e/a/ts0;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/ts0;-><init>(Lc/d/b/a/e/a/wh;)V

    sget-object p2, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/vs1;

    invoke-direct {v1, p1, v0}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    check-cast p1, Lc/d/b/a/e/a/ur1;

    invoke-virtual {p1, v1, p2}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final W0(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/wh;)V
    .locals 1

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/xs0;->D3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/xs0;->J3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wh;)V

    new-instance p2, Lc/d/b/a/e/a/os0;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/os0;-><init>(Lc/d/b/a/e/a/xs0;)V

    iget-object v0, p0, Lc/d/b/a/e/a/xs0;->c:Ljava/util/concurrent/Executor;

    check-cast p1, Lc/d/b/a/e/a/ij1;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/ij1;->d:Lc/d/b/a/e/a/ct1;

    invoke-interface {p1, p2, v0}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final k1(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/wh;)V
    .locals 1

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/xs0;->E3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/xs0;->J3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wh;)V

    return-void
.end method

.method public final x0(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/wh;)V
    .locals 1

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/xs0;->G3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/xs0;->J3(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wh;)V

    return-void
.end method
