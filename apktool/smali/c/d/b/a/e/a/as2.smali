.class public final Lc/d/b/a/e/a/as2;
.super Lc/d/b/a/e/a/i;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<AdT:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/i;"
    }
.end annotation


# instance fields
.field public final b:Lc/d/b/a/a/w/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/a/w/b<",
            "TAdT;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TAdT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/a/w/b;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/a/w/b<",
            "TAdT;>;TAdT;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/i;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/as2;->b:Lc/d/b/a/a/w/b;

    iput-object p2, p0, Lc/d/b/a/e/a/as2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/as2;->b:Lc/d/b/a/a/w/b;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/as2;->c:Ljava/lang/Object;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Lc/d/b/a/a/w/b;->b(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final g3(Lc/d/b/a/e/a/xr2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/as2;->b:Lc/d/b/a/a/w/b;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc/d/b/a/e/a/xr2;->u()Lc/d/b/a/a/l;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/a/w/b;->a(Lc/d/b/a/a/l;)V

    :cond_0
    return-void
.end method
