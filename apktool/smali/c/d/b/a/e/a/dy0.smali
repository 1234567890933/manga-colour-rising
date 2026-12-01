.class public final Lc/d/b/a/e/a/dy0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/cy0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/zc0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/xg0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ah1<",
            "Lc/d/b/a/e/a/ej0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/zc0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/dt1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/xg0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ah1<",
            "Lc/d/b/a/e/a/ej0;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dy0;->a:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/dy0;->b:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/dy0;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/dy0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/zc0;

    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v2, "Cannot return null from a non-@Nullable @Provides method"

    .line 1
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/dy0;->b:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/yg0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/yg0;->b()Lc/d/b/a/e/a/xg0;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/dy0;->c:Lc/d/b/a/e/a/w92;

    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ah1;

    new-instance v4, Lc/d/b/a/e/a/cy0;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/cy0;-><init>(Lc/d/b/a/e/a/zc0;Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/xg0;Lc/d/b/a/e/a/ah1;)V

    return-object v4
.end method
