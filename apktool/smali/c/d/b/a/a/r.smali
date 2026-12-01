.class public final Lc/d/b/a/a/r;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/a/r$a;
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/a/r$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-boolean p1, p1, Lc/d/b/a/a/r$a;->a:Z

    .line 2
    iput-boolean p1, p0, Lc/d/b/a/a/r;->a:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/a/r;->b:Z

    iput-boolean p1, p0, Lc/d/b/a/a/r;->c:Z

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/d2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-boolean v0, p1, Lc/d/b/a/e/a/d2;->b:Z

    iput-boolean v0, p0, Lc/d/b/a/a/r;->a:Z

    iget-boolean v0, p1, Lc/d/b/a/e/a/d2;->c:Z

    iput-boolean v0, p0, Lc/d/b/a/a/r;->b:Z

    iget-boolean p1, p1, Lc/d/b/a/e/a/d2;->d:Z

    iput-boolean p1, p0, Lc/d/b/a/a/r;->c:Z

    return-void
.end method
