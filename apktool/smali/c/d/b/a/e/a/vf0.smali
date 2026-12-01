.class public final Lc/d/b/a/e/a/vf0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/uf0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/hk0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ej0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ux;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/se0;",
            ">;"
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
            "Lc/d/b/a/e/a/hk0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ej0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ux;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/se0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vf0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/vf0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/vf0;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/vf0;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/vf0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/hk0;

    iget-object v1, p0, Lc/d/b/a/e/a/vf0;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/qd0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/qd0;->b()Lc/d/b/a/e/a/ej0;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/vf0;->c:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ux;

    iget-object v3, p0, Lc/d/b/a/e/a/vf0;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/pd0;

    .line 1
    iget-object v3, v3, Lc/d/b/a/e/a/pd0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/jd0;

    const-string v4, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v3, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v4, Lc/d/b/a/e/a/uf0;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/uf0;-><init>(Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/ej0;Lc/d/b/a/e/a/ux;Lc/d/b/a/e/a/se0;)V

    return-object v4
.end method
