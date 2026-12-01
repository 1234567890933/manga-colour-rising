.class public final Lc/d/b/a/a/v/g;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lc/d/b/a/a/v/g;->b:J

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lc/d/b/a/e/a/tm;ZLc/d/b/a/e/a/wl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 6

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iget-wide v3, p0, Lc/d/b/a/a/v/g;->b:J

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x1388

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    const-string p1, "Not retrying to fetch app settings"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v1, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v1}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v1

    iput-wide v1, p0, Lc/d/b/a/a/v/g;->b:J

    if-nez p4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    iget-wide v1, p4, Lc/d/b/a/e/a/wl;->f:J

    .line 6
    iget-object v3, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 7
    invoke-interface {v3}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    sget-object v5, Lc/d/b/a/e/a/w2;->Y1:Lc/d/b/a/e/a/o2;

    sub-long/2addr v3, v1

    .line 8
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v1, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v3, v1

    if-gtz v1, :cond_2

    .line 10
    iget-boolean p4, p4, Lc/d/b/a/e/a/wl;->h:Z

    if-eqz p4, :cond_2

    return-void

    :cond_2
    :goto_0
    if-nez p1, :cond_3

    const-string p1, "Context not provided to fetch application settings"

    .line 11
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_3
    invoke-static {p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-eqz p4, :cond_5

    invoke-static {p6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_4

    goto :goto_1

    :cond_4
    const-string p1, "App settings could not be fetched. Required parameters missing"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_5
    :goto_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p4

    if-nez p4, :cond_6

    move-object p4, p1

    :cond_6
    iput-object p4, p0, Lc/d/b/a/a/v/g;->a:Landroid/content/Context;

    .line 12
    iget-object v0, v0, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 13
    invoke-virtual {v0, p4, p2}, Lc/d/b/a/e/a/rb;->b(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object p2

    sget-object p4, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    .line 14
    new-instance v0, Lc/d/b/a/e/a/ec;

    iget-object p2, p2, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v1, "google.afma.config.fetchAppSettings"

    invoke-direct {v0, p2, v1, p4, p4}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 15
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    invoke-static {p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_7

    const-string p4, "app_id"

    invoke-virtual {p2, p4, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_2

    :cond_7
    invoke-static {p6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_8

    const-string p4, "ad_unit_id"

    invoke-virtual {p2, p4, p6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_8
    :goto_2
    const-string p4, "is_init"

    invoke-virtual {p2, p4, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string p3, "pn"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/ec;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    sget-object p2, Lc/d/b/a/a/v/f;->a:Lc/d/b/a/e/a/is1;

    sget-object p3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    if-eqz p7, :cond_9

    check-cast p1, Lc/d/b/a/e/a/dn;

    .line 16
    iget-object p1, p1, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {p1, p7, p3}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_9
    const-string p1, "ConfigLoader.maybeFetchNewAppSettings"

    .line 17
    invoke-static {p2, p1}, Lb/v/c;->v0(Lc/d/b/a/e/a/ct1;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string p2, "Error requesting application settings"

    invoke-static {p2, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
