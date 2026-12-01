.class public final Lc/d/b/a/e/a/t80;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/t40;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/s80;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/u40;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/s80;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s80;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/u40;",
            ">;>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/t80;->a:Lc/d/b/a/e/a/s80;

    iput-object p2, p0, Lc/d/b/a/e/a/t80;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/t80;->a:Lc/d/b/a/e/a/s80;

    iget-object v1, p0, Lc/d/b/a/e/a/t80;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/u92;

    invoke-virtual {v1}, Lc/d/b/a/e/a/u92;->b()Ljava/util/Set;

    move-result-object v1

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/a/s80;->o:Lc/d/b/a/e/a/t40;

    if-nez v2, :cond_0

    new-instance v2, Lc/d/b/a/e/a/t40;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/t40;-><init>(Ljava/util/Set;)V

    iput-object v2, v0, Lc/d/b/a/e/a/s80;->o:Lc/d/b/a/e/a/t40;

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/s80;->o:Lc/d/b/a/e/a/t40;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
