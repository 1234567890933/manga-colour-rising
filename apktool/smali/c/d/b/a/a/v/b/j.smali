.class public final synthetic Lc/d/b/a/a/v/b/j;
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

    iput-object p1, p0, Lc/d/b/a/a/v/b/j;->b:Lc/d/b/a/a/v/b/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/a/v/b/j;->b:Lc/d/b/a/a/v/b/l;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->m:Lc/d/b/a/a/v/b/o;

    .line 3
    iget-object v2, v0, Lc/d/b/a/a/v/b/l;->a:Landroid/content/Context;

    iget-object v3, v0, Lc/d/b/a/a/v/b/l;->c:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/a/v/b/l;->d:Ljava/lang/String;

    .line 4
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Lc/d/b/a/e/a/w2;->y2:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v1, v2, v4, v3, v0}, Lc/d/b/a/a/v/b/o;->g(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4, v0}, Lc/d/b/a/a/v/b/o;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    const-string v0, "Not linked for in app preview."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v4, "gct"

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v7, "status"

    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v1, Lc/d/b/a/a/v/b/o;->e:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v5, v1, Lc/d/b/a/a/v/b/o;->a:Ljava/lang/Object;

    monitor-enter v5

    :try_start_1
    iput-object v4, v1, Lc/d/b/a/a/v/b/o;->c:Ljava/lang/String;

    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v4, "2"

    iget-object v5, v1, Lc/d/b/a/a/v/b/o;->e:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    const-string v0, "Creative is not pushed for this device."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    const-string v0, "There was no creative pushed from DFP to the device."

    invoke-virtual {v1, v2, v0, v5, v5}, Lc/d/b/a/a/v/b/o;->d(Landroid/content/Context;Ljava/lang/String;ZZ)V

    goto :goto_1

    :cond_1
    const-string v4, "1"

    iget-object v7, v1, Lc/d/b/a/a/v/b/o;->e:Ljava/lang/String;

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v4, "The app is not linked for creative preview."

    invoke-static {v4}, Lb/v/c;->h1(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v3, v0}, Lc/d/b/a/a/v/b/o;->f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    const-string v0, "0"

    iget-object v3, v1, Lc/d/b/a/a/v/b/o;->e:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "Device is linked for in app preview."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    const-string v0, "The device is successfully linked for creative preview."

    invoke-virtual {v1, v2, v0, v5, v6}, Lc/d/b/a/a/v/b/o;->d(Landroid/content/Context;Ljava/lang/String;ZZ)V

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catch_0
    move-exception v0

    const-string v3, "Fail to get in app preview response json."

    invoke-static {v3, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    const-string v0, "In-app preview failed to load because of a system error. Please try again later."

    invoke-virtual {v1, v2, v0, v6, v6}, Lc/d/b/a/a/v/b/o;->d(Landroid/content/Context;Ljava/lang/String;ZZ)V

    :cond_3
    :goto_1
    return-void
.end method
