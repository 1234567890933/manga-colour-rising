.class public final Lc/d/b/a/e/a/o90;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/uy0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/s80;

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/vy0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mv0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/s80;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s80;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/b/k/b;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/vy0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/mv0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o90;->a:Lc/d/b/a/e/a/s80;

    iput-object p2, p0, Lc/d/b/a/e/a/o90;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/o90;->c:Lc/d/b/a/e/a/w92;

    iput-object p4, p0, Lc/d/b/a/e/a/o90;->d:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/o90;->a:Lc/d/b/a/e/a/s80;

    iget-object v1, p0, Lc/d/b/a/e/a/o90;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/b/k/b;

    iget-object v2, p0, Lc/d/b/a/e/a/o90;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/xy0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/xy0;->b()Lc/d/b/a/e/a/vy0;

    move-result-object v2

    iget-object v3, p0, Lc/d/b/a/e/a/o90;->d:Lc/d/b/a/e/a/w92;

    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/mv0;

    .line 1
    iget-object v4, v0, Lc/d/b/a/e/a/s80;->p:Lc/d/b/a/e/a/uy0;

    if-nez v4, :cond_0

    new-instance v4, Lc/d/b/a/e/a/uy0;

    invoke-direct {v4, v1, v2, v3}, Lc/d/b/a/e/a/uy0;-><init>(Lc/d/b/a/b/k/b;Lc/d/b/a/e/a/vy0;Lc/d/b/a/e/a/mv0;)V

    iput-object v4, v0, Lc/d/b/a/e/a/s80;->p:Lc/d/b/a/e/a/uy0;

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/s80;->p:Lc/d/b/a/e/a/uy0;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    return-object v0
.end method
