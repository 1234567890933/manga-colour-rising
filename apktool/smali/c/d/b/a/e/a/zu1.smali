.class public final Lc/d/b/a/e/a/zu1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/st1;",
        "Lc/d/b/a/e/a/rx1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/cu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lc/d/b/a/e/a/rx1;

    new-instance v0, Lc/d/b/a/e/a/e22;

    new-instance v1, Lc/d/b/a/e/a/ev1;

    invoke-direct {v1}, Lc/d/b/a/e/a/ev1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->w()Lc/d/b/a/e/a/wx1;

    move-result-object v2

    const-class v3, Lc/d/b/a/e/a/o22;

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/du1;->e(Lc/d/b/a/e/a/b62;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o22;

    new-instance v2, Lc/d/b/a/e/a/cx1;

    invoke-direct {v2}, Lc/d/b/a/e/a/cx1;-><init>()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->x()Lc/d/b/a/e/a/xz1;

    move-result-object v3

    const-class v4, Lc/d/b/a/e/a/hu1;

    invoke-virtual {v2, v3, v4}, Lc/d/b/a/e/a/du1;->e(Lc/d/b/a/e/a/b62;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/hu1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/rx1;->x()Lc/d/b/a/e/a/xz1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/xz1;->w()Lc/d/b/a/e/a/c02;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/c02;->w()I

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/e22;-><init>(Lc/d/b/a/e/a/o22;Lc/d/b/a/e/a/hu1;)V

    return-object v0
.end method
