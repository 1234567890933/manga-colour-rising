.class public final synthetic Lc/d/b/a/e/a/ep;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ip;

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ip;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ep;->b:Lc/d/b/a/e/a/ip;

    iput p2, p0, Lc/d/b/a/e/a/ep;->c:I

    iput p3, p0, Lc/d/b/a/e/a/ep;->d:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ep;->b:Lc/d/b/a/e/a/ip;

    iget v1, p0, Lc/d/b/a/e/a/ep;->c:I

    iget v2, p0, Lc/d/b/a/e/a/ep;->d:I

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ip;->h:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    check-cast v0, Lc/d/b/a/e/a/io;

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/io;->j(II)V

    :cond_0
    return-void
.end method
