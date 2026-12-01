.class public final Lc/d/b/a/e/a/f50;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/d50;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c50;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/w40;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c50;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/w40;",
            ">;>;>;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/f50;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/f50;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/f50;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/e50;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/e50;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/u92;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u92;->b()Ljava/util/Set;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/c50;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/c50;-><init>(Ljava/util/Set;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/f50;->b:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/u92;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u92;->b()Ljava/util/Set;

    move-result-object v0

    sget-object v2, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v3, "Cannot return null from a non-@Nullable @Provides method"

    .line 3
    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v3, Lc/d/b/a/e/a/d50;

    invoke-direct {v3, v1, v0, v2}, Lc/d/b/a/e/a/d50;-><init>(Lc/d/b/a/e/a/c50;Ljava/util/Set;Ljava/util/concurrent/Executor;)V

    return-object v3
.end method
