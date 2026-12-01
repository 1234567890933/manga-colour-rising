.class public final Lc/d/b/a/e/a/fa1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/da1;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/lang/String;",
            ">;"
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
            "Lc/d/b/a/e/a/rl;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dt1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/fa1;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lc/d/b/a/e/a/rl;

    invoke-direct {v0}, Lc/d/b/a/e/a/rl;-><init>()V

    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v2, "Cannot return null from a non-@Nullable @Provides method"

    .line 1
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/fa1;->a:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/oa1;

    .line 3
    iget-object v3, v3, Lc/d/b/a/e/a/oa1;->a:Lc/d/b/a/e/a/na1;

    .line 4
    iget-object v3, v3, Lc/d/b/a/e/a/na1;->a:Lc/d/b/a/e/a/xh;

    iget-object v3, v3, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 5
    invoke-static {v3, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v2, Lc/d/b/a/e/a/da1;

    invoke-direct {v2, v0, v1, v3}, Lc/d/b/a/e/a/da1;-><init>(Lc/d/b/a/e/a/rl;Lc/d/b/a/e/a/dt1;Ljava/lang/String;)V

    return-object v2
.end method
