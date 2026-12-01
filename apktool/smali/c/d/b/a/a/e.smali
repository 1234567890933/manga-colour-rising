.class public Lc/d/b/a/a/e;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/d/b/a/a/e$a;
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/h1;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/e$a;)V
    .locals 1
    .param p1    # Lc/d/b/a/a/e$a;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/h1;

    iget-object p1, p1, Lc/d/b/a/a/e$a;->a:Lc/d/b/a/e/a/g1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    iput-object v0, p0, Lc/d/b/a/a/e;->a:Lc/d/b/a/e/a/h1;

    return-void
.end method
