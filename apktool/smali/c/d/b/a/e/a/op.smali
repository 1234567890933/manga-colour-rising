.class public final synthetic Lc/d/b/a/e/a/op;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/so;

.field public final c:Ljava/util/Map;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/so;Ljava/util/Map;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/op;->b:Lc/d/b/a/e/a/so;

    iput-object p2, p0, Lc/d/b/a/e/a/op;->c:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/op;->b:Lc/d/b/a/e/a/so;

    iget-object v1, p0, Lc/d/b/a/e/a/op;->c:Ljava/util/Map;

    const-string v2, "onGcacheInfoEvent"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method
