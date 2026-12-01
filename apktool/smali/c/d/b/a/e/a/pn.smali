.class public final synthetic Lc/d/b/a/e/a/pn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/yn;

.field public final c:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yn;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pn;->b:Lc/d/b/a/e/a/yn;

    iput p2, p0, Lc/d/b/a/e/a/pn;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/pn;->b:Lc/d/b/a/e/a/yn;

    iget v1, p0, Lc/d/b/a/e/a/pn;->c:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yn;->q:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    check-cast v0, Lc/d/b/a/e/a/io;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/io;->onWindowVisibilityChanged(I)V

    :cond_0
    return-void
.end method
