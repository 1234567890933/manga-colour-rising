.class public Lcom/google/android/gms/ads/internal/offline/buffering/OfflineNotificationPoster;
.super Landroidx/work/Worker;
.source ""


# instance fields
.field public final h:Lc/d/b/a/e/a/bg;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Landroidx/work/WorkerParameters;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 2
    new-instance v0, Lc/d/b/a/e/a/uc;

    invoke-direct {v0}, Lc/d/b/a/e/a/uc;-><init>()V

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/at2;->a(Landroid/content/Context;Lc/d/b/a/e/a/xc;)Lc/d/b/a/e/a/bg;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/ads/internal/offline/buffering/OfflineNotificationPoster;->h:Lc/d/b/a/e/a/bg;

    return-void
.end method


# virtual methods
.method public final doWork()Landroidx/work/ListenableWorker$a;
    .locals 5
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getInputData()Lb/a0/f;

    move-result-object v0

    const-string v1, "uri"

    invoke-virtual {v0, v1}, Lb/a0/f;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getInputData()Lb/a0/f;

    move-result-object v1

    const-string v2, "gws_query_id"

    invoke-virtual {v1, v2}, Lb/a0/f;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :try_start_0
    iget-object v2, p0, Lcom/google/android/gms/ads/internal/offline/buffering/OfflineNotificationPoster;->h:Lc/d/b/a/e/a/bg;

    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    .line 1
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v3}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {v2, v4, v0, v1}, Lc/d/b/a/e/a/bg;->p0(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance v0, Landroidx/work/ListenableWorker$a$c;

    invoke-direct {v0}, Landroidx/work/ListenableWorker$a$c;-><init>()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 4
    :catch_0
    new-instance v0, Landroidx/work/ListenableWorker$a$a;

    invoke-direct {v0}, Landroidx/work/ListenableWorker$a$a;-><init>()V

    return-object v0
.end method
