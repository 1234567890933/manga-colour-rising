.class public final Lc/d/b/a/e/a/tf;
.super Lc/d/b/a/e/a/uf;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/uf;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Lc/d/b/a/e/a/ir;

.field public final d:Landroid/content/Context;

.field public final e:Landroid/view/WindowManager;

.field public final f:Lc/d/b/a/e/a/h2;

.field public g:Landroid/util/DisplayMetrics;

.field public h:F

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;Landroid/content/Context;Lc/d/b/a/e/a/h2;)V
    .locals 1

    const-string v0, ""

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/uf;-><init>(Lc/d/b/a/e/a/ir;Ljava/lang/String;)V

    const/4 v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/tf;->i:I

    iput v0, p0, Lc/d/b/a/e/a/tf;->j:I

    iput v0, p0, Lc/d/b/a/e/a/tf;->l:I

    iput v0, p0, Lc/d/b/a/e/a/tf;->m:I

    iput v0, p0, Lc/d/b/a/e/a/tf;->n:I

    iput v0, p0, Lc/d/b/a/e/a/tf;->o:I

    iput-object p1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    iput-object p2, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/tf;->f:Lc/d/b/a/e/a/h2;

    const-string p1, "window"

    invoke-virtual {p2, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, p0, Lc/d/b/a/e/a/tf;->e:Landroid/view/WindowManager;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 9

    check-cast p1, Lc/d/b/a/e/a/ir;

    new-instance p1, Landroid/util/DisplayMetrics;

    invoke-direct {p1}, Landroid/util/DisplayMetrics;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    iget-object p1, p0, Lc/d/b/a/e/a/tf;->e:Landroid/view/WindowManager;

    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    invoke-virtual {p1, p2}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    iget-object p2, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    iput p2, p0, Lc/d/b/a/e/a/tf;->h:F

    invoke-virtual {p1}, Landroid/view/Display;->getRotation()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/tf;->k:I

    .line 1
    sget-object p1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    iget-object p2, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    iget v0, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v0, v0

    .line 3
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v0, p2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 4
    iput p2, p0, Lc/d/b/a/e/a/tf;->i:I

    .line 5
    iget-object p2, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 6
    iget-object p2, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    iget v0, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v0, v0

    .line 7
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v0, p2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 8
    iput p2, p0, Lc/d/b/a/e/a/tf;->j:I

    iget-object p2, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {p2}, Lc/d/b/a/e/a/ir;->h()Landroid/app/Activity;

    move-result-object p2

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 10
    invoke-static {p2}, Lc/d/b/a/a/v/b/g1;->o(Landroid/app/Activity;)[I

    move-result-object p2

    .line 11
    iget-object v2, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 12
    iget-object v2, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    aget v3, p2, v1

    invoke-static {v2, v3}, Lc/d/b/a/e/a/im;->i(Landroid/util/DisplayMetrics;I)I

    move-result v2

    iput v2, p0, Lc/d/b/a/e/a/tf;->l:I

    .line 13
    iget-object p1, p1, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 14
    iget-object p1, p0, Lc/d/b/a/e/a/tf;->g:Landroid/util/DisplayMetrics;

    aget p2, p2, v0

    invoke-static {p1, p2}, Lc/d/b/a/e/a/im;->i(Landroid/util/DisplayMetrics;I)I

    move-result p1

    goto :goto_1

    :cond_1
    :goto_0
    iget p1, p0, Lc/d/b/a/e/a/tf;->i:I

    iput p1, p0, Lc/d/b/a/e/a/tf;->l:I

    iget p1, p0, Lc/d/b/a/e/a/tf;->j:I

    :goto_1
    iput p1, p0, Lc/d/b/a/e/a/tf;->m:I

    iget-object p1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/ws;->d()Z

    move-result p1

    if-eqz p1, :cond_2

    iget p1, p0, Lc/d/b/a/e/a/tf;->i:I

    iput p1, p0, Lc/d/b/a/e/a/tf;->n:I

    iget p1, p0, Lc/d/b/a/e/a/tf;->j:I

    iput p1, p0, Lc/d/b/a/e/a/tf;->o:I

    goto :goto_2

    :cond_2
    iget-object p1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {p1, v1, v1}, Lc/d/b/a/e/a/ir;->measure(II)V

    :goto_2
    iget v3, p0, Lc/d/b/a/e/a/tf;->i:I

    iget v4, p0, Lc/d/b/a/e/a/tf;->j:I

    iget v5, p0, Lc/d/b/a/e/a/tf;->l:I

    iget v6, p0, Lc/d/b/a/e/a/tf;->m:I

    iget v7, p0, Lc/d/b/a/e/a/tf;->h:F

    iget v8, p0, Lc/d/b/a/e/a/tf;->k:I

    move-object v2, p0

    invoke-virtual/range {v2 .. v8}, Lc/d/b/a/e/a/uf;->e(IIIIFI)V

    iget-object p1, p0, Lc/d/b/a/e/a/tf;->f:Lc/d/b/a/e/a/h2;

    new-instance p2, Landroid/content/Intent;

    const-string v2, "android.intent.action.DIAL"

    invoke-direct {p2, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "tel:"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {p2, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/h2;->c(Landroid/content/Intent;)Z

    move-result p1

    iget-object p2, p0, Lc/d/b/a/e/a/tf;->f:Lc/d/b/a/e/a/h2;

    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.intent.action.VIEW"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "sms:"

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {p2, v2}, Lc/d/b/a/e/a/h2;->c(Landroid/content/Intent;)Z

    move-result p2

    iget-object v2, p0, Lc/d/b/a/e/a/tf;->f:Lc/d/b/a/e/a/h2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/h2;->b()Z

    move-result v2

    iget-object v3, p0, Lc/d/b/a/e/a/tf;->f:Lc/d/b/a/e/a/h2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/h2;->a()Z

    move-result v3

    iget-object v4, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    const-string v6, "sms"

    invoke-virtual {v5, v6, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p2

    const-string v5, "tel"

    invoke-virtual {p2, v5, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p1

    const-string p2, "calendar"

    invoke-virtual {p1, p2, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p1

    const-string p2, "storePicture"

    invoke-virtual {p1, p2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p1

    const-string p2, "inlineVideo"

    invoke-virtual {p1, p2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    const-string p2, "Error occurred while obtaining the MRAID capabilities."

    invoke-static {p2, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_3
    const-string p2, "onDeviceFeaturesReceived"

    invoke-interface {v4, p2, p1}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    const/4 p1, 0x2

    new-array p2, p1, [I

    iget-object v2, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v2, p2}, Lc/d/b/a/e/a/ir;->getLocationOnScreen([I)V

    .line 15
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 16
    iget-object v4, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    aget v1, p2, v1

    invoke-virtual {v3, v4, v1}, Lc/d/b/a/e/a/im;->a(Landroid/content/Context;I)I

    move-result v1

    .line 17
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 18
    iget-object v3, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    aget p2, p2, v0

    invoke-virtual {v2, v3, p2}, Lc/d/b/a/e/a/im;->a(Landroid/content/Context;I)I

    move-result p2

    invoke-virtual {p0, v1, p2}, Lc/d/b/a/e/a/tf;->f(II)V

    invoke-static {p1}, Lb/v/c;->A1(I)Z

    move-result p1

    if-eqz p1, :cond_3

    const-string p1, "Dispatching Ready Event."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->o()Lc/d/b/a/e/a/tm;

    move-result-object p1

    iget-object p1, p1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    .line 19
    :try_start_1
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    const-string v0, "js"

    invoke-virtual {p2, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    iget-object p2, p0, Lc/d/b/a/e/a/uf;->a:Lc/d/b/a/e/a/ir;

    const-string v0, "onReadyEventReceived"

    invoke-interface {p2, v0, p1}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :catch_1
    move-exception p1

    const-string p2, "Error occurred while dispatching ready Event."

    invoke-static {p2, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    return-void
.end method

.method public final f(II)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    instance-of v1, v0, Landroid/app/Activity;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    check-cast v0, Landroid/app/Activity;

    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->p(Landroid/app/Activity;)[I

    move-result-object v0

    aget v0, v0, v2

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iget-object v1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/ws;->d()Z

    move-result v1

    if-nez v1, :cond_6

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->getWidth()I

    move-result v1

    iget-object v3, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->getHeight()I

    move-result v3

    sget-object v4, Lc/d/b/a/e/a/w2;->J:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v6, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_4

    if-nez v1, :cond_3

    iget-object v1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v1

    iget v1, v1, Lc/d/b/a/e/a/ws;->c:I

    goto :goto_1

    :cond_2
    move v1, v2

    :cond_3
    :goto_1
    if-nez v3, :cond_4

    iget-object v3, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v3

    if-eqz v3, :cond_5

    iget-object v2, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v2

    iget v2, v2, Lc/d/b/a/e/a/ws;->b:I

    goto :goto_2

    :cond_4
    move v2, v3

    .line 5
    :cond_5
    :goto_2
    iget-object v3, v5, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 6
    iget-object v4, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    invoke-virtual {v3, v4, v1}, Lc/d/b/a/e/a/im;->a(Landroid/content/Context;I)I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/tf;->n:I

    .line 7
    iget-object v1, v5, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 8
    iget-object v3, p0, Lc/d/b/a/e/a/tf;->d:Landroid/content/Context;

    invoke-virtual {v1, v3, v2}, Lc/d/b/a/e/a/im;->a(Landroid/content/Context;I)I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/tf;->o:I

    :cond_6
    sub-int v0, p2, v0

    iget v1, p0, Lc/d/b/a/e/a/tf;->n:I

    iget v2, p0, Lc/d/b/a/e/a/tf;->o:I

    .line 9
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "x"

    invoke-virtual {v3, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "y"

    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v0

    const-string v3, "width"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "height"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/uf;->a:Lc/d/b/a/e/a/ir;

    const-string v2, "onDefaultPositionReceived"

    invoke-interface {v1, v2, v0}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    const-string v1, "Error occurred while dispatching default position."

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    :goto_3
    iget-object v0, p0, Lc/d/b/a/e/a/tf;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pr;

    .line 11
    iget-object v0, v0, Lc/d/b/a/e/a/pr;->t:Lc/d/b/a/e/a/of;

    if-eqz v0, :cond_7

    .line 12
    iput p1, v0, Lc/d/b/a/e/a/of;->e:I

    iput p2, v0, Lc/d/b/a/e/a/of;->f:I

    :cond_7
    return-void
.end method
