.class public final Lc/d/b/a/e/a/uo;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/io;

.field public c:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/io;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo;->c:Z

    iput-object p1, p0, Lc/d/b/a/e/a/uo;->b:Lc/d/b/a/e/a/io;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo;->c:Z

    iget-object v0, p0, Lc/d/b/a/e/a/uo;->b:Lc/d/b/a/e/a/io;

    invoke-virtual {v0}, Lc/d/b/a/e/a/io;->b()V

    return-void
.end method

.method public final b()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/uo;->c:Z

    .line 1
    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v1, 0xfa

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final run()V
    .locals 3

    iget-boolean v0, p0, Lc/d/b/a/e/a/uo;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/uo;->b:Lc/d/b/a/e/a/io;

    invoke-virtual {v0}, Lc/d/b/a/e/a/io;->b()V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v1, 0xfa

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method
