.class public final Lc/d/b/a/f/b/n5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/f/b/p;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lc/d/b/a/f/b/b5;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/p;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/n5;->c:Lc/d/b/a/f/b/b5;

    iput-object p2, p0, Lc/d/b/a/f/b/n5;->a:Lc/d/b/a/f/b/p;

    iput-object p3, p0, Lc/d/b/a/f/b/n5;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/n5;->c:Lc/d/b/a/f/b/b5;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->R()V

    iget-object v0, p0, Lc/d/b/a/f/b/n5;->c:Lc/d/b/a/f/b/b5;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    iget-object v1, v0, Lc/d/b/a/f/b/m9;->h:Lc/d/b/a/f/b/i7;

    invoke-static {v1}, Lc/d/b/a/f/b/m9;->C(Lc/d/b/a/f/b/k9;)V

    iget-object v0, v0, Lc/d/b/a/f/b/m9;->h:Lc/d/b/a/f/b/i7;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->b()V

    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->g()V

    const/4 v0, 0x0

    throw v0
.end method
