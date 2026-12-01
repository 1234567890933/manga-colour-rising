.class public final Lc/d/b/a/f/b/y6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/d;

.field public final synthetic c:I

.field public final synthetic d:J

.field public final synthetic e:Z

.field public final synthetic f:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Lc/d/b/a/f/b/d;IJZ)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/y6;->f:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/y6;->b:Lc/d/b/a/f/b/d;

    iput p3, p0, Lc/d/b/a/f/b/y6;->c:I

    iput-wide p4, p0, Lc/d/b/a/f/b/y6;->d:J

    iput-boolean p6, p0, Lc/d/b/a/f/b/y6;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/f/b/y6;->f:Lc/d/b/a/f/b/e6;

    iget-object v1, p0, Lc/d/b/a/f/b/y6;->b:Lc/d/b/a/f/b/d;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/e6;->z(Lc/d/b/a/f/b/d;)V

    iget-object v2, p0, Lc/d/b/a/f/b/y6;->f:Lc/d/b/a/f/b/e6;

    iget-object v3, p0, Lc/d/b/a/f/b/y6;->b:Lc/d/b/a/f/b/d;

    iget v4, p0, Lc/d/b/a/f/b/y6;->c:I

    iget-wide v5, p0, Lc/d/b/a/f/b/y6;->d:J

    iget-boolean v8, p0, Lc/d/b/a/f/b/y6;->e:Z

    const/4 v7, 0x0

    invoke-static/range {v2 .. v8}, Lc/d/b/a/f/b/e6;->C(Lc/d/b/a/f/b/e6;Lc/d/b/a/f/b/d;IJZZ)V

    return-void
.end method
