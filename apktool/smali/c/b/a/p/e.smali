.class public Lc/b/a/p/e;
.super Lc/b/a/p/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/b/a/p/a<",
        "Lc/b/a/p/e;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/b/a/p/a;-><init>()V

    return-void
.end method

.method public static p(Lc/b/a/l/u/k;)Lc/b/a/p/e;
    .locals 1

    new-instance v0, Lc/b/a/p/e;

    invoke-direct {v0}, Lc/b/a/p/e;-><init>()V

    invoke-virtual {v0, p0}, Lc/b/a/p/a;->d(Lc/b/a/l/u/k;)Lc/b/a/p/a;

    move-result-object p0

    check-cast p0, Lc/b/a/p/e;

    return-object p0
.end method
