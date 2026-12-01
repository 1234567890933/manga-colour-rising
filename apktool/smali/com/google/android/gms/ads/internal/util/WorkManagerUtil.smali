.class public Lcom/google/android/gms/ads/internal/util/WorkManagerUtil;
.super Lc/d/b/a/a/v/b/f0;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation build Lcom/google/android/apps/common/proguard/UsedByReflection;
        value = "This class must be instantiated reflectively so that the default class loader can be used."
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/a/v/b/f0;-><init>()V

    return-void
.end method


# virtual methods
.method public final zze(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3
    .param p1    # Lc/d/b/a/c/a;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lb/a0/c$a;

    invoke-direct {v1}, Lb/a0/c$a;-><init>()V

    .line 2
    new-instance v2, Lb/a0/c;

    invoke-direct {v2, v1}, Lb/a0/c;-><init>(Lb/a0/c$a;)V

    .line 3
    invoke-static {v0, v2}, Lb/a0/y/l;->c(Landroid/content/Context;Lb/a0/c;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :catch_0
    new-instance v0, Lb/a0/d$a;

    invoke-direct {v0}, Lb/a0/d$a;-><init>()V

    sget-object v1, Lb/a0/n;->c:Lb/a0/n;

    .line 5
    iput-object v1, v0, Lb/a0/d$a;->a:Lb/a0/n;

    .line 6
    new-instance v1, Lb/a0/d;

    invoke-direct {v1, v0}, Lb/a0/d;-><init>(Lb/a0/d$a;)V

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v2, "uri"

    .line 8
    invoke-virtual {v0, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p2, "gws_query_id"

    invoke-virtual {v0, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance p2, Lb/a0/f;

    invoke-direct {p2, v0}, Lb/a0/f;-><init>(Ljava/util/Map;)V

    invoke-static {p2}, Lb/a0/f;->c(Lb/a0/f;)[B

    .line 10
    new-instance p3, Lb/a0/o$a;

    const-class v0, Lcom/google/android/gms/ads/internal/offline/buffering/OfflineNotificationPoster;

    invoke-direct {p3, v0}, Lb/a0/o$a;-><init>(Ljava/lang/Class;)V

    .line 11
    iget-object v0, p3, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iput-object v1, v0, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 12
    iput-object p2, v0, Lb/a0/y/s/p;->e:Lb/a0/f;

    .line 13
    iget-object p2, p3, Lb/a0/v$a;->c:Ljava/util/Set;

    const-string v0, "offline_notification_work"

    invoke-interface {p2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    invoke-virtual {p3}, Lb/a0/v$a;->a()Lb/a0/v;

    move-result-object p2

    check-cast p2, Lb/a0/o;

    .line 15
    :try_start_1
    invoke-static {p1}, Lb/a0/y/l;->b(Landroid/content/Context;)Lb/a0/y/l;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 16
    invoke-virtual {p1, p2}, Lb/a0/u;->a(Lb/a0/v;)Lb/a0/p;

    const/4 p1, 0x1

    return p1

    :catch_1
    move-exception p1

    const-string p2, "Failed to instantiate WorkManager."

    invoke-static {p2, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    return p1
.end method

.method public final zzf(Lc/d/b/a/c/a;)V
    .locals 4
    .param p1    # Lc/d/b/a/c/a;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lb/a0/c$a;

    invoke-direct {v1}, Lb/a0/c$a;-><init>()V

    .line 2
    new-instance v2, Lb/a0/c;

    invoke-direct {v2, v1}, Lb/a0/c;-><init>(Lb/a0/c$a;)V

    .line 3
    invoke-static {v0, v2}, Lb/a0/y/l;->c(Landroid/content/Context;Lb/a0/c;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :catch_0
    :try_start_1
    invoke-static {p1}, Lb/a0/y/l;->b(Landroid/content/Context;)Lb/a0/y/l;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lb/a0/y/t/b;

    const-string v1, "offline_ping_sender_work"

    invoke-direct {v0, p1, v1}, Lb/a0/y/t/b;-><init>(Lb/a0/y/l;Ljava/lang/String;)V

    .line 7
    iget-object v2, p1, Lb/a0/y/l;->d:Lb/a0/y/t/t/a;

    check-cast v2, Lb/a0/y/t/t/b;

    .line 8
    iget-object v2, v2, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {v2, v0}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    .line 9
    new-instance v0, Lb/a0/d$a;

    invoke-direct {v0}, Lb/a0/d$a;-><init>()V

    sget-object v2, Lb/a0/n;->c:Lb/a0/n;

    .line 10
    iput-object v2, v0, Lb/a0/d$a;->a:Lb/a0/n;

    .line 11
    new-instance v2, Lb/a0/d;

    invoke-direct {v2, v0}, Lb/a0/d;-><init>(Lb/a0/d$a;)V

    .line 12
    new-instance v0, Lb/a0/o$a;

    const-class v3, Lcom/google/android/gms/ads/internal/offline/buffering/OfflinePingSender;

    invoke-direct {v0, v3}, Lb/a0/o$a;-><init>(Ljava/lang/Class;)V

    .line 13
    iget-object v3, v0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iput-object v2, v3, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 14
    iget-object v2, v0, Lb/a0/v$a;->c:Ljava/util/Set;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    invoke-virtual {v0}, Lb/a0/v$a;->a()Lb/a0/v;

    move-result-object v0

    check-cast v0, Lb/a0/o;

    invoke-virtual {p1, v0}, Lb/a0/u;->a(Lb/a0/v;)Lb/a0/p;

    return-void

    :catch_1
    move-exception p1

    const-string v0, "Failed to instantiate WorkManager."

    invoke-static {v0, p1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
