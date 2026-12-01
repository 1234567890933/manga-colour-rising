.class public final Lc/d/b/a/f/b/p5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Lc/d/b/a/f/b/x9;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/f/b/ba;

.field public final synthetic b:Lc/d/b/a/f/b/b5;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/p5;->b:Lc/d/b/a/f/b/b5;

    iput-object p2, p0, Lc/d/b/a/f/b/p5;->a:Lc/d/b/a/f/b/ba;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/p5;->b:Lc/d/b/a/f/b/b5;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->R()V

    iget-object v0, p0, Lc/d/b/a/f/b/p5;->b:Lc/d/b/a/f/b/b5;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->K()Lc/d/b/a/f/b/g;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/f/b/p5;->a:Lc/d/b/a/f/b/ba;

    iget-object v1, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/g;->C(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
