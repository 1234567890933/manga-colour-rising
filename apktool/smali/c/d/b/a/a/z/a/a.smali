.class public final Lc/d/b/a/a/z/a/a;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(Landroid/webkit/WebView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/a;->b:Landroid/webkit/WebView;

    invoke-virtual {p1}, Landroid/webkit/WebView;->getContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/a/z/a/a;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public getQueryInfo()Ljava/lang/String;
    .locals 9
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/a/z/a/a;->a:Landroid/content/Context;

    sget-object v2, Lc/d/b/a/a/b;->b:Lc/d/b/a/a/b;

    .line 3
    new-instance v3, Lc/d/b/a/e/a/g1;

    invoke-direct {v3}, Lc/d/b/a/e/a/g1;-><init>()V

    .line 4
    iget-object v4, v3, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v5, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {v4, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v4, Lc/d/b/a/e/a/h1;

    invoke-direct {v4, v3}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    .line 6
    new-instance v3, Lc/d/b/a/a/z/a/d;

    invoke-direct {v3, p0, v0}, Lc/d/b/a/a/z/a/d;-><init>(Lc/d/b/a/a/z/a/a;Ljava/lang/String;)V

    const/4 v5, 0x0

    .line 7
    const-class v6, Lc/d/b/a/e/a/bh;

    monitor-enter v6

    :try_start_0
    sget-object v7, Lc/d/b/a/e/a/bh;->a:Lc/d/b/a/e/a/ll;

    if-nez v7, :cond_0

    .line 8
    sget-object v7, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v7, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 9
    new-instance v8, Lc/d/b/a/e/a/uc;

    invoke-direct {v8}, Lc/d/b/a/e/a/uc;-><init>()V

    .line 10
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Lc/d/b/a/e/a/ss2;

    invoke-direct {v7, v1, v8}, Lc/d/b/a/e/a/ss2;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/xc;)V

    const/4 v8, 0x0

    invoke-virtual {v7, v1, v8}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/e/a/ll;

    .line 11
    sput-object v7, Lc/d/b/a/e/a/bh;->a:Lc/d/b/a/e/a/ll;

    :cond_0
    sget-object v7, Lc/d/b/a/e/a/bh;->a:Lc/d/b/a/e/a/ll;

    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v7, :cond_1

    const-string v1, "Internal Error, query info generator is null."

    goto :goto_0

    .line 12
    :cond_1
    new-instance v6, Lc/d/b/a/c/b;

    invoke-direct {v6, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 13
    sget-object v8, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    invoke-virtual {v8, v1, v4}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object v1

    new-instance v4, Lc/d/b/a/e/a/pl;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v5, v2, v5, v1}, Lc/d/b/a/e/a/pl;-><init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;)V

    :try_start_1
    new-instance v1, Lc/d/b/a/e/a/ah;

    invoke-direct {v1, v3}, Lc/d/b/a/e/a/ah;-><init>(Lc/d/b/a/a/z/a/d;)V

    invoke-interface {v7, v6, v4, v1}, Lc/d/b/a/e/a/ll;->O1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/pl;Lc/d/b/a/e/a/gl;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    const-string v1, "Internal Error."

    :goto_0
    invoke-virtual {v3, v1}, Lc/d/b/a/a/z/a/d;->a(Ljava/lang/String;)V

    :goto_1
    return-object v0

    :catchall_0
    move-exception v0

    .line 14
    :try_start_2
    monitor-exit v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
