.class public final Lc/d/b/a/e/a/mm1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/om1;

.field public final b:Lc/d/b/a/e/a/nm1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/om1;

    invoke-direct {v0}, Lc/d/b/a/e/a/om1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/mm1;->a:Lc/d/b/a/e/a/om1;

    new-instance v1, Lc/d/b/a/e/a/nm1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/nm1;-><init>(Lc/d/b/a/e/a/km1;)V

    iput-object v1, p0, Lc/d/b/a/e/a/mm1;->b:Lc/d/b/a/e/a/nm1;

    return-void
.end method
