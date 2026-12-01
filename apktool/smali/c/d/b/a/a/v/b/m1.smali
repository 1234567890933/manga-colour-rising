.class public Lc/d/b/a/a/v/b/m1;
.super Lc/d/b/a/a/v/b/l1;
.source ""


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x15
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/v/b/l1;-><init>()V

    return-void
.end method


# virtual methods
.method public final k(Landroid/content/Context;)Landroid/webkit/CookieManager;
    .locals 3

    invoke-static {}, Lc/d/b/a/a/v/b/d;->r()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    :try_start_0
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    move-exception p1

    const-string v1, "Failed to obtain CookieManager."

    invoke-static {v1, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    iget-object v2, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    const-string v2, "ApiLevelUtil.getCookieManager"

    invoke-interface {v1, p1, v2}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public final l(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)Lc/d/b/a/e/a/pr;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ms;

    invoke-direct {v0, p1, p2, p3}, Lc/d/b/a/e/a/ms;-><init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)V

    return-object v0
.end method

.method public final m()I
    .locals 1

    const v0, 0x1030226

    return v0
.end method

.method public final n(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)Landroid/webkit/WebResourceResponse;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            ")",
            "Landroid/webkit/WebResourceResponse;"
        }
    .end annotation

    new-instance v7, Landroid/webkit/WebResourceResponse;

    move-object v0, v7

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/io/InputStream;)V

    return-object v7
.end method
