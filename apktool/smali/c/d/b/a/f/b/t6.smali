.class public final Lc/d/b/a/f/b/t6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/t6;->f:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/t6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, Lc/d/b/a/f/b/t6;->c:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/f/b/t6;->d:Ljava/lang/String;

    iput-boolean p5, p0, Lc/d/b/a/f/b/t6;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v0, p0, Lc/d/b/a/f/b/t6;->f:Lc/d/b/a/f/b/e6;

    iget-object v0, v0, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->x()Lc/d/b/a/f/b/s7;

    move-result-object v0

    iget-object v3, p0, Lc/d/b/a/f/b/t6;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v5, p0, Lc/d/b/a/f/b/t6;->c:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/f/b/t6;->d:Ljava/lang/String;

    iget-boolean v7, p0, Lc/d/b/a/f/b/t6;->e:Z

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v0}, Lc/d/b/a/f/b/c5;->t()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/s7;->I(Z)Lc/d/b/a/f/b/ba;

    move-result-object v8

    new-instance v9, Lc/d/b/a/f/b/j8;

    const/4 v4, 0x0

    move-object v1, v9

    move-object v2, v0

    invoke-direct/range {v1 .. v8}, Lc/d/b/a/f/b/j8;-><init>(Lc/d/b/a/f/b/s7;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/f/b/ba;)V

    invoke-virtual {v0, v9}, Lc/d/b/a/f/b/s7;->z(Ljava/lang/Runnable;)V

    return-void
.end method
