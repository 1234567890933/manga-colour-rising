.class public final Lc/d/b/a/e/a/xr1;
.super Lc/d/b/a/e/a/yr1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        "O:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/yr1<",
        "TI;TO;",
        "Lc/d/b/a/e/a/tp1<",
        "-TI;+TO;>;TO;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "+TI;>;",
            "Lc/d/b/a/e/a/tp1<",
            "-TI;+TO;>;)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/a/yr1;-><init>(Lc/d/b/a/e/a/ct1;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final y(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TO;)V"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ur1;->k(Ljava/lang/Object;)Z

    return-void
.end method

.method public final bridge synthetic z(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation

    check-cast p1, Lc/d/b/a/e/a/tp1;

    invoke-interface {p1, p2}, Lc/d/b/a/e/a/tp1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
