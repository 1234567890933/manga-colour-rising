.class public Lc/d/b/a/e/a/pm1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Lc/d/b/a/e/a/kn1;

.field public b:J

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/pm1;->b:J

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/pm1;->c:I

    .line 2
    new-instance v0, Lc/d/b/a/e/a/kn1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/kn1;-><init>(Landroid/webkit/WebView;)V

    iput-object v0, p0, Lc/d/b/a/e/a/pm1;->a:Lc/d/b/a/e/a/kn1;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    return-void
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pm1;->a:Lc/d/b/a/e/a/kn1;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    return-void
.end method

.method public final c()Landroid/webkit/WebView;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pm1;->a:Lc/d/b/a/e/a/kn1;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/webkit/WebView;

    return-object v0
.end method

.method public d(Lc/d/b/a/e/a/ql1;Lc/d/b/a/e/a/ol1;)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lc/d/b/a/e/a/pm1;->e(Lc/d/b/a/e/a/ql1;Lc/d/b/a/e/a/ol1;Lorg/json/JSONObject;)V

    return-void
.end method

.method public final e(Lc/d/b/a/e/a/ql1;Lc/d/b/a/e/a/ol1;Lorg/json/JSONObject;)V
    .locals 9

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    .line 2
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "environment"

    const-string v2, "app"

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 3
    iget-object v1, p2, Lc/d/b/a/e/a/ol1;->g:Lc/d/b/a/e/a/pl1;

    const-string v3, "adSessionType"

    .line 4
    invoke-static {v0, v3, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    new-instance v7, Ljava/lang/StringBuilder;

    const/4 v8, 0x2

    add-int/2addr v5, v8

    add-int/2addr v5, v6

    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v5, "; "

    invoke-static {v7, v3, v5, v4}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "deviceType"

    invoke-static {v1, v4, v3}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v3}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "osVersion"

    invoke-static {v1, v4, v3}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "os"

    const-string v4, "Android"

    invoke-static {v1, v3, v4}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "deviceInfo"

    invoke-static {v0, v3, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    const-string v3, "clid"

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    const-string v3, "vlid"

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    const-string v3, "supports"

    invoke-static {v0, v3, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 5
    iget-object v3, p2, Lc/d/b/a/e/a/ol1;->a:Lc/d/b/a/e/a/vl1;

    .line 6
    iget-object v3, v3, Lc/d/b/a/e/a/vl1;->a:Ljava/lang/String;

    const-string v4, "partnerName"

    .line 7
    invoke-static {v1, v4, v3}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 8
    iget-object v3, p2, Lc/d/b/a/e/a/ol1;->a:Lc/d/b/a/e/a/vl1;

    .line 9
    iget-object v3, v3, Lc/d/b/a/e/a/vl1;->b:Ljava/lang/String;

    const-string v4, "partnerVersion"

    .line 10
    invoke-static {v1, v4, v3}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "omidNativeInfo"

    invoke-static {v0, v3, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "libraryVersion"

    const-string v4, "1.3.3-google_20200416"

    invoke-static {v1, v3, v4}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Lc/d/b/a/e/a/fm1;->b:Lc/d/b/a/e/a/fm1;

    .line 11
    iget-object v3, v3, Lc/d/b/a/e/a/fm1;->a:Landroid/content/Context;

    .line 12
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "appId"

    invoke-static {v1, v4, v3}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v2, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    iget-object v1, p2, Lc/d/b/a/e/a/ol1;->f:Ljava/lang/String;

    if-eqz v1, :cond_0

    const-string v2, "contentUrl"

    .line 14
    invoke-static {v0, v2, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    :cond_0
    iget-object v1, p2, Lc/d/b/a/e/a/ol1;->e:Ljava/lang/String;

    const-string v2, "customReferenceData"

    .line 16
    invoke-static {v0, v2, v1}, Lc/d/b/a/e/a/tm1;->b(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 17
    iget-object p2, p2, Lc/d/b/a/e/a/ol1;->c:Ljava/util/List;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    .line 18
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object p2

    const/4 v2, 0x4

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 p1, 0x1

    aput-object v0, v2, p1

    aput-object v1, v2, v8

    const/4 p1, 0x3

    aput-object p3, v2, p1

    const-string p1, "startSession"

    .line 19
    invoke-static {p2, p1, v2}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    .line 20
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/wl1;

    const/4 p1, 0x0

    throw p1
.end method

.method public final f(F)V
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/a/pm1;->c()Landroid/webkit/WebView;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const-string p1, "setDeviceVolume"

    invoke-static {v0, p1, v1}, Lc/d/b/a/e/a/hm1;->a(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
