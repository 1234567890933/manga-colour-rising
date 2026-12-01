.class public final Lc/d/b/a/e/a/i9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/l9;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l9;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/i9;->b:Lc/d/b/a/e/a/l9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/i9;->b:Lc/d/b/a/e/a/l9;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/l9;->a:Lc/d/b/a/e/a/y8;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/l9;->a:Lc/d/b/a/e/a/y8;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->c()V

    invoke-static {}, Landroid/os/Binder;->flushPendingCommands()V

    :goto_0
    return-void
.end method
