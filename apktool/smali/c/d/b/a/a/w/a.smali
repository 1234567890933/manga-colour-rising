.class public abstract Lc/d/b/a/a/w/a;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/a/e;Lc/d/b/a/a/w/b;)V
    .locals 6
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lc/d/b/a/a/e;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p3    # Lc/d/b/a/a/w/b;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    const-string v0, "Context cannot be null."

    invoke-static {p0, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "AdUnitId cannot be null."

    invoke-static {p1, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "AdRequest cannot be null."

    invoke-static {p2, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "LoadCallback cannot be null."

    invoke-static {p3, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/a/ea;

    invoke-direct {v0, p0, p1}, Lc/d/b/a/e/a/ea;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 1
    iget-object p0, p2, Lc/d/b/a/a/e;->a:Lc/d/b/a/e/a/h1;

    .line 2
    :try_start_0
    iget-object p1, v0, Lc/d/b/a/e/a/ea;->c:Lc/d/b/a/e/a/t;

    if-eqz p1, :cond_0

    iget-object p2, v0, Lc/d/b/a/e/a/ea;->d:Lc/d/b/a/e/a/uc;

    .line 3
    iget-object v1, p0, Lc/d/b/a/e/a/h1;->g:Ljava/util/Map;

    .line 4
    iput-object v1, p2, Lc/d/b/a/e/a/uc;->b:Ljava/util/Map;

    .line 5
    iget-object p2, v0, Lc/d/b/a/e/a/ea;->b:Lc/d/b/a/e/a/gs2;

    iget-object v1, v0, Lc/d/b/a/e/a/ea;->a:Landroid/content/Context;

    invoke-virtual {p2, v1, p0}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object p0

    new-instance p2, Lc/d/b/a/e/a/as2;

    invoke-direct {p2, p3, v0}, Lc/d/b/a/e/a/as2;-><init>(Lc/d/b/a/a/w/b;Ljava/lang/Object;)V

    invoke-interface {p1, p0, p2}, Lc/d/b/a/e/a/t;->H1(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/j;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    const-string p1, "#007 Could not call remote method."

    invoke-static {p1, p0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p0, Lc/d/b/a/a/l;

    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v2, "Internal Error."

    const-string v3, "com.google.android.gms.ads"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/a/l;-><init>(ILjava/lang/String;Ljava/lang/String;Lc/d/b/a/a/a;Lc/d/b/a/a/p;)V

    invoke-virtual {p3, p0}, Lc/d/b/a/a/w/b;->a(Lc/d/b/a/a/l;)V

    :cond_0
    :goto_0
    return-void
.end method


# virtual methods
.method public abstract b(Lc/d/b/a/a/k;)V
.end method

.method public abstract c(Z)V
.end method

.method public abstract d(Landroid/app/Activity;)V
    .param p1    # Landroid/app/Activity;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
.end method
