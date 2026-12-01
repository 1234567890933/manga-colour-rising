.class public final synthetic Lc/d/b/a/e/a/oh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ai0;

.field public final b:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ai0;Lorg/json/JSONObject;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/oh0;->a:Lc/d/b/a/e/a/ai0;

    iput-object p2, p0, Lc/d/b/a/e/a/oh0;->b:Lorg/json/JSONObject;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/oh0;->a:Lc/d/b/a/e/a/ai0;

    iget-object v1, p0, Lc/d/b/a/e/a/oh0;->b:Lorg/json/JSONObject;

    check-cast p1, Lc/d/b/a/e/a/ir;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v2, Lc/d/b/a/e/a/cn;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cn;-><init>(Ljava/lang/Object;)V

    .line 3
    iget-object v3, v0, Lc/d/b/a/e/a/ai0;->a:Lc/d/b/a/e/a/mg1;

    iget-object v3, v3, Lc/d/b/a/e/a/mg1;->b:Lc/d/b/a/e/a/v9;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    .line 4
    new-instance v3, Lc/d/b/a/e/a/ws;

    const/4 v5, 0x5

    invoke-direct {v3, v5, v4, v4}, Lc/d/b/a/e/a/ws;-><init>(III)V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v3, Lc/d/b/a/e/a/ws;

    const/4 v5, 0x4

    invoke-direct {v3, v5, v4, v4}, Lc/d/b/a/e/a/ws;-><init>(III)V

    .line 6
    :goto_0
    invoke-interface {p1, v3}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/th0;

    invoke-direct {v4, v0, p1, v2}, Lc/d/b/a/e/a/th0;-><init>(Lc/d/b/a/e/a/ai0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/cn;)V

    check-cast v3, Lc/d/b/a/e/a/pr;

    .line 7
    iput-object v4, v3, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    const-string v0, "google.afma.nativeAds.renderVideo"

    .line 8
    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/qa;->t(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-object v2
.end method
