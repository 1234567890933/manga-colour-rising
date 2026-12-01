.class public final synthetic Lc/d/b/a/a/v/b/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/a/v/b/l;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/b/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/v/b/f;->b:Lc/d/b/a/a/v/b/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/a/v/b/f;->b:Lc/d/b/a/a/v/b/l;

    const/4 v1, 0x4

    .line 1
    iput v1, v0, Lc/d/b/a/a/v/b/l;->f:I

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/l;->b()V

    return-void
.end method
