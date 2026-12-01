.class public final Lc/d/b/a/e/a/o92;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;)V"
        }
    .end annotation

    check-cast p0, Lc/d/b/a/e/a/o92;

    iget-object v0, p0, Lc/d/b/a/e/a/o92;->a:Lc/d/b/a/e/a/w92;

    if-nez v0, :cond_0

    iput-object p1, p0, Lc/d/b/a/e/a/o92;->a:Lc/d/b/a/e/a/w92;

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/o92;->a:Lc/d/b/a/e/a/w92;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method
