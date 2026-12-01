.class public Lc/d/b/a/e/a/qs1;
.super Lc/d/b/a/e/a/ur1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/qs1<",
        "TV;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lc/d/b/a/e/a/ur1;-><init>()V

    return-void
.end method

.method public static x(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/qs1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/ct1<",
            "TV;>;)",
            "Lc/d/b/a/e/a/qs1<",
            "TV;>;"
        }
    .end annotation

    instance-of v0, p0, Lc/d/b/a/e/a/qs1;

    if-eqz v0, :cond_0

    check-cast p0, Lc/d/b/a/e/a/qs1;

    goto :goto_0

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/rs1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/rs1;-><init>(Lc/d/b/a/e/a/ct1;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method
