.class public final Lc/d/b/a/e/a/zz0;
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
        "Lc/d/b/a/e/a/zg1;",
        "Lc/d/b/a/e/a/fx0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/pj0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/pj0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zz0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/zz0;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/zz0;->c:Lc/d/b/a/e/a/pj0;

    return-void
.end method

.method public static final c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/e/a/kv0<",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/fx0;",
            ">;)V"
        }
    .end annotation

    :try_start_0
    iget-object v0, p2, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object p0, p0, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p0, p0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object p0, p0, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p1, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0, p0, p1}, Lc/d/b/a/e/a/ad;->y3(Lc/d/b/a/e/a/ds2;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    :try_start_2
    new-instance p1, Lc/d/b/a/e/a/qg1;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p0

    .line 2
    iget-object p1, p2, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Fail to load ad from adapter "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1, p0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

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
            "Lc/d/b/a/e/a/fx0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/zg1;->a()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/xz0;

    invoke-direct {v0, p0, p1, p2, p3}, Lc/d/b/a/e/a/xz0;-><init>(Lc/d/b/a/e/a/zz0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast v1, Lc/d/b/a/e/a/fx0;

    .line 1
    monitor-enter v1

    :try_start_0
    iput-object v0, v1, Lc/d/b/a/e/a/fx0;->d:Lc/d/b/a/e/a/xz0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v1

    .line 2
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/zz0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v4, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p1, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v6, p1

    check-cast v6, Lc/d/b/a/e/a/vi;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v7

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_1
    iget-object v2, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 4
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const/4 v5, 0x0

    .line 5
    invoke-interface/range {v2 .. v7}, Lc/d/b/a/e/a/ad;->K1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/vi;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catchall_1
    move-exception p1

    .line 6
    monitor-exit v1

    throw p1

    .line 7
    :cond_0
    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/zz0;->c(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V

    return-void
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/zz0;->c:Lc/d/b/a/e/a/pj0;

    new-instance v1, Lc/d/b/a/e/a/m10;

    iget-object v2, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v1, p1, p2, v2}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/oj0;

    new-instance p2, Lc/d/b/a/e/a/tz0;

    invoke-direct {p2, p3}, Lc/d/b/a/e/a/tz0;-><init>(Lc/d/b/a/e/a/kv0;)V

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/oj0;-><init>(Lc/d/b/a/e/a/lc0;)V

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/pj0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/oj0;)Lc/d/b/a/e/a/nj0;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->a()Lc/d/b/a/e/a/p50;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/uw;

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/zg1;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/uw;-><init>(Lc/d/b/a/e/a/zg1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/zz0;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, v0, v1}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->b()Lc/d/b/a/e/a/y50;

    move-result-object p2

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->c()Lc/d/b/a/e/a/p40;

    move-result-object v0

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->i()Lc/d/b/a/e/a/v60;

    move-result-object v1

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->k()Lc/d/b/a/e/a/xa0;

    move-result-object v2

    iget-object p3, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p3, Lc/d/b/a/e/a/fx0;

    new-instance v3, Lc/d/b/a/e/a/yz0;

    invoke-direct {v3, v1, v0, p2, v2}, Lc/d/b/a/e/a/yz0;-><init>(Lc/d/b/a/e/a/v60;Lc/d/b/a/e/a/p40;Lc/d/b/a/e/a/y50;Lc/d/b/a/e/a/xa0;)V

    .line 1
    monitor-enter p3

    :try_start_0
    iput-object v3, p3, Lc/d/b/a/e/a/fx0;->b:Lc/d/b/a/e/a/vi;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p3

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->h()Lc/d/b/a/e/a/mj0;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit p3

    throw p1
.end method
