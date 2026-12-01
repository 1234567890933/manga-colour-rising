.class public final Lc/d/b/a/e/a/px0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pv0<",
        "Lc/d/b/a/e/a/hb0;",
        "Lc/d/b/a/e/a/zg1;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/dc0;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/dc0;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/px0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/px0;->c:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/px0;->b:Lc/d/b/a/e/a/dc0;

    iput-object p4, p0, Lc/d/b/a/e/a/px0;->d:Ljava/util/concurrent/Executor;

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
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/px0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v4, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    invoke-static {p1}, Lc/d/b/a/a/v/b/h0;->k(Lc/d/b/a/e/a/bg1;)Ljava/lang/String;

    move-result-object v6

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v7, p1

    check-cast v7, Lc/d/b/a/e/a/ed;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 2
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface/range {v2 .. v7}, Lc/d/b/a/e/a/ad;->m1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/px0;->b:Lc/d/b/a/e/a/dc0;

    new-instance v1, Lc/d/b/a/e/a/m10;

    iget-object v2, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v1, p1, p2, v2}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/lb0;

    new-instance p2, Lc/d/b/a/e/a/ox0;

    invoke-direct {p2, p0, p3}, Lc/d/b/a/e/a/ox0;-><init>(Lc/d/b/a/e/a/px0;Lc/d/b/a/e/a/kv0;)V

    const/4 v2, 0x0

    invoke-direct {p1, p2, v2}, Lc/d/b/a/e/a/lb0;-><init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/dc0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/lb0;)Lc/d/b/a/e/a/ib0;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->a()Lc/d/b/a/e/a/p50;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/uw;

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/zg1;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/uw;-><init>(Lc/d/b/a/e/a/zg1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/px0;->d:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, v0, v1}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->f()Lc/d/b/a/e/a/k01;

    move-result-object p3

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/ex0;->E3(Lc/d/b/a/e/a/ed;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/ib0;->h()Lc/d/b/a/e/a/hb0;

    move-result-object p1

    return-object p1
.end method
