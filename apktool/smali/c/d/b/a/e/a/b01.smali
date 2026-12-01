.class public final Lc/d/b/a/e/a/b01;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/jv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/jv0<",
        "Lc/d/b/a/e/a/ue;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/f11;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/f11;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/b01;->a:Lc/d/b/a/e/a/f11;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lorg/json/JSONObject;)Lc/d/b/a/e/a/kv0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            ")",
            "Lc/d/b/a/e/a/kv0<",
            "Lc/d/b/a/e/a/ue;",
            "Lc/d/b/a/e/a/ex0;",
            ">;"
        }
    .end annotation

    iget-object p2, p0, Lc/d/b/a/e/a/b01;->a:Lc/d/b/a/e/a/f11;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/f11;->a(Ljava/lang/String;)Lc/d/b/a/e/a/ue;

    move-result-object p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/ex0;

    invoke-direct {v0}, Lc/d/b/a/e/a/ex0;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/kv0;

    invoke-direct {v1, p2, v0, p1}, Lc/d/b/a/e/a/kv0;-><init>(Ljava/lang/Object;Lc/d/b/a/e/a/a60;Ljava/lang/String;)V

    return-object v1
.end method
