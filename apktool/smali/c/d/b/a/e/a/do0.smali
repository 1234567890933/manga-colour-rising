.class public final Lc/d/b/a/e/a/do0;
.super Lc/d/b/a/e/a/f;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yn0;

.field public final synthetic c:Lc/d/b/a/e/a/eo0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eo0;Lc/d/b/a/e/a/yn0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    iput-object p2, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    invoke-direct {p0}, Lc/d/b/a/e/a/f;-><init>()V

    return-void
.end method


# virtual methods
.method public final L(I)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    .line 2
    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/e/a/yn0;->b(JI)V

    return-void
.end method

.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lc/d/b/a/e/a/xn0;

    const-string v4, "interstitial"

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 3
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string v1, "onAdClosed"

    .line 4
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final a0(Lc/d/b/a/e/a/xr2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    .line 2
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-virtual {v0, v1, v2, p1}, Lc/d/b/a/e/a/yn0;->b(JI)V

    return-void
.end method

.method public final c()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lc/d/b/a/e/a/xn0;

    const-string v4, "interstitial"

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 3
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string v1, "onAdLoaded"

    .line 4
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final f()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    const-string v3, "interstitial"

    .line 2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "onAdClicked"

    iget-object v0, v0, Lc/d/b/a/e/a/yn0;->a:Lc/d/b/a/e/a/x8;

    .line 3
    sget-object v4, Lc/d/b/a/e/a/w2;->y5:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v6, "objectId"

    invoke-virtual {v5, v6, v1}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "eventCategory"

    invoke-virtual {v5, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "event"

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "errorCode"

    const/4 v2, 0x0

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "rewardType"

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "rewardAmount"

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v1, "Could not convert parameters to JSON."

    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x10

    add-int/2addr v2, v3

    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "(\"h5adsEvent\","

    const-string v3, ");"

    invoke-static {v5, v4, v2, v1, v3}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/x8;->t(Ljava/lang/String;)V

    return-void
.end method

.method public final g()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/do0;->b:Lc/d/b/a/e/a/yn0;

    iget-object v1, p0, Lc/d/b/a/e/a/do0;->c:Lc/d/b/a/e/a/eo0;

    .line 1
    iget-wide v1, v1, Lc/d/b/a/e/a/eo0;->a:J

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lc/d/b/a/e/a/xn0;

    const-string v4, "interstitial"

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 3
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string v1, "onAdOpened"

    .line 4
    iput-object v1, v3, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final i()V
    .locals 0

    return-void
.end method
