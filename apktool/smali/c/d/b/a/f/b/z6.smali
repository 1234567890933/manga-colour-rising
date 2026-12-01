.class public final Lc/d/b/a/f/b/z6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/d;

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:J

.field public final synthetic f:Z

.field public final synthetic g:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Lc/d/b/a/f/b/d;JIJZ)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/z6;->g:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/z6;->b:Lc/d/b/a/f/b/d;

    iput-wide p3, p0, Lc/d/b/a/f/b/z6;->c:J

    iput p5, p0, Lc/d/b/a/f/b/z6;->d:I

    iput-wide p6, p0, Lc/d/b/a/f/b/z6;->e:J

    iput-boolean p8, p0, Lc/d/b/a/f/b/z6;->f:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget-object v0, p0, Lc/d/b/a/f/b/z6;->g:Lc/d/b/a/f/b/e6;

    iget-object v1, p0, Lc/d/b/a/f/b/z6;->b:Lc/d/b/a/f/b/d;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/e6;->z(Lc/d/b/a/f/b/d;)V

    iget-object v0, p0, Lc/d/b/a/f/b/z6;->g:Lc/d/b/a/f/b/e6;

    iget-wide v1, p0, Lc/d/b/a/f/b/z6;->c:J

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/f/b/e6;->w(JZ)V

    iget-object v4, p0, Lc/d/b/a/f/b/z6;->g:Lc/d/b/a/f/b/e6;

    iget-object v5, p0, Lc/d/b/a/f/b/z6;->b:Lc/d/b/a/f/b/d;

    iget v6, p0, Lc/d/b/a/f/b/z6;->d:I

    iget-wide v7, p0, Lc/d/b/a/f/b/z6;->e:J

    iget-boolean v10, p0, Lc/d/b/a/f/b/z6;->f:Z

    const/4 v9, 0x1

    invoke-static/range {v4 .. v10}, Lc/d/b/a/f/b/e6;->C(Lc/d/b/a/f/b/e6;Lc/d/b/a/f/b/d;IJZZ)V

    return-void
.end method
