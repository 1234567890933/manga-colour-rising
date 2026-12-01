.class public final Lc/d/b/a/e/a/uk0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/rk0;

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lc/d/b/a/e/a/xc;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rk0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/uk0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p1, p0, Lc/d/b/a/e/a/uk0;->a:Lc/d/b/a/e/a/rk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lorg/json/JSONObject;)Lc/d/b/a/e/a/zg1;
    .locals 4

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/zg1;

    const-string v1, "com.google.ads.mediation.admob.AdMobAdapter"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance p2, Lc/d/b/a/e/a/vd;

    new-instance v1, Lcom/google/ads/mediation/admob/AdMobAdapter;

    invoke-direct {v1}, Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V

    invoke-direct {p2, v1}, Lc/d/b/a/e/a/vd;-><init>(Lc/d/b/a/a/x/f;)V

    goto :goto_1

    :cond_0
    const-string v1, "com.google.ads.mediation.AdUrlAdapter"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p2, Lc/d/b/a/e/a/vd;

    new-instance v1, Lcom/google/ads/mediation/AdUrlAdapter;

    invoke-direct {v1}, Lcom/google/ads/mediation/AdUrlAdapter;-><init>()V

    invoke-direct {p2, v1}, Lc/d/b/a/e/a/vd;-><init>(Lc/d/b/a/a/x/f;)V

    goto :goto_1

    :cond_1
    const-string v1, "com.google.ads.mediation.admob.AdMobCustomTabsAdapter"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance p2, Lc/d/b/a/e/a/vd;

    new-instance v1, Lcom/google/android/gms/internal/ads/zzasu;

    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/zzasu;-><init>()V

    invoke-direct {p2, v1}, Lc/d/b/a/e/a/vd;-><init>(Lc/d/b/a/a/x/f;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/uk0;->c()Lc/d/b/a/e/a/xc;

    move-result-object v1

    const-string v2, "com.google.ads.mediation.customevent.CustomEventAdapter"

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    if-eqz v2, :cond_6

    :cond_3
    :try_start_1
    const-string v2, "class_name"

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v1, p2}, Lc/d/b/a/e/a/xc;->w(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    const-string p2, "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"

    :goto_0
    invoke-interface {v1, p2}, Lc/d/b/a/e/a/xc;->t(Ljava/lang/String;)Lc/d/b/a/e/a/ad;

    move-result-object p2

    goto :goto_1

    :cond_4
    invoke-interface {v1, p2}, Lc/d/b/a/e/a/xc;->i0(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_0

    :cond_5
    const-string p2, "com.google.ads.mediation.customevent.CustomEventAdapter"
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    goto :goto_0

    :catch_0
    move-exception p2

    :try_start_2
    const-string v2, "Invalid custom event."

    invoke-static {v2, p2}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    invoke-interface {v1, p1}, Lc/d/b/a/e/a/xc;->t(Ljava/lang/String;)Lc/d/b/a/e/a/ad;

    move-result-object p2

    :goto_1
    invoke-direct {v0, p2}, Lc/d/b/a/e/a/zg1;-><init>(Lc/d/b/a/e/a/ad;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    iget-object p2, p0, Lc/d/b/a/e/a/uk0;->a:Lc/d/b/a/e/a/rk0;

    .line 1
    monitor-enter p2

    :try_start_3
    iget-object v1, p2, Lc/d/b/a/e/a/rk0;->a:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v1, :cond_7

    :catch_1
    :goto_2
    monitor-exit p2

    goto :goto_3

    .line 2
    :cond_7
    :try_start_4
    iget-object v1, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v1}, Lc/d/b/a/e/a/ad;->J()Lc/d/b/a/e/a/gf;

    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 3
    :try_start_5
    iget-object v2, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v2}, Lc/d/b/a/e/a/ad;->j0()Lc/d/b/a/e/a/gf;

    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 4
    :try_start_6
    new-instance v3, Lc/d/b/a/e/a/qk0;

    invoke-direct {v3, p1, v1, v2}, Lc/d/b/a/e/a/qk0;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/gf;Lc/d/b/a/e/a/gf;)V

    iget-object v1, p2, Lc/d/b/a/e/a/rk0;->a:Ljava/util/Map;

    invoke-interface {v1, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 5
    :try_start_7
    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catchall_1
    move-exception p1

    .line 6
    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1
    :try_end_7
    .catch Lc/d/b/a/e/a/qg1; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_3
    return-object v0

    :catchall_2
    move-exception p1

    .line 7
    monitor-exit p2

    throw p1

    :catchall_3
    move-exception p1

    .line 8
    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final b(Ljava/lang/String;)Lc/d/b/a/e/a/ue;
    .locals 5

    invoke-virtual {p0}, Lc/d/b/a/e/a/uk0;->c()Lc/d/b/a/e/a/xc;

    move-result-object v0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/xc;->E(Ljava/lang/String;)Lc/d/b/a/e/a/ue;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/uk0;->a:Lc/d/b/a/e/a/rk0;

    .line 1
    monitor-enter v1

    :try_start_0
    iget-object v2, v1, Lc/d/b/a/e/a/rk0;->a:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v2, :cond_0

    :catchall_0
    :goto_0
    monitor-exit v1

    goto :goto_1

    :cond_0
    :try_start_1
    invoke-interface {v0}, Lc/d/b/a/e/a/ue;->d()Lc/d/b/a/e/a/gf;

    move-result-object v2

    invoke-interface {v0}, Lc/d/b/a/e/a/ue;->g()Lc/d/b/a/e/a/gf;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    new-instance v4, Lc/d/b/a/e/a/qk0;

    invoke-direct {v4, p1, v2, v3}, Lc/d/b/a/e/a/qk0;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/gf;Lc/d/b/a/e/a/gf;)V

    iget-object v2, v1, Lc/d/b/a/e/a/rk0;->a:Ljava/util/Map;

    invoke-interface {v2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :goto_1
    return-object v0

    :catchall_1
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final c()Lc/d/b/a/e/a/xc;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/uk0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/xc;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "Unexpected call to adapter creator."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method
