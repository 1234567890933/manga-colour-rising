.class public final Lc/d/b/a/e/a/tn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/tn;->b:Lc/d/b/a/e/a/yn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/tn;->b:Lc/d/b/a/e/a/yn;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yn;->q:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    .line 2
    check-cast v0, Lc/d/b/a/e/a/io;

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/io;->e:Lc/d/b/a/e/a/uo;

    invoke-virtual {v1}, Lc/d/b/a/e/a/uo;->b()V

    sget-object v1, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v2, Lc/d/b/a/e/a/eo;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/eo;-><init>(Lc/d/b/a/e/a/io;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
