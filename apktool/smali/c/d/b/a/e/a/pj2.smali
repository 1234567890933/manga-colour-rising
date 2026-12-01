.class public final Lc/d/b/a/e/a/pj2;
.super Lc/d/b/a/e/a/oj2;
.source ""


# direct methods
.method public constructor <init>(ILjava/util/Map;Lc/d/b/a/e/a/lj2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Lc/d/b/a/e/a/lj2;",
            ")V"
        }
    .end annotation

    const/16 p2, 0x1a

    const-string v0, "Response code: "

    invoke-static {p2, v0, p1}, Lc/a/a/a/a;->o(ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p3}, Lc/d/b/a/e/a/oj2;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/lj2;)V

    return-void
.end method
