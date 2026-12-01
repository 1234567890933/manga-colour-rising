.class public final Lc/d/b/a/e/a/fd0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/a10<",
        "Lc/d/b/a/e/a/yy;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ct;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c40;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/s80;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uc0;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/e70;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ct;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c40;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/s80;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uc0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/e70;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/fd0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/fd0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/fd0;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/fd0;->d:Lc/d/b/a/e/a/w92;

    iput-object p5, p0, Lc/d/b/a/e/a/fd0;->e:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/fd0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ct;

    iget-object v1, p0, Lc/d/b/a/e/a/fd0;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/j40;

    invoke-virtual {v1}, Lc/d/b/a/e/a/j40;->b()Lc/d/b/a/e/a/c40;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/fd0;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/k90;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/k90;->a:Lc/d/b/a/e/a/s80;

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/fd0;->d:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/wc0;

    .line 3
    iget-object v3, v3, Lc/d/b/a/e/a/wc0;->a:Lc/d/b/a/e/a/uc0;

    .line 4
    iget-object v4, p0, Lc/d/b/a/e/a/fd0;->e:Lc/d/b/a/e/a/w92;

    check-cast v4, Lc/d/b/a/e/a/xy;

    invoke-virtual {v4}, Lc/d/b/a/e/a/xy;->b()Lc/d/b/a/e/a/e70;

    move-result-object v4

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->l()Lc/d/b/a/e/a/mu;

    move-result-object v0

    .line 5
    new-instance v5, Lc/d/b/a/e/a/d40;

    invoke-direct {v5, v1}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 6
    iput-object v5, v0, Lc/d/b/a/e/a/mu;->b:Lc/d/b/a/e/a/d40;

    .line 7
    iput-object v2, v0, Lc/d/b/a/e/a/mu;->a:Lc/d/b/a/e/a/s80;

    .line 8
    iput-object v3, v0, Lc/d/b/a/e/a/mu;->f:Lc/d/b/a/e/a/uc0;

    .line 9
    new-instance v1, Lc/d/b/a/e/a/v01;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/v01;-><init>(Lc/d/b/a/e/a/o3;)V

    .line 10
    iput-object v1, v0, Lc/d/b/a/e/a/mu;->c:Lc/d/b/a/e/a/v01;

    .line 11
    new-instance v1, Lc/d/b/a/e/a/q00;

    invoke-direct {v1, v4}, Lc/d/b/a/e/a/q00;-><init>(Lc/d/b/a/e/a/e70;)V

    .line 12
    iput-object v1, v0, Lc/d/b/a/e/a/mu;->d:Lc/d/b/a/e/a/q00;

    .line 13
    new-instance v1, Lc/d/b/a/e/a/vy;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/vy;-><init>(Landroid/view/ViewGroup;)V

    .line 14
    iput-object v1, v0, Lc/d/b/a/e/a/mu;->e:Lc/d/b/a/e/a/vy;

    .line 15
    invoke-virtual {v0}, Lc/d/b/a/e/a/mu;->e()Lc/d/b/a/e/a/vz;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pu;

    .line 16
    iget-object v0, v0, Lc/d/b/a/e/a/pu;->y1:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/a10;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 17
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
