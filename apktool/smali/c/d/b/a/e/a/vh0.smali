.class public final synthetic Lc/d/b/a/e/a/vh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vh0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/vh0;->b:Lc/d/b/a/e/a/ir;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iget-boolean p1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    const/4 v2, 0x1

    if-eq v2, p1, :cond_0

    const-string p1, "0"

    goto :goto_0

    :cond_0
    const-string p1, "1"

    :goto_0
    const-string v2, "isVisible"

    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "onAdVisibilityChanged"

    invoke-interface {v0, p1, v1}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method
