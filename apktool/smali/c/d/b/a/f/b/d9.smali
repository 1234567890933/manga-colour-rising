.class public final Lc/d/b/a/f/b/d9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public b:J

.field public c:J

.field public final synthetic d:Lc/d/b/a/f/b/z8;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/z8;JJ)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/d9;->d:Lc/d/b/a/f/b/z8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Lc/d/b/a/f/b/d9;->b:J

    iput-wide p4, p0, Lc/d/b/a/f/b/d9;->c:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/d9;->d:Lc/d/b/a/f/b/z8;

    iget-object v0, v0, Lc/d/b/a/f/b/z8;->b:Lc/d/b/a/f/b/y8;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->n()Lc/d/b/a/f/b/t4;

    move-result-object v0

    new-instance v1, Lc/d/b/a/f/b/c9;

    invoke-direct {v1, p0}, Lc/d/b/a/f/b/c9;-><init>(Lc/d/b/a/f/b/d9;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    return-void
.end method
