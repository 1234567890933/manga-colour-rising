.class public final Lc/d/b/a/e/a/t7;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->X()Lc/d/b/a/e/a/z4;

    move-result-object p2

    const-string v0, "nativeAdViewSignalsReady"

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lc/d/b/a/e/a/z4;->b()Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void

    :cond_0
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/fa;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method
