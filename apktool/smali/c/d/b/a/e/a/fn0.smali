.class public final Lc/d/b/a/e/a/fn0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/cn0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/sm;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uk1;",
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
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/sm;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/uk1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wk1;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/fn0;->a:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/fn0;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/fn0;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/sm;

    iget-object v2, p0, Lc/d/b/a/e/a/fn0;->b:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/vk1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/vk1;->b()Lc/d/b/a/e/a/uk1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/wk1;

    invoke-direct {v3}, Lc/d/b/a/e/a/wk1;-><init>()V

    new-instance v4, Lc/d/b/a/e/a/cn0;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/cn0;-><init>(Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/sm;Lc/d/b/a/e/a/uk1;Lc/d/b/a/e/a/wk1;)V

    return-object v4
.end method
