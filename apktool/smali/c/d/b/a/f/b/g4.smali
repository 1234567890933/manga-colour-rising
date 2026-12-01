.class public final Lc/d/b/a/f/b/g4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Z

.field public final synthetic c:Lc/d/b/a/f/b/d4;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/d4;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/g4;->c:Lc/d/b/a/f/b/d4;

    iput-boolean p2, p0, Lc/d/b/a/f/b/g4;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/g4;->c:Lc/d/b/a/f/b/d4;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/d4;->a:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->w()V

    return-void
.end method
