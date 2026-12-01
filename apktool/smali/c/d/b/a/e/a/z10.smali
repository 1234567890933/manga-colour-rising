.class public final Lc/d/b/a/e/a/z10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/xh;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/b20;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/b20;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/z10;->a:Lc/d/b/a/e/a/b20;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/z10;->a:Lc/d/b/a/e/a/b20;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/l80;->n(Z)V

    return-void
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    check-cast p1, Lc/d/b/a/e/a/xh;

    iget-object p1, p0, Lc/d/b/a/e/a/z10;->a:Lc/d/b/a/e/a/b20;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/l80;->n(Z)V

    return-void
.end method
