.class public final Lc/d/b/a/e/a/a31;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/ue0;

.field public final b:Lc/d/b/a/e/a/m21;

.field public final c:Lc/d/b/a/e/a/u40;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/mk1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/a31;->a:Lc/d/b/a/e/a/ue0;

    new-instance v0, Lc/d/b/a/e/a/m21;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/m21;-><init>(Lc/d/b/a/e/a/mk1;)V

    iput-object v0, p0, Lc/d/b/a/e/a/a31;->b:Lc/d/b/a/e/a/m21;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/ue0;->e:Lc/d/b/a/e/a/ca;

    .line 2
    new-instance p2, Lc/d/b/a/e/a/z21;

    invoke-direct {p2, v0, p1}, Lc/d/b/a/e/a/z21;-><init>(Lc/d/b/a/e/a/m21;Lc/d/b/a/e/a/ca;)V

    iput-object p2, p0, Lc/d/b/a/e/a/a31;->c:Lc/d/b/a/e/a/u40;

    return-void
.end method
