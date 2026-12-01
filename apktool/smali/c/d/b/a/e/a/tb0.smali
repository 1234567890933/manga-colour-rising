.class public final Lc/d/b/a/e/a/tb0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Ljava/util/Set<",
        "Lc/d/b/a/e/a/la0<",
        "Lc/d/b/a/e/a/r40;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/lb0;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/r30;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lb0;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/lb0;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/r30;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tb0;->a:Lc/d/b/a/e/a/lb0;

    iput-object p2, p0, Lc/d/b/a/e/a/tb0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/tb0;->a:Lc/d/b/a/e/a/lb0;

    iget-object v1, p0, Lc/d/b/a/e/a/tb0;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/r30;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/lb0;->a(Lc/d/b/a/e/a/r30;)Ljava/util/Set;

    move-result-object v0

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
