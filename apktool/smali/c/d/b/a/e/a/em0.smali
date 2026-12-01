.class public final Lc/d/b/a/e/a/em0;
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
        "Lc/d/b/a/e/a/ck1;",
        ">;>;>;"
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

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Lc/d/b/a/e/a/vj1;",
            "Lc/d/b/a/e/a/gm0;",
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
            "Ljava/lang/String;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/Context;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Ljava/util/Map<",
            "Lc/d/b/a/e/a/vj1;",
            "Lc/d/b/a/e/a/gm0;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/em0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/em0;->b:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/em0;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/em0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/qa1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/qa1;->a:Lc/d/b/a/e/a/na1;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/na1;->a:Lc/d/b/a/e/a/xh;

    iget-object v0, v0, Lc/d/b/a/e/a/xh;->i:Ljava/lang/String;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 3
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iget-object v2, p0, Lc/d/b/a/e/a/em0;->b:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/gt;

    invoke-virtual {v2}, Lc/d/b/a/e/a/gt;->b()Landroid/content/Context;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    .line 5
    invoke-static {v3, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v4, p0, Lc/d/b/a/e/a/em0;->c:Lc/d/b/a/e/a/w92;

    check-cast v4, Lc/d/b/a/e/a/t92;

    invoke-virtual {v4}, Lc/d/b/a/e/a/t92;->b()Ljava/util/Map;

    move-result-object v4

    sget-object v5, Lc/d/b/a/e/a/w2;->I2:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v6, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_0

    new-instance v5, Lc/d/b/a/e/a/yn2;

    new-instance v6, Lc/d/b/a/e/a/co2;

    invoke-direct {v6, v2}, Lc/d/b/a/e/a/co2;-><init>(Landroid/content/Context;)V

    invoke-direct {v5, v6}, Lc/d/b/a/e/a/yn2;-><init>(Lc/d/b/a/e/a/co2;)V

    new-instance v2, Lc/d/b/a/e/a/fm0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/fm0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/yn2;->b(Lc/d/b/a/e/a/xn2;)V

    new-instance v0, Lc/d/b/a/e/a/hm0;

    invoke-direct {v0, v5, v4}, Lc/d/b/a/e/a/hm0;-><init>(Lc/d/b/a/e/a/yn2;Ljava/util/Map;)V

    new-instance v2, Lc/d/b/a/e/a/la0;

    invoke-direct {v2, v0, v3}, Lc/d/b/a/e/a/la0;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-static {v2}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v0

    .line 9
    :goto_0
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
