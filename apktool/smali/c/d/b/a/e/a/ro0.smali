.class public final Lc/d/b/a/e/a/ro0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/uo0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p1, Lc/d/b/a/e/a/uo0;->c:Z

    const-string v0, "com.google.android.gms.ads.MobileAds"

    const-string v1, "Internal Error."

    const/4 v2, 0x0

    .line 2
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 3
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v3

    iget-object v5, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    .line 4
    iget-wide v5, v5, Lc/d/b/a/e/a/uo0;->d:J

    sub-long/2addr v3, v5

    long-to-int v3, v3

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v4, Lc/d/b/a/e/a/m9;

    invoke-direct {v4, v0, v2, v3, v1}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {p1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    .line 7
    iget-object p1, p1, Lc/d/b/a/e/a/uo0;->e:Lc/d/b/a/e/a/dn;

    .line 8
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    check-cast p1, Ljava/lang/String;

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/d/b/a/e/a/uo0;->c:Z

    const-string v2, "com.google.android.gms.ads.MobileAds"

    const-string v3, ""

    .line 2
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 3
    invoke-interface {v4}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v4

    iget-object v6, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    .line 4
    iget-wide v6, v6, Lc/d/b/a/e/a/uo0;->d:J

    sub-long/2addr v4, v6

    long-to-int v4, v4

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v5, Lc/d/b/a/e/a/m9;

    invoke-direct {v5, v2, v1, v4, v3}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {v0, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/ro0;->a:Lc/d/b/a/e/a/uo0;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/uo0;->i:Ljava/util/concurrent/Executor;

    .line 8
    new-instance v1, Lc/d/b/a/e/a/qo0;

    invoke-direct {v1, p0, p1}, Lc/d/b/a/e/a/qo0;-><init>(Lc/d/b/a/e/a/ro0;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
