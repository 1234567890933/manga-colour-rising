.class public final Lc/d/b/a/e/a/gr1;
.super Lc/d/b/a/e/a/ir1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        "X:",
        "Ljava/lang/Throwable;",
        ">",
        "Lc/d/b/a/e/a/ir1<",
        "TV;TX;",
        "Lc/d/b/a/e/a/is1<",
        "-TX;+TV;>;",
        "Lc/d/b/a/e/a/ct1<",
        "+TV;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Lc/d/b/a/e/a/is1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "+TV;>;",
            "Ljava/lang/Class<",
            "TX;>;",
            "Lc/d/b/a/e/a/is1<",
            "-TX;+TV;>;)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2, p3}, Lc/d/b/a/e/a/ir1;-><init>(Lc/d/b/a/e/a/ct1;Ljava/lang/Class;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic y(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/ct1;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ur1;->m(Lc/d/b/a/e/a/ct1;)Z

    return-void
.end method

.method public final bridge synthetic z(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/is1;

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/is1;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p2

    const-string v0, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s"

    invoke-static {p2, v0, p1}, Lc/d/b/a/e/a/wh1;->O0(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method
