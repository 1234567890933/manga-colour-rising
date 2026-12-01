.class public final synthetic Lc/d/b/a/e/a/cs;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/es;

.field public final c:Ljava/util/Map;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/es;Ljava/util/Map;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cs;->b:Lc/d/b/a/e/a/es;

    iput-object p2, p0, Lc/d/b/a/e/a/cs;->c:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/cs;->b:Lc/d/b/a/e/a/es;

    iget-object v1, p0, Lc/d/b/a/e/a/cs;->c:Ljava/util/Map;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/es;->b:Lc/d/b/a/e/a/so;

    const-string v2, "pubVideoCmd"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method
