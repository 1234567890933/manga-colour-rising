.class public final synthetic Lc/d/b/a/a/v/b/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/a/v/b/l;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/b/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/v/b/k;->b:Lc/d/b/a/a/v/b/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/a/v/b/k;->b:Lc/d/b/a/a/v/b/l;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->m:Lc/d/b/a/a/v/b/o;

    .line 3
    iget-object v2, v0, Lc/d/b/a/a/v/b/l;->a:Landroid/content/Context;

    iget-object v3, v0, Lc/d/b/a/a/v/b/l;->c:Ljava/lang/String;

    iget-object v4, v0, Lc/d/b/a/a/v/b/l;->d:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/a/v/b/l;->e:Ljava/lang/String;

    .line 4
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/o;->c()Z

    move-result v5

    sget-object v6, Lc/d/b/a/e/a/w2;->z2:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v7, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v7, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v7, v6}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v1, v2, v6, v3, v4}, Lc/d/b/a/a/v/b/o;->g(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v6

    invoke-virtual {v6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6, v4}, Lc/d/b/a/a/v/b/o;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_0

    const-string v0, "Not linked for debug signals."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    :try_start_0
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "debug_mode"

    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v7, "1"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    iget-object v7, v1, Lc/d/b/a/a/v/b/o;->a:Ljava/lang/Object;

    monitor-enter v7

    :try_start_1
    iput-boolean v6, v1, Lc/d/b/a/a/v/b/o;->d:Z

    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v6, :cond_2

    if-nez v5, :cond_1

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v1, v2, v4, v0, v3}, Lc/d/b/a/a/v/b/o;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-string v0, "Device is linked for debug signals."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    const-string v0, "The device is successfully linked for troubleshooting."

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v1, v2, v0, v3, v4}, Lc/d/b/a/a/v/b/o;->d(Landroid/content/Context;Ljava/lang/String;ZZ)V

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catch_0
    move-exception v0

    const-string v5, "Fail to get debug mode response json."

    invoke-static {v5, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    invoke-virtual {v1, v2, v3, v4}, Lc/d/b/a/a/v/b/o;->f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method
