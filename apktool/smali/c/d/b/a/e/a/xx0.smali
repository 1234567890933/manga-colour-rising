.class public final synthetic Lc/d/b/a/e/a/xx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/cy0;

.field public final b:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xx0;->a:Lc/d/b/a/e/a/cy0;

    iput-object p2, p0, Lc/d/b/a/e/a/xx0;->b:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/xx0;->a:Lc/d/b/a/e/a/cy0;

    iget-object v1, p0, Lc/d/b/a/e/a/xx0;->b:Lc/d/b/a/e/a/wf1;

    check-cast p1, Lc/d/b/a/e/a/ej0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const/4 v3, 0x1

    const-string v4, "isNonagon"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sget-object v4, Lc/d/b/a/e/a/w2;->W4:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-static {}, Lb/v/c;->G()Z

    move-result v4

    if-eqz v4, :cond_0

    const-string v4, "skipDeepLinkValidation"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    iget-object v1, v1, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v1, v1, Lc/d/b/a/e/a/bg1;->c:Lorg/json/JSONObject;

    const-string v4, "response"

    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "sdk_params"

    invoke-virtual {v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "google.afma.nativeAds.preProcessJson"

    invoke-virtual {p1, v1, v3}, Lc/d/b/a/e/a/ej0;->a(Ljava/lang/String;Lorg/json/JSONObject;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/zx0;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/e/a/zx0;-><init>(Lc/d/b/a/e/a/cy0;Lc/d/b/a/e/a/ej0;)V

    iget-object p1, v0, Lc/d/b/a/e/a/cy0;->b:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
