.class public final Lc/d/b/a/e/a/gz;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/c60;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/fz;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/e60;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fz;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/fz;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/e60;",
            ">;>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gz;->a:Lc/d/b/a/e/a/fz;

    iput-object p2, p0, Lc/d/b/a/e/a/gz;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/gz;->a:Lc/d/b/a/e/a/fz;

    iget-object v1, p0, Lc/d/b/a/e/a/gz;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/u92;

    invoke-virtual {v1}, Lc/d/b/a/e/a/u92;->b()Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/fz;->a(Ljava/util/Set;)Lc/d/b/a/e/a/c60;

    move-result-object v0

    return-object v0
.end method
