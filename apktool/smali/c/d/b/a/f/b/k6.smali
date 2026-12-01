.class public final Lc/d/b/a/f/b/k6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:J

.field public final synthetic c:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/k6;->c:Lc/d/b/a/f/b/e6;

    iput-wide p2, p0, Lc/d/b/a/f/b/k6;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/k6;->c:Lc/d/b/a/f/b/e6;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->g()Lc/d/b/a/f/b/f4;

    move-result-object v0

    iget-object v0, v0, Lc/d/b/a/f/b/f4;->p:Lc/d/b/a/f/b/j4;

    iget-wide v1, p0, Lc/d/b/a/f/b/k6;->b:J

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/j4;->b(J)V

    iget-object v0, p0, Lc/d/b/a/f/b/k6;->c:Lc/d/b/a/f/b/e6;

    invoke-virtual {v0}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->m:Lc/d/b/a/f/b/u3;

    .line 2
    iget-wide v1, p0, Lc/d/b/a/f/b/k6;->b:J

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "Minimum session duration set"

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
