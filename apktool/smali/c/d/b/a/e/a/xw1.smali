.class public final Lc/d/b/a/e/a/xw1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/hu1;",
        "Lc/d/b/a/e/a/jx1;",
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
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/jx1;

    new-instance v0, Lc/d/b/a/e/a/s22;

    new-instance v1, Lc/d/b/a/e/a/p22;

    invoke-virtual {p1}, Lc/d/b/a/e/a/jx1;->w()Lc/d/b/a/e/a/x32;

    move-result-object v2

    invoke-virtual {v2}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/p22;-><init>([B)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/jx1;->x()Lc/d/b/a/e/a/nx1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/nx1;->v()I

    move-result p1

    invoke-direct {v0, v1, p1}, Lc/d/b/a/e/a/s22;-><init>(Lc/d/b/a/e/a/gx1;I)V

    return-object v0
.end method
