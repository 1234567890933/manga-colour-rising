.class public final Lc/d/b/a/e/a/ea;
.super Lc/d/b/a/a/s/b;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/a/s/b;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/gs2;

.field public final c:Lc/d/b/a/e/a/t;

.field public final d:Lc/d/b/a/e/a/uc;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    invoke-direct {p0}, Lc/d/b/a/a/s/b;-><init>()V

    new-instance v5, Lc/d/b/a/e/a/uc;

    invoke-direct {v5}, Lc/d/b/a/e/a/uc;-><init>()V

    iput-object v5, p0, Lc/d/b/a/e/a/ea;->d:Lc/d/b/a/e/a/uc;

    iput-object p1, p0, Lc/d/b/a/e/a/ea;->a:Landroid/content/Context;

    sget-object v0, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    iput-object v0, p0, Lc/d/b/a/e/a/ea;->b:Lc/d/b/a/e/a/gs2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v0, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 2
    new-instance v3, Lc/d/b/a/e/a/hs2;

    invoke-direct {v3}, Lc/d/b/a/e/a/hs2;-><init>()V

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Lc/d/b/a/e/a/xs2;

    move-object v0, v6

    move-object v2, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/xs2;-><init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V

    const/4 p2, 0x0

    invoke-virtual {v6, p1, p2}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/t;

    .line 4
    iput-object p1, p0, Lc/d/b/a/e/a/ea;->c:Lc/d/b/a/e/a/t;

    return-void
.end method


# virtual methods
.method public final b(Lc/d/b/a/a/k;)V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ea;->c:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    new-instance v1, Lc/d/b/a/e/a/b;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/b;-><init>(Lc/d/b/a/a/k;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/t;->F2(Lc/d/b/a/e/a/f0;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-void

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final c(Z)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ea;->c:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/t;->m0(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-void

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final d(Landroid/app/Activity;)V
    .locals 2

    if-nez p1, :cond_0

    const-string v0, "The activity for show is null, will proceed with show using the context provided when loading the ad."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_0
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ea;->c:Lc/d/b/a/e/a/t;

    if-eqz v0, :cond_1

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/t;->X0(Lc/d/b/a/c/a;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
