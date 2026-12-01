.class public final synthetic Lc/d/b/a/a/z/a/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/a/z/a/r;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/z/a/r;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/z/a/f;->a:Lc/d/b/a/a/z/a/r;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/a/z/a/f;->a:Lc/d/b/a/a/z/a/r;

    check-cast p1, Ljava/util/ArrayList;

    const-string v1, "google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"

    .line 1
    invoke-virtual {v0, v1}, Lc/d/b/a/a/z/a/r;->E3(Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/a/z/a/i;

    invoke-direct {v2, v0, p1}, Lc/d/b/a/a/z/a/i;-><init>(Lc/d/b/a/a/z/a/r;Ljava/util/List;)V

    iget-object p1, v0, Lc/d/b/a/a/z/a/r;->h:Lc/d/b/a/e/a/dt1;

    invoke-static {v1, v2, p1}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
