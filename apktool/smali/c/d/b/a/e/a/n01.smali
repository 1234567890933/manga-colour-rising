.class public final Lc/d/b/a/e/a/n01;
.super Lc/d/b/a/e/a/fz;
.source ""


# direct methods
.method public constructor <init>(Landroid/view/View;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0, p2, p3}, Lc/d/b/a/e/a/fz;-><init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Set;)Lc/d/b/a/e/a/c60;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/e60;",
            ">;>;)",
            "Lc/d/b/a/e/a/c60;"
        }
    .end annotation

    new-instance p1, Lc/d/b/a/e/a/c60;

    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v0

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/c60;-><init>(Ljava/util/Set;)V

    return-object p1
.end method
