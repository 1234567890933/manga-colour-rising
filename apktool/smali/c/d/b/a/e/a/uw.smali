.class public final Lc/d/b/a/e/a/uw;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/l50;


# instance fields
.field public final b:Lc/d/b/a/e/a/zg1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/zg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uw;->b:Lc/d/b/a/e/a/zg1;

    return-void
.end method


# virtual methods
.method public final k(Landroid/content/Context;)V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/uw;->b:Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz p1, :cond_0

    .line 2
    :try_start_2
    iget-object v0, p0, Lc/d/b/a/e/a/uw;->b:Lc/d/b/a/e/a/zg1;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lc/d/b/a/e/a/qg1; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 4
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ad;->R(Lc/d/b/a/c/a;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    :try_start_4
    new-instance v0, Lc/d/b/a/e/a/qg1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    return-void

    :catchall_1
    move-exception p1

    .line 6
    new-instance v0, Lc/d/b/a/e/a/qg1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_4
    .catch Lc/d/b/a/e/a/qg1; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p1

    const-string v0, "Cannot invoke onResume for the mediation adapter."

    .line 7
    invoke-static {v0, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final n(Landroid/content/Context;)V
    .locals 1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/uw;->b:Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object p1, p1, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {p1}, Lc/d/b/a/e/a/ad;->i()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance v0, Lc/d/b/a/e/a/qg1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_2
    .catch Lc/d/b/a/e/a/qg1; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p1

    const-string v0, "Cannot invoke onDestroy for the mediation adapter."

    .line 2
    invoke-static {v0, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final s(Landroid/content/Context;)V
    .locals 1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/uw;->b:Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object p1, p1, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {p1}, Lc/d/b/a/e/a/ad;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance v0, Lc/d/b/a/e/a/qg1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v0
    :try_end_2
    .catch Lc/d/b/a/e/a/qg1; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p1

    const-string v0, "Cannot invoke onPause for the mediation adapter."

    .line 2
    invoke-static {v0, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
