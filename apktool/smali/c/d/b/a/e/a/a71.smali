.class public final Lc/d/b/a/e/a/a71;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/x61;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/pm/PackageInfo;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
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
            "Lc/d/b/a/e/a/dt1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mg1;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Landroid/content/pm/PackageInfo;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/a/v/b/v0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/a71;->a:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/a71;->b:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/a71;->c:Lc/d/b/a/e/a/w92;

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
    iget-object v1, p0, Lc/d/b/a/e/a/a71;->a:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/i40;

    invoke-virtual {v1}, Lc/d/b/a/e/a/i40;->b()Lc/d/b/a/e/a/mg1;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/a71;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/PackageInfo;

    iget-object v3, p0, Lc/d/b/a/e/a/a71;->c:Lc/d/b/a/e/a/w92;

    check-cast v3, Lc/d/b/a/e/a/jh1;

    invoke-virtual {v3}, Lc/d/b/a/e/a/jh1;->b()Lc/d/b/a/a/v/b/v0;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/x61;

    invoke-direct {v4, v0, v1, v2, v3}, Lc/d/b/a/e/a/x61;-><init>(Lc/d/b/a/e/a/dt1;Lc/d/b/a/e/a/mg1;Landroid/content/pm/PackageInfo;Lc/d/b/a/a/v/b/v0;)V

    return-object v4
.end method
