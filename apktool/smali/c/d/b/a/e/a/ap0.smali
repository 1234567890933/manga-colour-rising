.class public final Lc/d/b/a/e/a/ap0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/u40;
.implements Lc/d/b/a/e/a/j70;
.implements Lc/d/b/a/e/a/i60;


# instance fields
.field public final b:Lc/d/b/a/e/a/kp0;

.field public final c:Ljava/lang/String;

.field public d:I

.field public e:Lc/d/b/a/e/a/zo0;

.field public f:Lc/d/b/a/e/a/k40;

.field public g:Lc/d/b/a/e/a/xr2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kp0;Lc/d/b/a/e/a/mg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->b:Lc/d/b/a/e/a/kp0;

    iget-object p1, p2, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->c:Ljava/lang/String;

    const/4 p1, 0x0

    iput p1, p0, Lc/d/b/a/e/a/ap0;->d:I

    sget-object p1, Lc/d/b/a/e/a/zo0;->b:Lc/d/b/a/e/a/zo0;

    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->e:Lc/d/b/a/e/a/zo0;

    return-void
.end method

.method public static b(Lc/d/b/a/e/a/k40;)Lorg/json/JSONObject;
    .locals 7

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 1
    iget-object v1, p0, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;

    const-string v2, "winningAdapterClassName"

    .line 2
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 3
    iget-wide v1, p0, Lc/d/b/a/e/a/k40;->e:J

    const-string v3, "responseSecsSinceEpoch"

    .line 4
    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 5
    iget-object v1, p0, Lc/d/b/a/e/a/k40;->c:Ljava/lang/String;

    const-string v2, "responseId"

    .line 6
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {p0}, Lc/d/b/a/e/a/k40;->g()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ms2;

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    iget-object v4, v2, Lc/d/b/a/e/a/ms2;->b:Ljava/lang/String;

    const-string v5, "adapterClassName"

    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-wide v4, v2, Lc/d/b/a/e/a/ms2;->c:J

    const-string v6, "latencyMillis"

    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    iget-object v2, v2, Lc/d/b/a/e/a/ms2;->d:Lc/d/b/a/e/a/xr2;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_1

    :cond_0
    invoke-static {v2}, Lc/d/b/a/e/a/ap0;->c(Lc/d/b/a/e/a/xr2;)Lorg/json/JSONObject;

    move-result-object v2

    :goto_1
    const-string v4, "error"

    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_0

    :cond_1
    const-string p0, "adNetworks"

    invoke-virtual {v0, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method

.method public static c(Lc/d/b/a/e/a/xr2;)Lorg/json/JSONObject;
    .locals 3

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    const-string v2, "errorDomain"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget v1, p0, Lc/d/b/a/e/a/xr2;->b:I

    const-string v2, "errorCode"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    iget-object v1, p0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    const-string v2, "errorDescription"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object p0, p0, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lc/d/b/a/e/a/ap0;->c(Lc/d/b/a/e/a/xr2;)Lorg/json/JSONObject;

    move-result-object p0

    :goto_0
    const-string v1, "underlyingError"

    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method


# virtual methods
.method public final K(Lc/d/b/a/e/a/x00;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->f:Lc/d/b/a/e/a/k40;

    sget-object p1, Lc/d/b/a/e/a/zo0;->c:Lc/d/b/a/e/a/zo0;

    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->e:Lc/d/b/a/e/a/zo0;

    return-void
.end method

.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/zo0;->d:Lc/d/b/a/e/a/zo0;

    iput-object v0, p0, Lc/d/b/a/e/a/ap0;->e:Lc/d/b/a/e/a/zo0;

    iput-object p1, p0, Lc/d/b/a/e/a/ap0;->g:Lc/d/b/a/e/a/xr2;

    return-void
.end method

.method public final R(Lc/d/b/a/e/a/hg1;)V
    .locals 1

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p1, p1, Lc/d/b/a/e/a/gg1;->a:Ljava/util/List;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/wf1;

    iget p1, p1, Lc/d/b/a/e/a/wf1;->b:I

    iput p1, p0, Lc/d/b/a/e/a/ap0;->d:I

    return-void
.end method

.method public final a()Lorg/json/JSONObject;
    .locals 4

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/ap0;->e:Lc/d/b/a/e/a/zo0;

    const-string v2, "state"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget v1, p0, Lc/d/b/a/e/a/ap0;->d:I

    packed-switch v1, :pswitch_data_0

    const-string v1, "UNKNOWN"

    goto :goto_0

    :pswitch_0
    const-string v1, "REWARDED_INTERSTITIAL"

    goto :goto_0

    :pswitch_1
    const-string v1, "APP_OPEN_AD"

    goto :goto_0

    :pswitch_2
    const-string v1, "REWARDED"

    goto :goto_0

    :pswitch_3
    const-string v1, "NATIVE"

    goto :goto_0

    :pswitch_4
    const-string v1, "NATIVE_EXPRESS"

    goto :goto_0

    :pswitch_5
    const-string v1, "INTERSTITIAL"

    goto :goto_0

    :pswitch_6
    const-string v1, "BANNER"

    :goto_0
    const-string v2, "format"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v1, p0, Lc/d/b/a/e/a/ap0;->f:Lc/d/b/a/e/a/k40;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lc/d/b/a/e/a/ap0;->b(Lc/d/b/a/e/a/k40;)Lorg/json/JSONObject;

    move-result-object v2

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/ap0;->g:Lc/d/b/a/e/a/xr2;

    if-eqz v1, :cond_1

    iget-object v1, v1, Lc/d/b/a/e/a/xr2;->f:Landroid/os/IBinder;

    if-eqz v1, :cond_1

    check-cast v1, Lc/d/b/a/e/a/k40;

    invoke-static {v1}, Lc/d/b/a/e/a/ap0;->b(Lc/d/b/a/e/a/k40;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v1}, Lc/d/b/a/e/a/k40;->g()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    iget-object v3, p0, Lc/d/b/a/e/a/ap0;->g:Lc/d/b/a/e/a/xr2;

    invoke-static {v3}, Lc/d/b/a/e/a/ap0;->c(Lc/d/b/a/e/a/xr2;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    const-string v3, "errors"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    :goto_1
    const-string v1, "responseInfo"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final z0(Lc/d/b/a/e/a/xh;)V
    .locals 4

    iget-object p1, p0, Lc/d/b/a/e/a/ap0;->b:Lc/d/b/a/e/a/kp0;

    iget-object v0, p0, Lc/d/b/a/e/a/ap0;->c:Ljava/lang/String;

    .line 1
    monitor-enter p1

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-boolean v1, p1, Lc/d/b/a/e/a/kp0;->k:Z

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget v1, p1, Lc/d/b/a/e/a/kp0;->l:I

    sget-object v3, Lc/d/b/a/e/a/w2;->i5:Lc/d/b/a/e/a/o2;

    .line 4
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lt v1, v2, :cond_1

    const-string v0, "Maximum number of ad requests stored reached. Dropping the current request."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v1, p1, Lc/d/b/a/e/a/kp0;->g:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p1, Lc/d/b/a/e/a/kp0;->g:Ljava/util/Map;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget v1, p1, Lc/d/b/a/e/a/kp0;->l:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p1, Lc/d/b/a/e/a/kp0;->l:I

    iget-object v1, p1, Lc/d/b/a/e/a/kp0;->g:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    :goto_0
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method
