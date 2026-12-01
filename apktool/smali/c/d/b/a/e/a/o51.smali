.class public final Lc/d/b/a/e/a/o51;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/j51<",
        "Lc/d/b/a/e/a/d51;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c51;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/c51;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o51;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/o51;->b:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/o51;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/e51;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v2, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/e51;->b:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/gt;

    invoke-virtual {v0}, Lc/d/b/a/e/a/gt;->b()Landroid/content/Context;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/c51;

    invoke-direct {v2, v1, v0}, Lc/d/b/a/e/a/c51;-><init>(Lc/d/b/a/e/a/dt1;Landroid/content/Context;)V

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/o51;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/b/k/b;

    new-instance v1, Lc/d/b/a/e/a/j51;

    const-wide/16 v3, 0x2710

    invoke-direct {v1, v2, v3, v4, v0}, Lc/d/b/a/e/a/j51;-><init>(Lc/d/b/a/e/a/o81;JLc/d/b/a/b/k/b;)V

    return-object v1
.end method
