.class public final Lc/d/b/a/e/a/xz;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/hv0<",
        "Lc/d/b/a/e/a/yy;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ny0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/yy;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;>;"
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
            "Ljava/lang/Boolean;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ny0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/i01<",
            "Lc/d/b/a/e/a/yy;",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xz;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/xz;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/xz;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/xz;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/d00;

    invoke-virtual {v0}, Lc/d/b/a/e/a/d00;->b()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/xz;->b:Lc/d/b/a/e/a/w92;

    check-cast v1, Lc/d/b/a/e/a/oy0;

    invoke-virtual {v1}, Lc/d/b/a/e/a/oy0;->b()Lc/d/b/a/e/a/ny0;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/xz;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/j01;

    invoke-virtual {v2}, Lc/d/b/a/e/a/j01;->b()Lc/d/b/a/e/a/i01;

    move-result-object v2

    const/4 v3, 0x1

    if-eq v3, v0, :cond_0

    return-object v2

    :cond_0
    return-object v1
.end method
