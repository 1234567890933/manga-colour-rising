.class public final Lc/d/b/a/e/a/ie0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/he0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wd0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "Lc/d/b/a/e/a/wd0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ie0;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ie0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/xd0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/xd0;->a:Lc/d/b/a/e/a/w92;

    check-cast v0, Lc/d/b/a/e/a/cf0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/cf0;->b()Lc/d/b/a/e/a/ke0;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/wd0;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/wd0;-><init>(Lc/d/b/a/e/a/ke0;)V

    .line 2
    new-instance v0, Lc/d/b/a/e/a/he0;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/he0;-><init>(Lc/d/b/a/e/a/wd0;)V

    return-object v0
.end method
