.class public final Lc/d/b/a/e/a/pi0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/oi0;",
        ">;"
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
            "Lc/d/b/a/e/a/fe0;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ke0;",
            ">;"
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
            "Ljava/lang/String;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/fe0;",
            ">;",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/ke0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pi0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/pi0;->b:Lc/d/b/a/e/a/w92;

    iput-object p3, p0, Lc/d/b/a/e/a/pi0;->c:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/pi0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/o10;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/o10;->a:Lc/d/b/a/e/a/m10;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/m10;->c:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Lc/d/b/a/e/a/pi0;->b:Lc/d/b/a/e/a/w92;

    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/fe0;

    iget-object v2, p0, Lc/d/b/a/e/a/pi0;->c:Lc/d/b/a/e/a/w92;

    check-cast v2, Lc/d/b/a/e/a/cf0;

    invoke-virtual {v2}, Lc/d/b/a/e/a/cf0;->b()Lc/d/b/a/e/a/ke0;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/oi0;

    invoke-direct {v3, v0, v1, v2}, Lc/d/b/a/e/a/oi0;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/fe0;Lc/d/b/a/e/a/ke0;)V

    return-object v3
.end method
