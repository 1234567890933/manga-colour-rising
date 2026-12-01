.class public final Lc/d/b/a/e/a/ff;
.super Lc/d/b/a/e/a/te;
.source ""


# instance fields
.field public final c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/te;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    return-void
.end method

.method public static final E3(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 4

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const-string v2, "Server parameters: "

    if-eqz v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :try_start_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    if-eqz p0, :cond_2

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance p0, Landroid/os/Bundle;

    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v2, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_1
    move-object v0, p0

    :cond_2
    return-object v0

    :catch_0
    move-exception p0

    const-string v0, ""

    invoke-static {v0, p0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p0, Landroid/os/RemoteException;

    invoke-direct {p0}, Landroid/os/RemoteException;-><init>()V

    throw p0
.end method

.method public static final F3(Lc/d/b/a/e/a/ds2;)Z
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
.method public final B2(Lc/d/b/a/c/a;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final C2(Lc/d/b/a/c/a;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/xe;)V
    .locals 7

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/df;

    invoke-direct {v0, p6}, Lc/d/b/a/e/a/df;-><init>(Lc/d/b/a/e/a/xe;)V

    iget-object p6, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v1, Lc/d/b/a/a/x/i;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    sparse-switch v2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v2, "rewarded_interstitial"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    move p2, v4

    goto :goto_1

    :sswitch_1
    const-string v2, "interstitial"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    move p2, v6

    goto :goto_1

    :sswitch_2
    const-string v2, "rewarded"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    move p2, v5

    goto :goto_1

    :sswitch_3
    const-string v2, "native"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    move p2, v3

    goto :goto_1

    :sswitch_4
    const-string v2, "banner"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_1

    :cond_0
    :goto_0
    const/4 p2, -0x1

    :goto_1
    if-eqz p2, :cond_5

    if-eq p2, v6, :cond_4

    if-eq p2, v5, :cond_3

    if-eq p2, v4, :cond_2

    if-ne p2, v3, :cond_1

    :try_start_1
    sget-object p2, Lc/d/b/a/a/b;->f:Lc/d/b/a/a/b;

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Internal Error"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    sget-object p2, Lc/d/b/a/a/b;->e:Lc/d/b/a/a/b;

    goto :goto_2

    :cond_3
    sget-object p2, Lc/d/b/a/a/b;->d:Lc/d/b/a/a/b;

    goto :goto_2

    :cond_4
    sget-object p2, Lc/d/b/a/a/b;->c:Lc/d/b/a/a/b;

    goto :goto_2

    :cond_5
    sget-object p2, Lc/d/b/a/a/b;->b:Lc/d/b/a/a/b;

    :goto_2
    invoke-direct {v1, p2, p4}, Lc/d/b/a/a/x/i;-><init>(Lc/d/b/a/a/b;Landroid/os/Bundle;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p4, Lc/d/b/a/a/x/t/a;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iget v1, p5, Lc/d/b/a/e/a/hs2;->f:I

    iget v2, p5, Lc/d/b/a/e/a/hs2;->c:I

    iget-object p5, p5, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    .line 1
    new-instance v3, Lc/d/b/a/a/f;

    invoke-direct {v3, v1, v2, p5}, Lc/d/b/a/a/f;-><init>(IILjava/lang/String;)V

    .line 2
    invoke-direct {p4, p1, p2, p3, v3}, Lc/d/b/a/a/x/t/a;-><init>(Landroid/content/Context;Ljava/util/List;Landroid/os/Bundle;Lc/d/b/a/a/f;)V

    invoke-virtual {p6, p4, v0}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->collectSignals(Lc/d/b/a/a/x/t/a;Lc/d/b/a/a/x/t/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string p2, "Error generating signals for RTB"

    invoke-static {p2, p1}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object p1

    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x533a80d4 -> :sswitch_4
        -0x3ebdafe9 -> :sswitch_3
        -0xe47b3f2 -> :sswitch_2
        0x240b672c -> :sswitch_1
        0x71ef0bbd -> :sswitch_0
    .end sparse-switch
.end method

.method public final D0(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ke;Lc/d/b/a/e/a/ed;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/bf;

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-direct {v2, v1, v3, v4}, Lc/d/b/a/e/a/bf;-><init>(Lc/d/b/a/e/a/ff;Lc/d/b/a/e/a/ke;Lc/d/b/a/e/a/ed;)V

    iget-object v3, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/j;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v8

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v9

    iget-object v10, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v11, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v12, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    move-object/from16 v6, p2

    invoke-direct {v4, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "max_ad_content_rating"

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v13, v0

    .line 2
    :try_start_2
    iget-object v14, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v4, v15

    move-object/from16 v6, p1

    invoke-direct/range {v4 .. v14}, Lc/d/b/a/a/x/j;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v15, v2}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbInterstitialAd(Lc/d/b/a/a/x/j;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v2, "Adapter failed to render interstitial ad."

    invoke-static {v2, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;
    .locals 1

    iget-object p1, p1, Lc/d/b/a/e/a/ds2;->n:Landroid/os/Bundle;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    return-object p1
.end method

.method public final E0(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move-object/from16 v2, p7

    :try_start_0
    new-instance v3, Lc/d/b/a/e/a/ze;

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct {v3, v4, v5}, Lc/d/b/a/e/a/ze;-><init>(Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;)V

    iget-object v4, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/g;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v9

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v10

    iget-object v11, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v12, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v13, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v5, Lorg/json/JSONObject;

    move-object/from16 v7, p2

    invoke-direct {v5, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v7, "max_ad_content_rating"

    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v14, v0

    .line 2
    :try_start_2
    iget v0, v2, Lc/d/b/a/e/a/hs2;->f:I

    iget v5, v2, Lc/d/b/a/e/a/hs2;->c:I

    iget-object v2, v2, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    .line 3
    new-instance v7, Lc/d/b/a/a/f;

    invoke-direct {v7, v0, v5, v2}, Lc/d/b/a/a/f;-><init>(IILjava/lang/String;)V

    .line 4
    iget-object v0, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v5, v15

    move-object v2, v7

    move-object/from16 v7, p1

    move-object v1, v15

    move-object v15, v2

    move-object/from16 v16, v0

    invoke-direct/range {v5 .. v16}, Lc/d/b/a/a/x/g;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Lc/d/b/a/a/f;Ljava/lang/String;)V

    invoke-virtual {v4, v1, v3}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbBannerAd(Lc/d/b/a/a/x/g;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v1, "Adapter failed to render banner ad."

    invoke-static {v1, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final E1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/cf;

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-direct {v2, v3, v4}, Lc/d/b/a/e/a/cf;-><init>(Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;)V

    iget-object v3, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/l;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v8

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v9

    iget-object v10, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v11, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v12, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    move-object/from16 v6, p2

    invoke-direct {v4, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "max_ad_content_rating"

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v13, v0

    .line 2
    :try_start_2
    iget-object v14, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v4, v15

    move-object/from16 v6, p1

    move-object v0, v15

    move-object/from16 v15, p7

    invoke-direct/range {v4 .. v15}, Lc/d/b/a/a/x/l;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/b5;)V

    invoke-virtual {v3, v0, v2}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbNativeAd(Lc/d/b/a/a/x/l;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v2, "Adapter failed to render native ad."

    invoke-static {v2, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final P0(Lc/d/b/a/c/a;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final U(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    return-void
.end method

.method public final b1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move-object/from16 v2, p7

    :try_start_0
    new-instance v3, Lc/d/b/a/e/a/af;

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct {v3, v4, v5}, Lc/d/b/a/e/a/af;-><init>(Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;)V

    iget-object v4, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/g;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v9

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v10

    iget-object v11, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v12, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v13, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v5, Lorg/json/JSONObject;

    move-object/from16 v7, p2

    invoke-direct {v5, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v7, "max_ad_content_rating"

    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v14, v0

    .line 2
    :try_start_2
    iget v0, v2, Lc/d/b/a/e/a/hs2;->f:I

    iget v5, v2, Lc/d/b/a/e/a/hs2;->c:I

    iget-object v2, v2, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    .line 3
    new-instance v7, Lc/d/b/a/a/f;

    invoke-direct {v7, v0, v5, v2}, Lc/d/b/a/a/f;-><init>(IILjava/lang/String;)V

    .line 4
    iget-object v0, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v5, v15

    move-object v2, v7

    move-object/from16 v7, p1

    move-object v1, v15

    move-object v15, v2

    move-object/from16 v16, v0

    invoke-direct/range {v5 .. v16}, Lc/d/b/a/a/x/g;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Lc/d/b/a/a/f;Ljava/lang/String;)V

    invoke-virtual {v4, v1, v3}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbInterscrollerAd(Lc/d/b/a/a/x/g;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v1, "Adapter failed to render interscroller ad."

    invoke-static {v1, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final d()Lc/d/b/a/e/a/gf;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    invoke-virtual {v0}, Lc/d/b/a/a/x/a;->getVersionInfo()Lc/d/b/a/a/x/r;

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public final f()Lc/d/b/a/e/a/a1;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    instance-of v1, v0, Lc/d/b/a/a/x/u;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    :try_start_0
    check-cast v0, Lc/d/b/a/a/x/u;

    invoke-interface {v0}, Lc/d/b/a/a/x/u;->getVideoController()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    const-string v1, ""

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-object v2
.end method

.method public final g()Lc/d/b/a/e/a/gf;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    invoke-virtual {v0}, Lc/d/b/a/a/x/a;->getSDKVersionInfo()Lc/d/b/a/a/x/r;

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public final m2(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/ef;

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-direct {v2, v1, v3, v4}, Lc/d/b/a/e/a/ef;-><init>(Lc/d/b/a/e/a/ff;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V

    iget-object v3, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/n;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v8

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v9

    iget-object v10, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v11, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v12, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    move-object/from16 v6, p2

    invoke-direct {v4, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "max_ad_content_rating"

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v13, v0

    .line 2
    :try_start_2
    iget-object v14, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v4, v15

    move-object/from16 v6, p1

    invoke-direct/range {v4 .. v14}, Lc/d/b/a/a/x/n;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v15, v2}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbRewardedAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v2, "Adapter failed to render rewarded ad."

    invoke-static {v2, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final p3(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    :try_start_0
    new-instance v2, Lc/d/b/a/e/a/ef;

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-direct {v2, v1, v3, v4}, Lc/d/b/a/e/a/ef;-><init>(Lc/d/b/a/e/a/ff;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V

    iget-object v3, v1, Lc/d/b/a/e/a/ff;->c:Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;

    new-instance v15, Lc/d/b/a/a/x/n;

    invoke-static/range {p4 .. p4}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroid/content/Context;

    invoke-static/range {p2 .. p2}, Lc/d/b/a/e/a/ff;->E3(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/ff;->D3(Lc/d/b/a/e/a/ds2;)Landroid/os/Bundle;

    move-result-object v8

    invoke-static/range {p3 .. p3}, Lc/d/b/a/e/a/ff;->F3(Lc/d/b/a/e/a/ds2;)Z

    move-result v9

    iget-object v10, v0, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget v11, v0, Lc/d/b/a/e/a/ds2;->h:I

    iget v12, v0, Lc/d/b/a/e/a/ds2;->u:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    move-object/from16 v6, p2

    invoke-direct {v4, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v6, "max_ad_content_rating"

    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-object v13, v0

    .line 2
    :try_start_2
    iget-object v14, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    move-object v4, v15

    move-object/from16 v6, p1

    invoke-direct/range {v4 .. v14}, Lc/d/b/a/a/x/n;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v15, v2}, Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;->loadRtbRewardedInterstitialAd(Lc/d/b/a/a/x/n;Lc/d/b/a/a/x/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v2, "Adapter failed to render rewarded interstitial ad."

    invoke-static {v2, v0}, Lc/a/a/a/a;->m(Ljava/lang/String;Ljava/lang/Throwable;)Landroid/os/RemoteException;

    move-result-object v0

    throw v0
.end method

.method public final z1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;)V
    .locals 8

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/e/a/ff;->E1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;)V

    return-void
.end method
