.class public final Lc/d/b/a/e/a/yg0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/xg0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dt1;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/hh0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mh0;",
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
            "Lc/d/b/a/e/a/dt1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/hh0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mh0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yg0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/yg0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/yg0;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/yg0;->b()Lc/d/b/a/e/a/xg0;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lc/d/b/a/e/a/xg0;
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/yg0;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/ih0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ih0;->b()Lc/d/b/a/e/a/hh0;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/yg0;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/nh0;

    .line 3
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v2, Lc/d/b/a/e/a/nh0;->b:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/ih0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ih0;->b()Lc/d/b/a/e/a/hh0;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/mh0;

    invoke-direct {v3, v0, v2}, Lc/d/b/a/e/a/mh0;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/hh0;)V

    .line 4
    new-instance v2, Lc/d/b/a/e/a/xg0;

    invoke-direct {v2, v0, v1, v3}, Lc/d/b/a/e/a/xg0;-><init>(Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/hh0;Lc/d/b/a/e/a/mh0;)V

    return-object v2
.end method
