.class public final Lc/d/b/a/e/a/h90;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Ljava/util/Set<",
        "Lc/d/b/a/e/a/la0<",
        "Lc/d/b/a/e/a/p60;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/s80;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/s80;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h90;->a:Lc/d/b/a/e/a/s80;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/h90;->a:Lc/d/b/a/e/a/s80;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/s80;->d:Ljava/util/Set;

    return-object v0
.end method
