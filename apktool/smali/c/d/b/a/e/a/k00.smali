.class public final Lc/d/b/a/e/a/k00;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/g00;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/w00;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/u6;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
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
            "Lc/d/b/a/e/a/w00;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/u6;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/lang/Runnable;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k00;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/k00;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/k00;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/k00;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/k00;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/q20;

    invoke-virtual {v0}, Lc/d/b/a/e/a/q20;->b()Lc/d/b/a/e/a/w00;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/k00;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/j00;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/j00;->a:Lc/d/b/a/e/a/h00;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/h00;->a:Lc/d/b/a/e/a/u6;

    const-string v2, "Cannot return null from a non-@Nullable @Provides method"

    .line 3
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iget-object v2, p0, Lc/d/b/a/e/a/k00;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/i00;

    .line 5
    iget-object v2, v2, Lc/d/b/a/e/a/i00;->a:Lc/d/b/a/e/a/h00;

    .line 6
    iget-object v2, v2, Lc/d/b/a/e/a/h00;->b:Ljava/lang/Runnable;

    .line 7
    iget-object v3, p0, Lc/d/b/a/e/a/k00;->d:Lc/d/b/a/e/a/w92;

    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/concurrent/Executor;

    new-instance v4, Lc/d/b/a/e/a/g00;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/g00;-><init>(Lc/d/b/a/e/a/w00;Lc/d/b/a/e/a/u6;Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v4
.end method
