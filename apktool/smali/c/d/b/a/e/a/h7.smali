.class public final Lc/d/b/a/e/a/h7;
.super Lc/d/b/a/e/a/q6;
.source ""


# instance fields
.field public final b:Lc/d/b/a/a/t/g$a;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/t/g$a;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/q6;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h7;->b:Lc/d/b/a/a/t/g$a;

    return-void
.end method


# virtual methods
.method public final A0(Lc/d/b/a/e/a/a7;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/h7;->b:Lc/d/b/a/a/t/g$a;

    new-instance v1, Lc/d/b/a/e/a/b7;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/b7;-><init>(Lc/d/b/a/e/a/a7;)V

    check-cast v0, Lc/d/a/d/l;

    .line 1
    iget-object p1, v0, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    iget-object v0, v0, Lc/d/a/d/l;->b:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    new-instance v2, Lc/d/a/d/h;

    invoke-direct {v2, v1}, Lc/d/a/d/h;-><init>(Lc/d/b/a/a/t/g;)V

    check-cast p1, Lc/d/b/a/e/a/wd;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    const-string v1, "Adapter called onAdLoaded."

    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iput-object v2, p1, Lc/d/b/a/e/a/wd;->b:Lc/d/a/d/h;

    instance-of v0, v0, Lcom/google/ads/mediation/admob/AdMobAdapter;

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v1, Lc/d/b/a/e/a/nd;

    invoke-direct {v1}, Lc/d/b/a/e/a/nd;-><init>()V

    .line 5
    monitor-enter v0

    :try_start_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :goto_0
    :try_start_1
    iget-object p1, p1, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {p1}, Lc/d/b/a/e/a/ed;->h()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void

    :catchall_0
    move-exception p1

    .line 7
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method
