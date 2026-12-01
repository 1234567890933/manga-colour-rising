.class public final Lc/d/b/a/e/a/b10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/z00<",
        "TAdT;>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "TAdT;>;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/hv0<",
            "TAdT;>;>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/b10;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/b10;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/t92;

    invoke-virtual {v0}, Lc/d/b/a/e/a/t92;->b()Ljava/util/Map;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/z00;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/z00;-><init>(Ljava/util/Map;)V

    return-object v1
.end method
