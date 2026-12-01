.class public final synthetic Lc/d/b/a/e/a/lo0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/uo0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lo0;->b:Lc/d/b/a/e/a/uo0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/lo0;->b:Lc/d/b/a/e/a/uo0;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Lc/d/b/a/e/a/uo0;->c:Z

    if-eqz v1, :cond_0

    :goto_0
    monitor-exit v0

    goto :goto_1

    :cond_0
    const-string v1, "com.google.android.gms.ads.MobileAds"

    const-string v2, "Timeout."

    const/4 v3, 0x0

    .line 2
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 3
    invoke-interface {v4}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v4

    iget-wide v6, v0, Lc/d/b/a/e/a/uo0;->d:J

    sub-long/2addr v4, v6

    long-to-int v4, v4

    .line 4
    iget-object v5, v0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v6, Lc/d/b/a/e/a/m9;

    invoke-direct {v6, v1, v3, v4, v2}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {v5, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v1, v0, Lc/d/b/a/e/a/uo0;->e:Lc/d/b/a/e/a/dn;

    new-instance v2, Ljava/lang/Exception;

    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    goto :goto_0

    :goto_1
    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
