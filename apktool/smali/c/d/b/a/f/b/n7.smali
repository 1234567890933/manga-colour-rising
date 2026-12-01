.class public final Lc/d/b/a/f/b/n7;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:J

.field public final synthetic c:Lc/d/b/a/f/b/j7;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/j7;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/n7;->c:Lc/d/b/a/f/b/j7;

    iput-wide p2, p0, Lc/d/b/a/f/b/n7;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/n7;->c:Lc/d/b/a/f/b/j7;

    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->h()Lc/d/b/a/f/b/a;

    move-result-object v0

    iget-wide v1, p0, Lc/d/b/a/f/b/n7;->b:J

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/a;->t(J)V

    iget-object v0, p0, Lc/d/b/a/f/b/n7;->c:Lc/d/b/a/f/b/j7;

    const/4 v1, 0x0

    iput-object v1, v0, Lc/d/b/a/f/b/j7;->e:Lc/d/b/a/f/b/k7;

    return-void
.end method
