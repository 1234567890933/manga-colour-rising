.class public final Lc/d/b/a/a/v/b/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/a/v/b/z;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/v/b/z;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/v/b/a;->b:Lc/d/b/a/a/v/b/z;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/a/v/b/a;->b:Lc/d/b/a/a/v/b/z;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lc/d/b/a/a/v/b/a;->b:Lc/d/b/a/a/v/b/z;

    invoke-virtual {v0}, Lc/d/b/a/a/v/b/z;->a()V

    return-void
.end method
