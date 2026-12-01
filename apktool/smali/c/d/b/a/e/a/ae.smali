.class public final Lc/d/b/a/e/a/ae;
.super Lc/d/b/a/e/a/zc;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<NETWORK_EXTRAS::",
        "Lc/d/a/d/f;",
        "SERVER_PARAMETERS:",
        "Lc/d/a/d/e;",
        ">",
        "Lc/d/b/a/e/a/zc;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/a/d/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/d/b<",
            "TNETWORK_EXTRAS;TSERVER_PARAMETERS;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/a/d/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TNETWORK_EXTRAS;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/a/d/b;Lc/d/a/d/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/a/d/b<",
            "TNETWORK_EXTRAS;TSERVER_PARAMETERS;>;TNETWORK_EXTRAS;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/zc;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    iput-object p2, p0, Lc/d/b/a/e/a/ae;->c:Lc/d/a/d/f;

    return-void
.end method

.method public static final E3(Lc/d/b/a/e/a/ds2;)Z
    .locals 0

    iget-boolean p0, p0, Lc/d/b/a/e/a/ds2;->g:Z

    if-nez p0, :cond_1

    .line 1
    sget-object p0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p0, p0, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/im;->e()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public final B()Lc/d/b/a/e/a/jd;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final C()Lc/d/b/a/e/a/a1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final D3(Ljava/lang/String;)Lc/d/a/d/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TSERVER_PARAMETERS;"
        }
    .end annotation

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance p1, Ljava/util/HashMap;

    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v1

    invoke-direct {p1, v1}, Ljava/util/HashMap;-><init>(I)V

    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/HashMap;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/HashMap;-><init>(I)V

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    invoke-interface {v0}, Lc/d/a/d/b;->getServerParametersType()Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/a/d/e;

    invoke-virtual {v0, p1}, Lc/d/a/d/e;->a(Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    return-object v0

    :catchall_0
    move-exception p1

    const-string v0, ""

    invoke-static {v0, p1}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object p1

    throw p1
.end method

.method public final F()Lc/d/b/a/e/a/gd;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final G0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/p9;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/c/a;",
            "Lc/d/b/a/e/a/p9;",
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/t9;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public final I0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 7

    iget-object p5, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    instance-of v0, p5, Lcom/google/ads/mediation/MediationBannerAdapter;

    if-nez v0, :cond_1

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Not a MediationBannerAdapter: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance p1, Landroid/os/RemoteException;

    invoke-direct {p1}, Landroid/os/RemoteException;-><init>()V

    throw p1

    :cond_1
    const-string p5, "Requesting banner ad from adapter."

    invoke-static {p5}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object p5, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    move-object v0, p5

    check-cast v0, Lcom/google/ads/mediation/MediationBannerAdapter;

    new-instance v1, Lc/d/b/a/e/a/de;

    invoke-direct {v1, p6}, Lc/d/b/a/e/a/de;-><init>(Lc/d/b/a/e/a/ed;)V

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Landroid/app/Activity;

    invoke-virtual {p0, p4}, Lc/d/b/a/e/a/ae;->D3(Ljava/lang/String;)Lc/d/a/d/e;

    move-result-object v3

    const/4 p1, 0x6

    new-array p4, p1, [Lc/d/a/c;

    sget-object p5, Lc/d/a/c;->b:Lc/d/a/c;

    const/4 p6, 0x0

    aput-object p5, p4, p6

    sget-object p5, Lc/d/a/c;->c:Lc/d/a/c;

    const/4 v4, 0x1

    aput-object p5, p4, v4

    const/4 p5, 0x2

    sget-object v4, Lc/d/a/c;->d:Lc/d/a/c;

    aput-object v4, p4, p5

    const/4 p5, 0x3

    sget-object v4, Lc/d/a/c;->e:Lc/d/a/c;

    aput-object v4, p4, p5

    const/4 p5, 0x4

    sget-object v4, Lc/d/a/c;->f:Lc/d/a/c;

    aput-object v4, p4, p5

    const/4 p5, 0x5

    sget-object v4, Lc/d/a/c;->g:Lc/d/a/c;

    aput-object v4, p4, p5

    :goto_1
    if-ge p6, p1, :cond_3

    aget-object p5, p4, p6

    .line 1
    iget-object p5, p5, Lc/d/a/c;->a:Lc/d/b/a/a/f;

    .line 2
    iget p5, p5, Lc/d/b/a/a/f;->a:I

    .line 3
    iget v4, p2, Lc/d/b/a/e/a/hs2;->f:I

    if-ne p5, v4, :cond_2

    aget-object p5, p4, p6

    .line 4
    iget-object p5, p5, Lc/d/a/c;->a:Lc/d/b/a/a/f;

    .line 5
    iget p5, p5, Lc/d/b/a/a/f;->b:I

    .line 6
    iget v4, p2, Lc/d/b/a/e/a/hs2;->c:I

    if-ne p5, v4, :cond_2

    aget-object p1, p4, p6

    goto :goto_2

    :cond_2
    add-int/lit8 p6, p6, 0x1

    goto :goto_1

    :cond_3
    new-instance p1, Lc/d/a/c;

    iget p4, p2, Lc/d/b/a/e/a/hs2;->f:I

    iget p5, p2, Lc/d/b/a/e/a/hs2;->c:I

    iget-object p2, p2, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    .line 7
    new-instance p6, Lc/d/b/a/a/f;

    invoke-direct {p6, p4, p5, p2}, Lc/d/b/a/a/f;-><init>(IILjava/lang/String;)V

    .line 8
    invoke-direct {p1, p6}, Lc/d/a/c;-><init>(Lc/d/b/a/a/f;)V

    :goto_2
    move-object v4, p1

    invoke-static {p3}, Lc/d/b/a/e/a/ae;->E3(Lc/d/b/a/e/a/ds2;)Z

    move-result p1

    invoke-static {p3, p1}, Lb/v/c;->G0(Lc/d/b/a/e/a/ds2;Z)Lc/d/a/d/a;

    move-result-object v5

    iget-object v6, p0, Lc/d/b/a/e/a/ae;->c:Lc/d/a/d/f;

    invoke-interface/range {v0 .. v6}, Lcom/google/ads/mediation/MediationBannerAdapter;->requestBannerAd(Lc/d/a/d/c;Landroid/app/Activity;Lc/d/a/d/e;Lc/d/a/c;Lc/d/a/d/a;Lc/d/a/d/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string p2, ""

    invoke-static {p2, p1}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object p1

    throw p1
.end method

.method public final J()Lc/d/b/a/e/a/gf;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final K1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/vi;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final L1(Lc/d/b/a/c/a;)V
    .locals 0

    return-void
.end method

.method public final N1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 0

    return-void
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Q1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 7

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    invoke-virtual/range {v0 .. v6}, Lc/d/b/a/e/a/ae;->I0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    return-void
.end method

.method public final R(Lc/d/b/a/c/a;)V
    .locals 0

    return-void
.end method

.method public final R0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/vi;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/c/a;",
            "Lc/d/b/a/e/a/vi;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public final S2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/c/a;",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/ed;",
            "Lc/d/b/a/e/a/b5;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public final Y2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 0

    return-void
.end method

.method public final a2()Lc/d/b/a/e/a/md;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final d()Lc/d/b/a/c/a;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    instance-of v1, v0, Lcom/google/ads/mediation/MediationBannerAdapter;

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Not a MediationBannerAdapter: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0

    :cond_1
    :try_start_0
    check-cast v0, Lcom/google/ads/mediation/MediationBannerAdapter;

    invoke-interface {v0}, Lcom/google/ads/mediation/MediationBannerAdapter;->getBannerView()Landroid/view/View;

    move-result-object v0

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :catchall_0
    move-exception v0

    const-string v1, ""

    .line 2
    invoke-static {v1, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final d2(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    instance-of v1, v0, Lcom/google/ads/mediation/MediationInterstitialAdapter;

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Not a MediationInterstitialAdapter: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0

    :cond_1
    const-string v0, "Showing interstitial from adapter."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    check-cast v0, Lcom/google/ads/mediation/MediationInterstitialAdapter;

    invoke-interface {v0}, Lcom/google/ads/mediation/MediationInterstitialAdapter;->showInterstitial()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v1, ""

    invoke-static {v1, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final g0()Lc/d/b/a/e/a/id;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final i()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    invoke-interface {v0}, Lc/d/a/d/b;->destroy()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v1, ""

    invoke-static {v1, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final j0()Lc/d/b/a/e/a/gf;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final k()V
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final k0(Z)V
    .locals 0

    return-void
.end method

.method public final k3(Lc/d/b/a/c/a;)V
    .locals 0

    return-void
.end method

.method public final l()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final m()V
    .locals 1

    new-instance v0, Landroid/os/RemoteException;

    invoke-direct {v0}, Landroid/os/RemoteException;-><init>()V

    throw v0
.end method

.method public final m1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 6

    iget-object p4, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    instance-of v0, p4, Lcom/google/ads/mediation/MediationInterstitialAdapter;

    if-nez v0, :cond_1

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Not a MediationInterstitialAdapter: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, p2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    new-instance p1, Landroid/os/RemoteException;

    invoke-direct {p1}, Landroid/os/RemoteException;-><init>()V

    throw p1

    :cond_1
    const-string p4, "Requesting interstitial ad from adapter."

    invoke-static {p4}, Lb/v/c;->h1(Ljava/lang/String;)V

    :try_start_0
    iget-object p4, p0, Lc/d/b/a/e/a/ae;->b:Lc/d/a/d/b;

    move-object v0, p4

    check-cast v0, Lcom/google/ads/mediation/MediationInterstitialAdapter;

    new-instance v1, Lc/d/b/a/e/a/de;

    invoke-direct {v1, p5}, Lc/d/b/a/e/a/de;-><init>(Lc/d/b/a/e/a/ed;)V

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Landroid/app/Activity;

    invoke-virtual {p0, p3}, Lc/d/b/a/e/a/ae;->D3(Ljava/lang/String;)Lc/d/a/d/e;

    move-result-object v3

    invoke-static {p2}, Lc/d/b/a/e/a/ae;->E3(Lc/d/b/a/e/a/ds2;)Z

    move-result p1

    invoke-static {p2, p1}, Lb/v/c;->G0(Lc/d/b/a/e/a/ds2;Z)Lc/d/a/d/a;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/e/a/ae;->c:Lc/d/a/d/f;

    invoke-interface/range {v0 .. v5}, Lcom/google/ads/mediation/MediationInterstitialAdapter;->requestInterstitialAd(Lc/d/a/d/d;Landroid/app/Activity;Lc/d/a/d/e;Lc/d/a/d/a;Lc/d/a/d/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string p2, ""

    invoke-static {p2, p1}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object p1

    throw p1
.end method

.method public final n()V
    .locals 0

    return-void
.end method

.method public final o()Landroid/os/Bundle;
    .locals 1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0
.end method

.method public final q()Landroid/os/Bundle;
    .locals 1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0
.end method

.method public final r()Landroid/os/Bundle;
    .locals 1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0
.end method

.method public final t1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 6

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lc/d/b/a/e/a/ae;->m1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    return-void
.end method

.method public final u2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V
    .locals 0

    return-void
.end method

.method public final v()Lc/d/b/a/e/a/z5;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final y3(Lc/d/b/a/e/a/ds2;Ljava/lang/String;)V
    .locals 0

    return-void
.end method
