.class public final synthetic Lc/d/b/a/e/a/ox0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Lc/d/b/a/e/a/px0;

.field public final b:Lc/d/b/a/e/a/kv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/px0;Lc/d/b/a/e/a/kv0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ox0;->a:Lc/d/b/a/e/a/px0;

    iput-object p2, p0, Lc/d/b/a/e/a/ox0;->b:Lc/d/b/a/e/a/kv0;

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ox0;->a:Lc/d/b/a/e/a/px0;

    iget-object v1, p0, Lc/d/b/a/e/a/ox0;->b:Lc/d/b/a/e/a/kv0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v2, v1, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v2, Lc/d/b/a/e/a/zg1;

    invoke-virtual {v2, p1}, Lc/d/b/a/e/a/zg1;->b(Z)V

    iget-object p1, v0, Lc/d/b/a/e/a/px0;->c:Lc/d/b/a/e/a/tm;

    iget p1, p1, Lc/d/b/a/e/a/tm;->d:I

    sget-object v0, Lc/d/b/a/e/a/w2;->q0:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ge p1, v0, :cond_0

    iget-object p1, v1, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/zg1;

    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object p1, p1, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {p1}, Lc/d/b/a/e/a/ad;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 5
    :cond_0
    iget-object p1, v1, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast p1, Lc/d/b/a/e/a/zg1;

    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lc/d/b/a/e/a/qg1; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iget-object p1, p1, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 7
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 8
    invoke-interface {p1, v0}, Lc/d/b/a/e/a/ad;->L1(Lc/d/b/a/c/a;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_0
    return-void

    :catchall_1
    move-exception p1

    :try_start_4
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_4
    .catch Lc/d/b/a/e/a/qg1; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p1

    const-string p2, "Cannot show interstitial."

    .line 9
    invoke-static {p2}, Lb/v/c;->s1(Ljava/lang/String;)V

    new-instance p2, Lc/d/b/a/e/a/kc0;

    invoke-virtual {p1}, Ljava/lang/Exception;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/kc0;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method
