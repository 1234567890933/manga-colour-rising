.class public final Lc/d/b/a/e/a/rn;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/yn;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/rn;->b:Lc/d/b/a/e/a/yn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/rn;->b:Lc/d/b/a/e/a/yn;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yn;->q:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    .line 2
    check-cast v0, Lc/d/b/a/e/a/io;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "ended"

    .line 3
    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/io;->c(Ljava/lang/String;[Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/io;->d()V

    :cond_0
    return-void
.end method
