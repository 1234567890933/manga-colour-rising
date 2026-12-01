.class public final Lc/d/b/a/e/a/r10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/a/r;


# instance fields
.field public final b:Lc/d/b/a/e/a/y50;

.field public final c:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/y50;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/r10;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lc/d/b/a/e/a/r10;->b:Lc/d/b/a/e/a/y50;

    return-void
.end method


# virtual methods
.method public final R2()V
    .locals 0

    return-void
.end method

.method public final f3(I)V
    .locals 1

    iget-object p1, p0, Lc/d/b/a/e/a/r10;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p1, p0, Lc/d/b/a/e/a/r10;->b:Lc/d/b/a/e/a/y50;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/r50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method

.method public final h0()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/r10;->b:Lc/d/b/a/e/a/y50;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/t50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method

.method public final n3()V
    .locals 0

    return-void
.end method

.method public final p2()V
    .locals 0

    return-void
.end method
