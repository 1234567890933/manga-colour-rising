.class public final synthetic Lc/d/b/a/e/a/bz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Lc/d/b/a/e/a/kv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kv0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bz0;->a:Lc/d/b/a/e/a/kv0;

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/bz0;->a:Lc/d/b/a/e/a/kv0;

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v1, Lc/d/b/a/e/a/zg1;

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/zg1;->b(Z)V

    iget-object p1, v0, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object p1, p1, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 2
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface {p1, v0}, Lc/d/b/a/e/a/ad;->k3(Lc/d/b/a/c/a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_2
    .catch Lc/d/b/a/e/a/qg1; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p1

    .line 4
    new-instance p2, Lc/d/b/a/e/a/kc0;

    invoke-virtual {p1}, Ljava/lang/Exception;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/kc0;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method
