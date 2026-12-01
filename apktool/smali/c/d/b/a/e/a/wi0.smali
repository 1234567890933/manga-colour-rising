.class public final Lc/d/b/a/e/a/wi0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/Map;


# direct methods
.method public constructor <init>(Ljava/util/Map;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/wi0;->a:Ljava/util/Map;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/wi0;->a:Ljava/util/Map;

    const-string v1, "sendMessageToNativeJs"

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method
