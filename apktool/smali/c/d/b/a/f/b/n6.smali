.class public final Lc/d/b/a/f/b/n6;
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

    iput-object p1, p0, Lc/d/b/a/f/b/n6;->c:Lc/d/b/a/f/b/e6;

    iput-wide p2, p0, Lc/d/b/a/f/b/n6;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/f/b/n6;->c:Lc/d/b/a/f/b/e6;

    iget-wide v1, p0, Lc/d/b/a/f/b/n6;->b:J

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/f/b/e6;->w(JZ)V

    iget-object v0, p0, Lc/d/b/a/f/b/n6;->c:Lc/d/b/a/f/b/e6;

    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->p()Lc/d/b/a/f/b/s7;

    move-result-object v0

    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/s7;->A(Ljava/util/concurrent/atomic/AtomicReference;)V

    return-void
.end method
