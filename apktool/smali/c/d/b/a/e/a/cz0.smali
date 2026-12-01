.class public final Lc/d/b/a/e/a/cz0;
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
        "Lc/d/b/a/e/a/ex0;",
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

    iput-object p1, p0, Lc/d/b/a/e/a/cz0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/cz0;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/cz0;->c:Lc/d/b/a/e/a/pj0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 4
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

    :try_start_0
    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, p1, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    iget v0, v0, Lc/d/b/a/e/a/dg1;->a:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/cz0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    iget-object v2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast v2, Lc/d/b/a/e/a/ed;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 2
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface {v0, v3, p1, p2, v2}, Lc/d/b/a/e/a/ad;->Y2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 4
    :cond_0
    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/cz0;->a:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    iget-object v2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast v2, Lc/d/b/a/e/a/ed;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 6
    new-instance v3, Lc/d/b/a/c/b;

    invoke-direct {v3, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 7
    invoke-interface {v0, v3, p1, p2, v2}, Lc/d/b/a/e/a/ad;->N1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    :try_start_4
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p1

    .line 8
    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "Fail to load ad from adapter "

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_1
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p3}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final bridge synthetic b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/cz0;->c:Lc/d/b/a/e/a/pj0;

    new-instance v1, Lc/d/b/a/e/a/m10;

    iget-object v2, p3, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    invoke-direct {v1, p1, p2, v2}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/oj0;

    new-instance p2, Lc/d/b/a/e/a/bz0;

    invoke-direct {p2, p3}, Lc/d/b/a/e/a/bz0;-><init>(Lc/d/b/a/e/a/kv0;)V

    invoke-direct {p1, p2}, Lc/d/b/a/e/a/oj0;-><init>(Lc/d/b/a/e/a/lc0;)V

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/pj0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/oj0;)Lc/d/b/a/e/a/nj0;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->a()Lc/d/b/a/e/a/p50;

    move-result-object p2

    new-instance v0, Lc/d/b/a/e/a/uw;

    iget-object v1, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/zg1;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/uw;-><init>(Lc/d/b/a/e/a/zg1;)V

    iget-object v1, p0, Lc/d/b/a/e/a/cz0;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p2, v0, v1}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->m()Lc/d/b/a/e/a/hz0;

    move-result-object p3

    invoke-virtual {p2, p3}, Lc/d/b/a/e/a/ex0;->E3(Lc/d/b/a/e/a/ed;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/nj0;->h()Lc/d/b/a/e/a/mj0;

    move-result-object p1

    return-object p1
.end method
