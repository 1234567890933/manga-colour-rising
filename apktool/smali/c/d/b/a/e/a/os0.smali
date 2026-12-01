.class public final synthetic Lc/d/b/a/e/a/os0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/xs0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xs0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/os0;->b:Lc/d/b/a/e/a/xs0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/os0;->b:Lc/d/b/a/e/a/xs0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/xs0;->d:Lc/d/b/a/e/a/ii;

    check-cast v0, Lc/d/b/a/e/a/hi;

    .line 2
    iget-object v1, v0, Lc/d/b/a/e/a/hi;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/hi;->c:Landroid/content/SharedPreferences;

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/hi;->b:Landroid/content/Context;

    const-string v3, "google_ads_flags_meta"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    iput-object v2, v0, Lc/d/b/a/e/a/hi;->c:Landroid/content/SharedPreferences;

    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, v0, Lc/d/b/a/e/a/hi;->c:Landroid/content/SharedPreferences;

    const-string v2, "js_last_update"

    const-wide/16 v3, 0x0

    invoke-interface {v1, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v1

    .line 3
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    sub-long/2addr v3, v1

    sget-object v1, Lc/d/b/a/e/a/h4;->b:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v3, v1

    if-gez v1, :cond_1

    const/4 v0, 0x0

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    goto :goto_1

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/hi;->b:Landroid/content/Context;

    invoke-static {v1}, Lc/d/b/a/e/a/hi;->a(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v1

    iget-object v2, v0, Lc/d/b/a/e/a/hi;->d:Lc/d/b/a/e/a/ec;

    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/ec;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/gi;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/gi;-><init>(Lc/d/b/a/e/a/hi;)V

    sget-object v0, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v2, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    :goto_1
    const-string v1, "persistFlags"

    .line 5
    invoke-static {v0, v1}, Lb/v/c;->v0(Lc/d/b/a/e/a/ct1;Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v0

    .line 6
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
