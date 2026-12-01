.class public Lc/d/b/a/e/a/ls;
.super Lc/d/b/a/e/a/pr;
.source ""


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0xb
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lc/d/b/a/e/a/pr;-><init>(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)V

    return-void
.end method


# virtual methods
.method public final K(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/webkit/WebView;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroid/webkit/WebResourceResponse;"
        }
    .end annotation

    instance-of v0, p1, Lc/d/b/a/e/a/ir;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string p1, "Tried to intercept request from a WebView that wasn\'t an AdWebView."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-object v1

    :cond_0
    check-cast p1, Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/pr;->u:Lc/d/b/a/e/a/yj;

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-interface {v0, p2, p3, v2}, Lc/d/b/a/e/a/yj;->a(Ljava/lang/String;Ljava/util/Map;I)V

    :cond_1
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    const-string v3, "mraid.js"

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_3

    if-nez p3, :cond_2

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p3

    :cond_2
    invoke-virtual {p0, p2, p3}, Lc/d/b/a/e/a/pr;->A(Ljava/lang/String;Ljava/util/Map;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object p2

    const/4 p3, 0x0

    if-eqz p2, :cond_4

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/pr;

    .line 1
    iget-object v0, p2, Lc/d/b/a/e/a/pr;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-boolean p3, p2, Lc/d/b/a/e/a/pr;->l:Z

    iput-boolean v2, p2, Lc/d/b/a/e/a/pr;->n:Z

    sget-object v2, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v3, Lc/d/b/a/e/a/kr;

    invoke-direct {v3, p2}, Lc/d/b/a/e/a/kr;-><init>(Lc/d/b/a/e/a/pr;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 2
    :cond_4
    :goto_0
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object p2

    invoke-virtual {p2}, Lc/d/b/a/e/a/ws;->d()Z

    move-result p2

    if-eqz p2, :cond_5

    sget-object p2, Lc/d/b/a/e/a/w2;->G:Lc/d/b/a/e/a/o2;

    .line 3
    :goto_1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    goto :goto_2

    :cond_5
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->M()Z

    move-result p2

    if-eqz p2, :cond_6

    sget-object p2, Lc/d/b/a/e/a/w2;->F:Lc/d/b/a/e/a/o2;

    goto :goto_1

    :cond_6
    sget-object p2, Lc/d/b/a/e/a/w2;->E:Lc/d/b/a/e/a/o2;

    goto :goto_1

    .line 5
    :goto_2
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 6
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->o()Lc/d/b/a/e/a/tm;

    move-result-object p1

    iget-object p1, p1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    const-string v3, "UTF-8"

    .line 7
    :try_start_1
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    const-string v5, "User-Agent"

    .line 8
    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 9
    invoke-virtual {v0, v2, p1}, Lc/d/b/a/a/v/b/g1;->B(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Cache-Control"

    const-string v0, "max-stale=3600"

    invoke-virtual {v4, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lc/d/b/a/a/v/b/d0;

    invoke-direct {p1, v2}, Lc/d/b/a/a/v/b/d0;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, p3, p2, v4, v1}, Lc/d/b/a/a/v/b/d0;->a(ILjava/lang/String;Ljava/util/Map;[B)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    const-wide/16 p2, 0x3c

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_0

    check-cast p1, Lc/d/b/a/e/a/dn;

    :try_start_2
    invoke-virtual {p1, p2, p3, v0}, Lc/d/b/a/e/a/dn;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_7

    new-instance p2, Landroid/webkit/WebResourceResponse;

    new-instance p3, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    const-string p1, "application/javascript"

    invoke-direct {p2, p1, v3, p3}, Landroid/webkit/WebResourceResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v1, p2

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_3

    :catch_2
    move-exception p1

    goto :goto_3

    :catch_3
    move-exception p1

    :goto_3
    const-string p2, "Could not fetch MRAID JS."

    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_7
    :goto_4
    return-object v1
.end method
